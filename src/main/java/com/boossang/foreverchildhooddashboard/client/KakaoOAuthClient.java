package com.boossang.foreverchildhooddashboard.client;

import com.boossang.foreverchildhooddashboard.client.model.KakaoTokenRequestDto;
import com.boossang.foreverchildhooddashboard.client.model.KakaoTokenDto;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

@HttpExchange(url = "${kakao.oauth-url}")
public interface KakaoOAuthClient {

    @PostExchange(url = "/token", contentType = MediaType.APPLICATION_FORM_URLENCODED_VALUE, accept = MediaType.APPLICATION_JSON_VALUE)
    KakaoTokenDto getToken(@RequestBody KakaoTokenRequestDto tokenRequest);
}
