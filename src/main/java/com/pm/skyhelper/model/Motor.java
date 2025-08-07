package com.pm.skyhelper.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import java.time.LocalDateTime;
import java.util.List;

@Document
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Motor {
    @Id
    private String motoId;
    @DocumentReference(lazy = true)
    private User user;
    private String SystemMotorId;
    private String motorName;
    private String imei;
    private boolean runningStatus;
    @DocumentReference(lazy = true)
    private List<Logs> motorLogs;
    @DocumentReference(lazy = true)
    private SystemMotorDetails systemMotorDetails;
    private String bearer;
    private LocalDateTime lastUpdate;

}
