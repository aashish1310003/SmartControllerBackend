package com.pm.skyhelper.service;

import com.pm.skyhelper.Dto.request.LoginRequest;
import com.pm.skyhelper.Dto.response.OtpResponse;
import com.pm.skyhelper.exception.MotorNotFoundException;
import com.pm.skyhelper.exception.UserNotFoundException;
import com.pm.skyhelper.model.SystemMotorDetails;
import com.pm.skyhelper.model.SystemUserDetails;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Service
public class SystemService {

    private final RestClient restClient;

    public SystemService(@Value("${system.baseurl}") String baseurl) {
        this.restClient = RestClient.builder()
                .baseUrl(baseurl)
                .build();
    }
    // These request Don't need token
    public Map<String, String> sendEmailOtp(String email) {
        Map<String, String> map = new HashMap<>();
        map.put("email", email);
        try {
            Map<String, String> response = restClient.post()
                    .uri(uriBuilder -> uriBuilder
                            .path("/send_email_otp")
                            .build())
                    .body(map)
                    .retrieve()
                    .body(Map.class);

//            return "Success".equalsIgnoreCase(response.get("output"));
            return response;
        } catch (RestClientResponseException ex) {
            throw new RuntimeException("OTP service failed: " + ex.getResponseBodyAsString(), ex);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public OtpResponse getLogin(LoginRequest request) {
        try {
            return restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/otpuserlogin")
                            .queryParam("usermail", request.getUsermail())
                            .queryParam("email_otp", request.getEmailOtp())
                            .queryParam("app_version", request.getAppVersion())
                            .build())
                    .retrieve()
                    .body(OtpResponse.class);
        } catch (RestClientResponseException ex) {
            throw new RuntimeException("Login Failed : " + ex.getResponseBodyAsString(), ex);
        } catch (Exception e) {
            throw new RuntimeException("Login Failed : " + e.getLocalizedMessage(), e);
        }

    }

    // Need token

    public SystemUserDetails getUserDetails(String bearer) {
        try {
            List<SystemUserDetails> users = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/getuserprofile")
                            .build())
                    .header("Authorization", "Bearer " + bearer)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            System.out.println(users.toString());
            return users.stream()
                    .findFirst()
                    .orElseThrow(() -> new UserNotFoundException("No user details found"));
        } catch (RestClientResponseException ex) {
            throw new RuntimeException("Login Failed: " + ex.getResponseBodyAsString(), ex);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public SystemMotorDetails getMotorDetails(String imie, String bearer) {
        try {
            List<SystemMotorDetails> details = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/getMotors")
                            .queryParam("imei", imie)
                            .build())
                    .header("Authorization", "Bearer "+bearer)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            System.out.println(details.toString());
            return details.stream()
                    .findFirst()
                    .orElseThrow(() -> new MotorNotFoundException("No Motor details found"));
        } catch (RestClientResponseException ex) {
            throw new RuntimeException("Login Failed failed: " + ex.getResponseBodyAsString(), ex);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String updateMotorController(String imei, String keyword, String bearer) throws Exception {
        String response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/applychange")
                        .queryParam("imei",  imei)
                        .queryParam("keyword", keyword)
                        .build())
                .header("Authorization", "Bearer "+bearer)
                .retrieve()
                .body(String.class);
        return response;
    }

}
