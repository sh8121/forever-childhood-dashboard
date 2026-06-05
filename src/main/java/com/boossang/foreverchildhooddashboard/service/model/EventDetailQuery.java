package com.boossang.foreverchildhooddashboard.service.model;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EventDetailQuery {

    private long eventId;
    private String title;
    private LocalDate eventDate;
    private String description;
}
