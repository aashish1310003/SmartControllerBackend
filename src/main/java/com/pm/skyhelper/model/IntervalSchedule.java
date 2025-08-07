package com.pm.skyhelper.model;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;


@Document
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class IntervalSchedule {
    private String uuid;
    @DocumentReference(lazy = true)
    @NotNull
    private Motor motor;
    @NotNull
    private String userid;
    @NotNull
    private Integer triggerInterval;
    @NotNull
    private LocalTime onTime;
    @NotNull
    private LocalTime offTime;
    @NotNull
    private LocalDate lastTriggerDate;
    @NotNull
    private LocalDate startDate;
    @NotNull
    private LocalDate endDate;
    @DocumentReference(lazy = true)
    private List<Logs> logs;
}
