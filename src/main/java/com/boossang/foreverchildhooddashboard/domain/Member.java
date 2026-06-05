package com.boossang.foreverchildhooddashboard.domain;

import com.boossang.foreverchildhooddashboard.constant.Region;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "MEMBER")
@Getter
@Setter
public class Member {

    @Id
    @Column(name = "MEMBER_ID")
    private long memberId;

    @Column(name = "NAME")
    private String name;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "IS_MARRIED")
    @Convert(converter = BooleanToYNConverter.class)
    private boolean isMarried;

    @Column(name = "PHONE_NUMBER")
    private String phoneNumber;

    @Column(name = "REGION")
    @Enumerated(value = EnumType.STRING)
    private Region region;
}
