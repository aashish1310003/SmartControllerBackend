package com.pm.skyhelper.service;

import com.pm.skyhelper.model.IntervalSchedule;
import com.pm.skyhelper.model.Logs;
import com.pm.skyhelper.model.Scheduler;
import com.pm.skyhelper.model.WeeklySchedule;
import com.pm.skyhelper.repository.IntervalScheduleRepository;
import com.pm.skyhelper.repository.WeeklyScheduleRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Stream;

@Service
public class SchedulerService {
    private final IntervalScheduleRepository intervalScheduleRepository;
    private final WeeklyScheduleRepository weeklyScheduleRepository;
    // This queue contains the trigger time at a interval of 15 minutes
    List<List<Scheduler>> schedulerQueue;



    private final MotorControlService motorControlService;


    public SchedulerService(IntervalScheduleRepository intervalScheduleRepository,
                            WeeklyScheduleRepository weeklyScheduleRepository,  MotorControlService motorControlService) {
        this.intervalScheduleRepository = intervalScheduleRepository;
        this.weeklyScheduleRepository = weeklyScheduleRepository;
        this.motorControlService = motorControlService;
        this.schedulerQueue = new CopyOnWriteArrayList<>();
        for (int i = 0; i < 96; i++) {
            this.schedulerQueue.add(new CopyOnWriteArrayList<>());
        }
    }

    public WeeklySchedule getWeeklySchedule(String id) {
        id = id.substring(1);
        return weeklyScheduleRepository.findById(id).orElseThrow();
    }
    public IntervalSchedule getIntervalleySchedule(String id){
        id = id.substring(1);
        return intervalScheduleRepository.findById(id).orElseThrow();
    }

    public void addToSchedulerQueue(Scheduler scheduler) {
        // calculate the queue index based on trigger time
        int index = (scheduler.getTime().getHour() * 4) + (scheduler.getTime().getMinute() / 15);
        schedulerQueue.get(index).add(scheduler);
    }

    @Scheduled(cron = "0 0 0 * * *", zone = "Asia/Kolkata")
    public void addToScheduleByWeekly(){
        List<WeeklySchedule> weeklySchedules = weeklyScheduleRepository.findAll();
        Stream<WeeklySchedule> filteredWeeklySchedules = weeklySchedules.stream().filter(weeklySchedule -> weeklySchedule.getTriggerDay().equals(LocalDate.now().getDayOfWeek().name()));
        filteredWeeklySchedules.forEach(intervalSchedule -> {
            Scheduler schedulerOn = new Scheduler();
            schedulerOn.setMotorId(intervalSchedule.getMotor().getMotoId());
            schedulerOn.setUserId(intervalSchedule.getUserid());
            schedulerOn.setTriggerType("WEEKLY SCHEDULE");
            schedulerOn.setId("W"+intervalSchedule.getId());
            Scheduler schedulerOff = new Scheduler();
            BeanUtils.copyProperties(schedulerOn, schedulerOff);
            schedulerOn.setJob("ON");
            schedulerOff.setJob("OFF");
            schedulerOn.setTime(intervalSchedule.getOnTime());
            schedulerOff.setTime(intervalSchedule.getOffTime());
            addToSchedulerQueue(schedulerOn);
            addToSchedulerQueue(schedulerOff);
        });
        System.out.println("Adding to scheduler queue by Weekly Schedule ---------------------------------------" +LocalTime.now());
    }

    @Scheduled(cron = "0 0 0 * * *", zone = "Asia/Kolkata")
    public void addToScheduleByInterval(){
        List<IntervalSchedule> intervalSchedules = intervalScheduleRepository.findAll();
        Stream<IntervalSchedule> filteredIntervalSchedules = intervalSchedules.stream().filter(
                intervalSchedule -> intervalSchedule
                        .getLastTriggerDate()
                        .plusDays(intervalSchedule.getTriggerInterval())
                        .equals(LocalDate.now())
        );
        filteredIntervalSchedules.forEach(intervalSchedule -> {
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
            addToSchedulerQueue(schedulerOn);
            addToSchedulerQueue(schedulerOff);
        });
        System.out.println("Adding to scheduler queue by Interval Schedule ---------------------------------------" +LocalTime.now());
    }

    @Async
    public CompletableFuture<Logs> runMotorAsync(Scheduler scheduler) {
        Logs log = motorControlService.MotorController(
                scheduler.getUserId(),
                scheduler.getMotorId(),
                scheduler.getJob(),
                scheduler.getTriggerType()
        );

        try {
            if ("WEEKLY SCHEDULE".equals(scheduler.getTriggerType())) {
                WeeklySchedule weeklySchedule = getWeeklySchedule(scheduler.getId());
                weeklySchedule.getLogs().add(log);
                weeklyScheduleRepository.save(weeklySchedule);
            } else if ("INTERVAL SCHEDULE".equals(scheduler.getTriggerType())) {
                IntervalSchedule intervalSchedule = getIntervalleySchedule(scheduler.getId());
                intervalSchedule.getLogs().add(log);
                intervalScheduleRepository.save(intervalSchedule);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return CompletableFuture.completedFuture(log);
    }

    @Scheduled(cron = "50 */15 * * * *", zone = "Asia/Kolkata") // every 15 minutes at 0th second
    public void ExecuteTask(){

        List<Scheduler> schedulerListAtTime = schedulerQueue.get(0);

        List<CompletableFuture<Logs>> futures = schedulerListAtTime.stream()
                .map(this::runMotorAsync)
                .toList();

        // Wait for all async tasks to complete
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
        System.out.println("Working Every 15 min------------------------------- "+LocalTime.now().toString());
        schedulerQueue.remove(0);
        schedulerQueue.add(new CopyOnWriteArrayList<>());
    }
}
