package com.pm.skyhelper.Dto.response;

import java.time.LocalDateTime;

public class SystemUserDetailsResponse {

    private Long id;

    private String name;
    private String dialingcode;
    private String mobileNo;
    private String email;

    private Boolean emailVerified;
    private String emailOtp;
    private String mobileOtp;
    private String otpToken;

    private Integer roleId;
    private Boolean onlySelfview;

    private String password;
    private String passwd;

    private String imei;
    private Integer imeiId;


    private String fcmRegId;

    private String userType;
    private String appVersion;

    private LocalDateTime lastLoginTime;
    private LocalDateTime dateTime;

    private String profileImage;
    private String serverKey;
    private String profilePhotoPath;
    private String googleId;
    private LocalDateTime emailVerifiedAt;

    private String twoFactorSecret;


    private String twoFactorRecoveryCodes;

    private LocalDateTime twoFactorConfirmedAt;
    private String rememberToken;

    private Long currentTeamId;
    private String profilePhotoUrl;

    private Long createdBy;
    private Long updatedBy;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Integer status;

}
