package com.pm.skyhelper.controller;

import com.pm.skyhelper.Dto.request.LoginRequest;
import com.pm.skyhelper.Dto.response.ApiResponse;
import com.pm.skyhelper.model.IntervalSchedule;
import com.pm.skyhelper.model.Logs;
import com.pm.skyhelper.model.WeeklySchedule;
import com.pm.skyhelper.service.MotorControlService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api")
public class ClientController {

    private final MotorControlService motorControlService;

    public ClientController(MotorControlService motorControlService) {
        this.motorControlService = motorControlService;
    }
    @PostMapping("/email-otp")
    public ResponseEntity<?> otp(@RequestParam("email") String email) {
        return ResponseEntity.ok().body(new ApiResponse("Email Otp send", motorControlService.sendEmailOtp(email)));
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok().body(new ApiResponse("Login Success", motorControlService.appLogin(loginRequest)));
    }

    @PostMapping("/addMotor")
    public ResponseEntity<?> addMotor(@RequestParam String imei, @RequestParam String userId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse("Added new motor", motorControlService.createMotor(imei,userId)));
    }

    @GetMapping("/ON")
    public ResponseEntity<?> clientOn(@RequestParam("user_id") String userId,
                                      @RequestParam("motor_id") String motorId) {
        Logs response = motorControlService.MotorController(userId, motorId, "ON", "MANUAL");
        return ResponseEntity.ok().body(new ApiResponse("Motor ON",response.getMessage()));
    }

    @GetMapping("/OFF")
    public ResponseEntity<?> clientOff(@RequestParam("user_id") String userId,
                                      @RequestParam("motor_id") String motorId) {
        Logs response = motorControlService.MotorController(userId, motorId, "OFF", "MANUAL");
        return ResponseEntity.ok().body(new ApiResponse("Motor OFF",response.getMessage()));
    }

    @PostMapping("/weekly-schedule")
    public ResponseEntity<?> createWeeklySchedule(@Valid @RequestBody WeeklySchedule weeklySchedule) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse("Schedule Job Created successfully", motorControlService.addWeeklySchedule(weeklySchedule)));
    }

    @PostMapping("/interval-schedule")
    public ResponseEntity<?> createIntervalSchedule(@Valid @RequestBody IntervalSchedule intervalSchedule) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse("Schedule Job Created successfully", motorControlService.addIntervalSchedule(intervalSchedule)));
    }
}
