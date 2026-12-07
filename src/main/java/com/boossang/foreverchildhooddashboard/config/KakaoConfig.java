package com.boossang.foreverchildhooddashboard.config;

import com.boossang.foreverchildhooddashboard.client.KakaoOAuthClient;
import com.boossang.foreverchildhooddashboard.client.KakaoUserClient;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
@EnableConfigurationProperties(KakaoProperties.class)
@RequiredArgsConstructor
public class KakaoConfig {

    private final KakaoProperties properties;

    @Bean
    public KakaoOAuthClient kakaoOAuthClient() {
        var webClient = WebClient.builder()
                .baseUrl(properties.oauthUrl())
                .build();
        var proxyFactory = HttpServiceProxyFactory.builder()
                .clientAdapter(WebClientAdapter.forClient(webClient))
                .build();

        var kakaoOAuthClient = proxyFactory.createClient(KakaoOAuthClient.class);

        return kakaoOAuthClient;
    }

    @Bean
    public KakaoUserClient kakaoUserClient() {
        var webClient = WebClient.builder()
                .baseUrl(properties.userUrl())
                .build();

        var proxyFactory = HttpServiceProxyFactory.builder()
                .clientAdapter(WebClientAdapter.forClient(webClient))
                .build();

        var kakaoUserClient = proxyFactory.createClient(KakaoUserClient.class);

        return kakaoUserClient;
    }
}
