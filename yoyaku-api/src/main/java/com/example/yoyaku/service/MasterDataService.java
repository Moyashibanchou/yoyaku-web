package com.example.yoyaku.service;

import com.example.yoyaku.entity.Coupon;
import com.example.yoyaku.entity.HairService;
import com.example.yoyaku.entity.Staff;
import com.example.yoyaku.repository.CouponRepository;
import com.example.yoyaku.repository.HairServiceRepository;
import com.example.yoyaku.repository.StaffRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MasterDataService {
    private final HairServiceRepository hairServiceRepository;
    private final StaffRepository staffRepository;
    private final CouponRepository couponRepository;

    public MasterDataService(HairServiceRepository hairServiceRepository,
                             StaffRepository staffRepository,
                             CouponRepository couponRepository) {
        this.hairServiceRepository = hairServiceRepository;
        this.staffRepository = staffRepository;
        this.couponRepository = couponRepository;
    }

    public List<HairService> getAllServices() {
        return hairServiceRepository.findAll();
    }

    public List<Staff> getAllStaffs() {
        return staffRepository.findAll();
    }

    public List<Coupon> getAllCoupons() {
        return couponRepository.findAll();
    }
}
