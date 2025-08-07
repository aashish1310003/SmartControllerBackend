package com.pm.skyhelper.Dto.response;

import lombok.Data;

@Data
public class OtpResponse {
    private String token;
    private String output;
    private String name;
    private String email;
    private String mobile_no;
    private Long user_id;
}