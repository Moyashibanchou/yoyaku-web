package com.example.yoyaku.controller;

import com.example.yoyaku.dto.AppointmentRequest;
import com.example.yoyaku.entity.Appointment;
import com.example.yoyaku.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*") // 開発用のCORS設定
public class AppointmentController {
    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    public Appointment create(@RequestBody AppointmentRequest request) {
        return appointmentService.createAppointment(request);
    }
}
