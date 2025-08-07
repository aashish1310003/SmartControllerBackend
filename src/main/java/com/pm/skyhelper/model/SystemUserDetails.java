package com.pm.skyhelper.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


import java.time.LocalDateTime;


@Document
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SystemUserDetails {

        @Id
        private Long id;

        @JsonProperty("name")
        private String name;

        @JsonProperty("dialingcode")
        private String dialingcode;

        @JsonProperty("mobile_no")
        private String mobileNo;

        @JsonProperty("email")
        private String email;

        @JsonProperty("email_verified")
        private Boolean emailVerified;

        @JsonProperty("email_otp")
        private String emailOtp;

        @JsonProperty("mobile_otp")
        private String mobileOtp;

        @JsonProperty("otp_token")
        private String otpToken;

        @JsonProperty("role_id")
        private Integer roleId;

        @JsonProperty("only_selfview")
        private Boolean onlySelfview;

        @JsonProperty("password")
        private String password;

        @JsonProperty("passwd")
        private String passwd;

        @JsonProperty("imei")
        private String imei;

        @JsonProperty("imei_id")
        private Integer imeiId;

        @JsonProperty("fcm_reg_id")
        private String fcmRegId;

        @JsonProperty("user_type")
        private String userType;

        @JsonProperty("app_version")
        private String appVersion;

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        @JsonProperty("last_login_time")
        private LocalDateTime lastLoginTime;

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        @JsonProperty("date_time")
        private LocalDateTime dateTime;

        @JsonProperty("profile_image")
        private String profileImage;

        @JsonProperty("server_key")
        private String serverKey;

        @JsonProperty("profile_photo_path")
        private String profilePhotoPath;

        @JsonProperty("google_id")
        private String googleId;

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        @JsonProperty("email_verified_at")
        private LocalDateTime emailVerifiedAt;

        @JsonProperty("two_factor_secret")
        private String twoFactorSecret;

        @JsonProperty("two_factor_recovery_codes")
        private String twoFactorRecoveryCodes;

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        @JsonProperty("two_factor_confirmed_at")
        private LocalDateTime twoFactorConfirmedAt;

        @JsonProperty("remember_token")
        private String rememberToken;

        @JsonProperty("current_team_id")
        private Long currentTeamId;

        @JsonProperty("profile_photo_url")
        private String profilePhotoUrl;

        @JsonProperty("created_by")
        private Long createdBy;

        @JsonProperty("updated_by")
        private Long updatedBy;

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        @JsonProperty("created_at")
        private LocalDateTime createdAt;

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        @JsonProperty("updated_at")
        private LocalDateTime updatedAt;

        @JsonProperty("status")
        private Integer status;

        @Override
        public String toString() {
                return "SystemUserDetails{" +
                        "id=" + id +
                        ", name='" + name + '\'' +
                        ", dialingcode='" + dialingcode + '\'' +
                        ", mobileNo='" + mobileNo + '\'' +
                        ", email='" + email + '\'' +
                        ", emailVerified=" + emailVerified +
                        ", emailOtp='" + emailOtp + '\'' +
                        ", mobileOtp='" + mobileOtp + '\'' +
                        ", otpToken='" + otpToken + '\'' +
                        ", roleId=" + roleId +
                        ", onlySelfview=" + onlySelfview +
                        ", password='" + password + '\'' +
                        ", passwd='" + passwd + '\'' +
                        ", imei='" + imei + '\'' +
                        ", imeiId=" + imeiId +
                        ", fcmRegId='" + fcmRegId + '\'' +
                        ", userType='" + userType + '\'' +
                        ", appVersion='" + appVersion + '\'' +
                        ", lastLoginTime=" + lastLoginTime +
                        ", dateTime=" + dateTime +
                        ", profileImage='" + profileImage + '\'' +
                        ", serverKey='" + serverKey + '\'' +
                        ", profilePhotoPath='" + profilePhotoPath + '\'' +
                        ", googleId='" + googleId + '\'' +
                        ", emailVerifiedAt=" + emailVerifiedAt +
                        ", twoFactorSecret='" + twoFactorSecret + '\'' +
                        ", twoFactorRecoveryCodes='" + twoFactorRecoveryCodes + '\'' +
                        ", twoFactorConfirmedAt=" + twoFactorConfirmedAt +
                        ", rememberToken='" + rememberToken + '\'' +
                        ", currentTeamId=" + currentTeamId +
                        ", profilePhotoUrl='" + profilePhotoUrl + '\'' +
                        ", createdBy=" + createdBy +
                        ", updatedBy=" + updatedBy +
                        ", createdAt=" + createdAt +
                        ", updatedAt=" + updatedAt +
                        ", status=" + status +
                        '}';
        }
}
