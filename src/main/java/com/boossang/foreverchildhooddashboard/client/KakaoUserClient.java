package com.boossang.foreverchildhooddashboard.client;

import com.boossang.foreverchildhooddashboard.client.model.KakaoUserDto;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange
public interface KakaoUserClient {

    @GetExchange(url = "/me", accept = MediaType.APPLICATION_JSON_VALUE)
    KakaoUserDto getUser(HttpHeaders headers);
}
