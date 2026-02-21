package com.example.scriptkill.repository;

import com.example.scriptkill.entity.Script;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ScriptRepository extends JpaRepository<Script, Long> {
    List<Script> findByStatus(Integer status);
    List<Script> findByShopId(Long shopId);
}