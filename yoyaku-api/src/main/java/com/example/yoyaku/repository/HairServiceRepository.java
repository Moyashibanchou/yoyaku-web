package com.example.yoyaku.repository;

import com.example.yoyaku.entity.HairService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HairServiceRepository extends JpaRepository<HairService, Long> {
}
