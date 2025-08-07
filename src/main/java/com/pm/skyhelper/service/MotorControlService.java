package com.pm.skyhelper.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.pm.skyhelper.Dto.request.LoginRequest;
import com.pm.skyhelper.Dto.response.OtpResponse;
import com.pm.skyhelper.Dto.response.SystemUserDetailsResponse;
import com.pm.skyhelper.exception.AlreadyProcessedErrorException;
import com.pm.skyhelper.exception.InvaildOtpRequestException;
import com.pm.skyhelper.exception.MotorNotFoundException;
import com.pm.skyhelper.exception.UnauthorizdActionException;
import com.pm.skyhelper.model.*;
import com.pm.skyhelper.repository.*;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.*;

@Service
public class MotorControlService {
    private final MotorRepository motorRepository;
    private final UserService userService;
    private final LogsRepository logsRepository;
    private final SystemService systemService;
    private final SystemUserDetailsRepository systemUserDetailsRepository;
    private final SystemMotorDetailsRepository motorDetailsRepository;
    private final IntervalScheduleRepository intervalScheduleRepository;
    private final WeeklyScheduleRepository weeklyScheduleRepository;
    private final SchedulerService schedulerService;

    public MotorControlService(MotorRepository motorRepository, LogsRepository logsRepository,
                               UserService userService, SystemService systemService,
                               SystemUserDetailsRepository systemUserDetailsRepository,
                               SystemMotorDetailsRepository motorDetailsRepository,
                               IntervalScheduleRepository intervalScheduleRepository,
                               WeeklyScheduleRepository weeklyScheduleRepository, SchedulerService schedulerService) {
        this.motorRepository = motorRepository;
        this.userService = userService;
        this.logsRepository = logsRepository;
        this.systemService = systemService;
        this.systemUserDetailsRepository = systemUserDetailsRepository;
        this.motorDetailsRepository = motorDetailsRepository;
        this.intervalScheduleRepository = intervalScheduleRepository;
        this.weeklyScheduleRepository = weeklyScheduleRepository;
        this.schedulerService = schedulerService;
    }
    private final String onKeyword  = "@motor1@page1@MOTORON";
    private final String offKeyword = "@motor1@page1@MOTOROFF";

    public Object sendEmailOtp(String email) {
        return systemService.sendEmailOtp(email);
    }

    public OtpResponse appLogin(LoginRequest loginRequest) {
        OtpResponse otpResponse = systemService.getLogin(new LoginRequest(loginRequest.getUsermail(), loginRequest.getEmailOtp()));
        if (!otpResponse.getOutput().equals("Success")) {
            throw new InvaildOtpRequestException("Login Failed! Invalid OTP");
        }
        if (userService.getUserByEmail(loginRequest.getUsermail()).isEmpty()) {
            User user = registerUser(otpResponse);
        }
        return otpResponse;
    }
    public User registerUser(OtpResponse otpResponse) {
        SystemUserDetails systemUserDetails = systemService.getUserDetails(otpResponse.getToken());
        System.out.println("systemUserDetails: " + systemUserDetails.toString());
        User user = new User();
        user.setSystemUserId(otpResponse.getUser_id().toString());
        user.setEmail(otpResponse.getEmail());
        user.setName(otpResponse.getName());
        user.setSystemUserDetails(systemUserDetails);
        user.setPhNo(otpResponse.getMobile_no());
        user.setBaerer(otpResponse.getToken());

        List<Motor> newMotor = new ArrayList<>();
        newMotor.add(createMotor(systemUserDetails.getImei(), user.getUserId()));
        user.setMotor(newMotor);
        systemUserDetailsRepository.save(systemUserDetails);
        return userService.saveUser(user);
    }

    public Motor createMotor(String imei, String userId) {
        User user = userService.getUser(userId);
        String token = tokenValidate(user.getUserId());
        SystemMotorDetails systemMotorDetails = systemService.getMotorDetails(imei, token);
        System.out.println("systemMotorDetails: " + systemMotorDetails.toString());
        Motor motor = new Motor();
        motor.setSystemMotorDetails(systemMotorDetails);
        motor.setImei(imei);
        motor.setMotorName(user.getName());
        motor.setUser(user);
        motor.setBearer(token);
        motor.setRunningStatus(!"MOTOROFF".equals(systemMotorDetails.getMotorStatus()));
        motor.setLastUpdate(LocalDateTime.now());
        motor.setMotorLogs(new ArrayList<>());
        motorDetailsRepository.save(systemMotorDetails);
        return motorRepository.save(motor);
    }

    public String tokenValidate(String userId) {
        String token = userService.getUser(userId).getBaerer();
        DecodedJWT decodedJWT = JWT.decode(token);
//        if(LocalDateTime.now().isAfter(motor.getLastUpdate().minusMinutes(5))) return ;
        if(decodedJWT
                .getExpiresAt().toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime()
                .isBefore(LocalDateTime.now().plusMinutes(3)))
            return token;
        try {
            User user = userService.getUser(userId);
            LoginRequest loginRequest = new LoginRequest(user.getEmail(), "123456", "4.2.2");
            OtpResponse response = systemService.getLogin(loginRequest);
            user.setBaerer(response.getToken());
            user.getMotor().forEach(motor -> motor.setBearer(response.getToken()));
            return response.getToken();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Motor getMotor(String motorId) {
        Optional<Motor> motor = motorRepository.findById(motorId);
        if(motor.isEmpty()) {
            throw new MotorNotFoundException("Motor not found with id " + motorId);
        }
        return motor.get();
    }

    public void updateMotorDetails(Motor motor) {
        tokenValidate(motor.getUser().getUserId());
        SystemMotorDetails updatedMotorDetails = systemService.getMotorDetails(motor.getImei(), motor.getUser().getBaerer());
        motor.setSystemMotorDetails(updatedMotorDetails);
        motor.setRunningStatus(!"MOTOROFF".equals(updatedMotorDetails.getMotorStatus()));
        motor.setLastUpdate(LocalDateTime.now());
        motorRepository.save(motor);
    }

    public Logs MotorController(String UserId, String motorId, String job, String operationType){
        if("MANUAL".equals(operationType)) checkAuthorizedUserAction(UserId, motorRepository.findById(motorId).orElseThrow(()-> new MotorNotFoundException("Motor not found with id " + motorId)));
        Logs log = new Logs();
        log.setUserId(UserId); log.setMotoId(motorId); log.setJob(job);  log.setMode(operationType);
        Motor motor = getMotor(motorId);
        try {
            tokenValidate(UserId);
            updateMotorDetails(motor);
            if(motor.isRunningStatus() && "ON".equals(job)) throw new AlreadyProcessedErrorException("Motor is already "+ job + "with mode - "+ operationType);
            String imei = motor.getImei();
            String keyword = imei;
            keyword += "ON".equals(job) ? onKeyword : offKeyword;
            String res = systemService.updateMotorController(imei, keyword, motor.getBearer());
             log.setStatus("SUCCESS"); log.setMessage("Motor is "+ job + "with mode - "+ operationType); log.setTriggerDate(LocalDateTime.now());

        } catch (Exception e) {
             log.setStatus("FAILED"); log.setMessage(e.getMessage()); log.setTriggerDate(LocalDateTime.now());
        }finally {
            logsRepository.save(log);
            motor.getMotorLogs().add(log);
            updateMotorDetails(motor);
        }return log;
    }

    public boolean checkAuthorizedUserAction(String userId, Motor motorid){
        boolean access =  userService.getUser(userId).getMotor().stream().anyMatch(motor -> motor.getMotoId().equals(motorid.getMotoId()));
        if(!access) throw new UnauthorizdActionException("Unauthorised action");
        return access;
    }

    public IntervalSchedule addIntervalSchedule(IntervalSchedule intervalSchedule) {

        if(checkAuthorizedUserAction(intervalSchedule.getUserid(), intervalSchedule.getMotor()) &&
                intervalSchedule.getStartDate().equals(LocalDate.now()) && intervalSchedule.getOnTime().isBefore(LocalTime.now())) {
            Scheduler schedulerOn = new Scheduler();
            schedulerOn.setMotorId(intervalSchedule.getMotor().getMotoId());
            schedulerOn.setUserId(intervalSchedule.getUserid());
            schedulerOn.setTriggerType("INTERVAL SCHEDULE");
            schedulerOn.setId("I"+intervalSchedule.getUuid());
            Scheduler schedulerOff = new Scheduler();
            BeanUtils.copyProperties(schedulerOn, schedulerOff);
            schedulerOn.setJob("ON");
            schedulerOff.setJob("OFF");
            schedulerOn.setTime(intervalSchedule.getOnTime());
            schedulerOff.setTime(intervalSchedule.getOffTime());
            schedulerService.addToSchedulerQueue(schedulerOn);
            schedulerService.addToSchedulerQueue(schedulerOff);
        }
       return intervalScheduleRepository.save(intervalSchedule);
    }

    public WeeklySchedule addWeeklySchedule(WeeklySchedule weeklySchedule) {
        if(checkAuthorizedUserAction(weeklySchedule.getUserid(), weeklySchedule.getMotor()) &&
                weeklySchedule.getStartDate().equals(LocalDate.now()) && weeklySchedule.getOnTime().isBefore(LocalTime.now())) {
            Scheduler schedulerOn = new Scheduler();
            schedulerOn.setMotorId(weeklySchedule.getMotor().getMotoId());
            schedulerOn.setUserId(weeklySchedule.getUserid());
            schedulerOn.setTriggerType("WEEKLY SCHEDULE");
            schedulerOn.setId("W"+weeklySchedule.getId());
            Scheduler schedulerOff = new Scheduler();
            BeanUtils.copyProperties(schedulerOn, schedulerOff);
            schedulerOn.setJob("ON");
            schedulerOff.setJob("OFF");
            schedulerOn.setTime(weeklySchedule.getOnTime());
            schedulerOff.setTime(weeklySchedule.getOffTime());
            schedulerService.addToSchedulerQueue(schedulerOn);
            schedulerService.addToSchedulerQueue(schedulerOff);
        }
        return weeklyScheduleRepository.save(weeklySchedule);
    }
}
