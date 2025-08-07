package com.pm.skyhelper.model;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Data
@Document
public class Scheduler implements Cloneable{
    private String id;
    private String triggerType;
    private String job;
    private LocalTime time;
    private String motorId;
    private String userId;

    @Override
    public Scheduler clone() {
        try {
            return (Scheduler) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

}
