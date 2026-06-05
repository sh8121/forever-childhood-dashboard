package com.boossang.foreverchildhooddashboard.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("kakao")
public record KakaoProperties(
        String authorizationUrl,
        String clientId,
        String clientSecret,
        String redirectUrl,
        String oauthUrl,
        String userUrl
) {

}
