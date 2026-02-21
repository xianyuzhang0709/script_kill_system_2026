-- 1. 创建数据库
CREATE DATABASE IF NOT EXISTS script_kill_db
DEFAULT CHARACTER SET utf8mb4
DEFAULT COLLATE utf8mb4_unicode_ci;

USE script_kill_db;

-- 2. 用户表
CREATE TABLE `user` (
                        `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                        `username` VARCHAR(50) NOT NULL UNIQUE,
                        `password` VARCHAR(100) NOT NULL,
                        `phone` VARCHAR(20),
                        `email` VARCHAR(50),
                        `role` TINYINT DEFAULT 1 COMMENT '1-普通用户 2-商家 3-管理员',
                        `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
                        `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 3. 剧本表
CREATE TABLE `script` (
                          `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                          `title` VARCHAR(100) NOT NULL COMMENT '剧本名称',
                          `type` VARCHAR(20) COMMENT '类型：恐怖/推理/情感/机制',
                          `player_count` INT COMMENT '建议人数',
                          `duration` INT COMMENT '时长(分钟)',
                          `price` DECIMAL(10,2) COMMENT '价格',
                          `shop_id` BIGINT COMMENT '所属店铺ID',
                          `description` TEXT COMMENT '剧本介绍',
                          `cover_image` VARCHAR(255) COMMENT '封面图片',
                          `status` TINYINT DEFAULT 1 COMMENT '1-上架 0-下架',
                          `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
                          `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 4. 店铺表
CREATE TABLE `shop` (
                        `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                        `shop_name` VARCHAR(100) NOT NULL,
                        `address` VARCHAR(255),
                        `phone` VARCHAR(20),
                        `owner_id` BIGINT COMMENT '店主用户ID',
                        `status` TINYINT DEFAULT 1 COMMENT '1-营业 0-停业',
                        `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 5. 预约订单表
CREATE TABLE `booking_order` (
                                 `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                                 `order_no` VARCHAR(50) NOT NULL UNIQUE COMMENT '订单号',
                                 `user_id` BIGINT NOT NULL,
                                 `script_id` BIGINT NOT NULL,
                                 `shop_id` BIGINT NOT NULL,
                                 `booking_time` DATETIME COMMENT '预约时间',
                                 `player_count` INT COMMENT '预约人数',
                                 `total_price` DECIMAL(10,2),
                                 `status` TINYINT DEFAULT 0 COMMENT '0-待支付 1-已支付 2-已完成 3-已取消',
                                 `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
                                 `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 6. 评价表
CREATE TABLE `review` (
                          `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                          `user_id` BIGINT NOT NULL,
                          `script_id` BIGINT NOT NULL,
                          `order_id` BIGINT,
                          `rating` TINYINT COMMENT '评分1-5',
                          `content` TEXT COMMENT '评价内容',
                          `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;