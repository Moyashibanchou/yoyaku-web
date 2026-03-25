package com.example.yoyaku.controller;

import com.example.yoyaku.entity.Coupon;
import com.example.yoyaku.entity.HairService;
import com.example.yoyaku.entity.Staff;
import com.example.yoyaku.service.MasterDataService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/master")
@CrossOrigin(origins = "*") // 開発用のCORS設定
public class MasterDataController {
    private final MasterDataService masterDataService;

    public MasterDataController(MasterDataService masterDataService) {
        this.masterDataService = masterDataService;
    }

    @GetMapping("/services")
    public List<HairService> getServices() {
        return masterDataService.getAllServices();
    }

    @GetMapping("/staffs")
    public List<Staff> getStaffs() {
        return masterDataService.getAllStaffs();
    }

    @GetMapping("/coupons")
    public List<Coupon> getCoupons() {
        return masterDataService.getAllCoupons();
    }
}
