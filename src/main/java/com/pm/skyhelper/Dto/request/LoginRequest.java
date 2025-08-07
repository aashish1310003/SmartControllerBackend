package com.pm.skyhelper.Dto.request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequest {
    private String usermail;
    private String emailOtp;
    private String appVersion;

    public LoginRequest(String usermail, String emailOtp) {
        this.usermail = usermail;
        this.emailOtp = emailOtp;
        this.appVersion = "4.2.2";
    }
    public LoginRequest(String usermail) {
        this.usermail = usermail;
        this.emailOtp = "123456";
        this.appVersion = "4.2.2";
    }
}
