package com.boossang.foreverchildhooddashboard.service;

import com.boossang.foreverchildhooddashboard.client.KakaoOAuthClient;
import com.boossang.foreverchildhooddashboard.client.KakaoUserClient;
import com.boossang.foreverchildhooddashboard.client.model.KakaoTokenRequestDto;
import com.boossang.foreverchildhooddashboard.config.KakaoProperties;
import com.boossang.foreverchildhooddashboard.domain.Member;
import com.boossang.foreverchildhooddashboard.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class MemberService {

    private final KakaoProperties kakaoProperties;
    private final KakaoOAuthClient kakaoOAuthClient;
    private final KakaoUserClient kakaoUserClient;
    private final MemberRepository memberRepository;

    public Member login(String code) {
        var tokenRequest = new KakaoTokenRequestDto();
        tokenRequest.setGrant_type("authorization_code");
        tokenRequest.setClient_id(kakaoProperties.clientId());
        tokenRequest.setClient_secret(kakaoProperties.clientSecret());
        tokenRequest.setRedirect_url(kakaoProperties.redirectUrl());
        tokenRequest.setCode(code);

        var token = kakaoOAuthClient.getToken(tokenRequest);
        if (token == null) {
            throw new IllegalStateException("Token not found");
        }

        var httpHeaders = new HttpHeaders();
        httpHeaders.set("Authorization", "Bearer %s".formatted(token.getAccess_token()));

        var user = kakaoUserClient.getUser(httpHeaders);
        if (user == null) {
            throw new IllegalStateException("User not found");
        }

        Member member = null;
        var memberOpt = memberRepository.findById(user.getId());
        if (memberOpt.isEmpty()) {
            member = new Member();
            member.setMemberId(user.getId());
            member.setEmail(user.getKakao_account().getEmail());
            memberRepository.save(member);
        } else {
            member = memberOpt.get();
        }

        return member;
    }
}
