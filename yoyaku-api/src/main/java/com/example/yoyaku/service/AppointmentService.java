package com.example.yoyaku.service;

import com.example.yoyaku.dto.AppointmentRequest;
import com.example.yoyaku.entity.*;
import com.example.yoyaku.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AppointmentService {
    private static final Logger log = LoggerFactory.getLogger(AppointmentService.class);

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final StaffRepository staffRepository;
    private final HairServiceRepository hairServiceRepository;
    private final CouponRepository couponRepository;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              UserRepository userRepository,
                              StaffRepository staffRepository,
                              HairServiceRepository hairServiceRepository,
                              CouponRepository couponRepository) {
        this.appointmentRepository = appointmentRepository;
        this.userRepository = userRepository;
        this.staffRepository = staffRepository;
        this.hairServiceRepository = hairServiceRepository;
        this.couponRepository = couponRepository;
    }

    @Transactional
    public Appointment createAppointment(AppointmentRequest request) {
        // 1. ユーザーの取得または作成
        User user = userRepository.findByLineUserId(request.getLineUserId())
                .orElseGet(() -> {
                    User newUser = new User();
                    newUser.setLineUserId(request.getLineUserId());
                    newUser.setName(request.getUserName());
                    newUser.setPhone(request.getPhone());
                    return userRepository.save(newUser);
                });

        // 2. 関連データの取得
        Staff staff = staffRepository.findById(request.getStaffId())
                .orElseThrow(() -> new RuntimeException("Staff not found"));
        HairService hairService = hairServiceRepository.findById(request.getServiceId())
                .orElseThrow(() -> new RuntimeException("Service not found"));
        Coupon coupon = null;
        if (request.getCouponId() != null) {
            coupon = couponRepository.findById(request.getCouponId()).orElse(null);
        }

        // 3. 予約の作成
        Appointment appointment = new Appointment();
        appointment.setUser(user);
        appointment.setStaff(staff);
        appointment.setService(hairService);
        appointment.setCoupon(coupon);
        appointment.setStartAt(request.getStartAt());

        Appointment savedAppointment = appointmentRepository.save(appointment);

        // 4. 外部API連携（モック）
        syncWithGoogleCalendar(savedAppointment);
        sendLineNotification(savedAppointment);

        return savedAppointment;
    }

    private void syncWithGoogleCalendar(Appointment appointment) {
        // TODO: Google Calendar APIとの連携ロジックをここに実装します。
        log.info("Google Calendarに同期中... スタッフID: {}, カレンダーID: {}, 予約時間: {}", 
                appointment.getStaff().getId(), 
                appointment.getStaff().getGoogleCalendarId(), 
                appointment.getStartAt());
    }

    private void sendLineNotification(Appointment appointment) {
        // TODO: LINE Messaging APIとの連携ロジックをここに実装します。
        log.info("LINEで通知を送信中... ユーザーID: {}, 予約内容: {} - {}", 
                appointment.getUser().getLineUserId(), 
                appointment.getService().getName(), 
                appointment.getStartAt());
    }
}
