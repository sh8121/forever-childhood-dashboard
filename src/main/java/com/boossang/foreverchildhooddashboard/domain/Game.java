package com.boossang.foreverchildhooddashboard.domain;

import com.boossang.foreverchildhooddashboard.constant.GameKind;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "GAME")
@Getter
@Setter
public class Game {

    @Id
    @GeneratedValue
    @Column(name = "GAME_ID")
    private long gameId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "EVENT_ID")
    private Event event;

    @Column(name = "GAME_KIND")
    @Enumerated(EnumType.STRING)
    private GameKind gameKind;

    @Column(name = "DESCRIPTION")
    private String description;
}
