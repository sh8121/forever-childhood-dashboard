package com.boossang.foreverchildhooddashboard.client.model;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class KakaoUserDto {
    private long id;
    private LocalDateTime connected_at;
    private KakaoAccountDto kakao_account;

    @Data
    public static class KakaoAccountDto {
        private String email;
    }
}
