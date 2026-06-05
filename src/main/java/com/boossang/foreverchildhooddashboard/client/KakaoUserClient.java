package com.boossang.foreverchildhooddashboard.client;

import com.boossang.foreverchildhooddashboard.client.model.KakaoUserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange(url = "${kakao.user-url}")
public interface KakaoUserClient {

    @GetExchange(url = "/me", accept = MediaType.APPLICATION_JSON_VALUE)
    KakaoUserDto getUser(HttpHeaders headers);
}
