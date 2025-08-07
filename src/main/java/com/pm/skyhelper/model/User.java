package com.pm.skyhelper.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Document
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    private String userId;
    private String systemUserId;
    private String name;
    @NotNull
    @Email
    private String email;
    private String phNo;
    private String baerer;
    @DocumentReference(lazy = true)
    private List<Motor> motor;
    @DocumentReference(lazy = true)
    private SystemUserDetails systemUserDetails;
}
