package com.example.scriptkill.util;

import com.example.scriptkill.entity.Script;
import com.example.scriptkill.entity.User;
import com.example.scriptkill.entity.BookingOrder;
import com.example.scriptkill.repository.ScriptRepository;
import com.example.scriptkill.repository.UserRepository;
import com.example.scriptkill.repository.BookingOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Random;

@Component
public class DataGenerator implements CommandLineRunner {

    @Autowired
    private ScriptRepository scriptRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookingOrderRepository orderRepository;

    private final Random random = new Random();
    private final String[] scriptTypes = {"恐怖", "推理", "情感", "机制", "欢乐", "还原"};
    private final String[] scriptTitles = {
            "迷雾", "深渊", "星空", "夜影", "血色", "幽灵", "密室", "诡案",
            "谜踪", "暗杀", "救赎", "轮回", "幻梦", "禁地", "诅咒", "契约"
    };

    @Override
    public void run(String... args) throws Exception {
        // 检查是否已有数据，避免重复生成
        long count = scriptRepository.count();
        if (count > 50) {
            System.out.println("数据已存在，跳过生成...");
            return;
        }

        System.out.println("开始生成测试数据...");

        // 生成剧本数据（1000条）
        for (int i = 0; i < 1000; i++) {
            Script script = new Script();
            script.setTitle(scriptTitles[random.nextInt(scriptTitles.length)] +
                    "·第" + (i + 1) + "部");
            script.setType(scriptTypes[random.nextInt(scriptTypes.length)]);
            script.setPlayerCount(random.nextInt(6) + 4); // 4-9人
            script.setDuration(random.nextInt(120) + 120); // 120-240分钟
            script.setPrice(new BigDecimal(random.nextInt(200) + 100)); // 100-300元
            script.setShopId((long)(random.nextInt(3) + 1)); // 店铺ID 1-3
            script.setDescription("这是一个精彩的剧本，欢迎体验！");
            script.setCoverImage("/images/script" + (i % 20 + 1) + ".jpg");
            script.setStatus(random.nextInt(10) > 1 ? 1 : 0); // 90%上架

            scriptRepository.save(script);
        }

        System.out.println("剧本数据生成完成！共1000条");

        // 生成预约订单（500条）
        for (int i = 0; i < 500; i++) {
            BookingOrder order = new BookingOrder();
            order.setOrderNo("ORD" + System.currentTimeMillis() + i);
            order.setUserId((long)(random.nextInt(2) + 4)); // 用户ID 4-5
            order.setScriptId((long)(random.nextInt(1000) + 1));
            order.setShopId((long)(random.nextInt(3) + 1));
            order.setBookingTime(LocalDateTime.now().plusDays(random.nextInt(30)));
            order.setPlayerCount(random.nextInt(6) + 4);
            order.setTotalPrice(new BigDecimal(random.nextInt(500) + 200));
            order.setStatus(random.nextInt(4)); // 0-3
            orderRepository.save(order);
        }

        System.out.println("订单数据生成完成！共500条");
        System.out.println("所有测试数据生成完毕！");
    }
}