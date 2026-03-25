package com.example.yoyaku;

import com.example.yoyaku.entity.Coupon;
import com.example.yoyaku.entity.HairService;
import com.example.yoyaku.entity.Staff;
import com.example.yoyaku.repository.CouponRepository;
import com.example.yoyaku.repository.HairServiceRepository;
import com.example.yoyaku.repository.StaffRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    private final HairServiceRepository hairServiceRepository;
    private final StaffRepository staffRepository;
    private final CouponRepository couponRepository;

    public DataLoader(HairServiceRepository hairServiceRepository,
                      StaffRepository staffRepository,
                      CouponRepository couponRepository) {
        this.hairServiceRepository = hairServiceRepository;
        this.staffRepository = staffRepository;
        this.couponRepository = couponRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Services
        hairServiceRepository.save(new HairService(null, "カット", 60, 5500));
        hairServiceRepository.save(new HairService(null, "カット + カラー", 120, 11000));
        hairServiceRepository.save(new HairService(null, "カット + パーマ", 150, 12000));
        hairServiceRepository.save(new HairService(null, "トリートメント", 30, 3000));

        // Staffs
        staffRepository.save(new Staff(null, "佐藤 太郎 (店長)", "staff_a@calendar.example.com"));
        staffRepository.save(new Staff(null, "田中 花子 (トップスタイリスト)", "staff_b@calendar.example.com"));
        staffRepository.save(new Staff(null, "鈴木 一郎 (スタイリスト)", "staff_c@calendar.example.com"));

        // Coupons
        couponRepository.save(new Coupon(null, "【新規限定】全メニュー500円OFF", "初回ご来店の方限定で500円割引いたします。"));
        couponRepository.save(new Coupon(null, "平日限定！トリートメント無料券", "平日にご予約いただくとトリートメントをサービスいたします。"));
        couponRepository.save(new Coupon(null, "次回使えるリピート割", "2ヶ月以内の再来店で10%OFFになります。"));
    }
}
