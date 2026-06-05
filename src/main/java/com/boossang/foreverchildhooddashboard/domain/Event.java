package com.boossang.foreverchildhooddashboard.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "EVENT")
@Getter
@Setter
public class Event {

    @Id
    @GeneratedValue
    @Column(name = "EVENT_ID")
    private long eventId;

    @Column(name = "TITLE")
    private String title;

    @Column(name = "EVENT_DATE")
    private LocalDate eventDate;

    @Column(name = "DESCRIPTION")
    private String description;
}
