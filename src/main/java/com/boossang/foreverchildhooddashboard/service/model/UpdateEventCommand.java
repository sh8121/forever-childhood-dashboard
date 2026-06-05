package com.boossang.foreverchildhooddashboard.service.model;

import lombok.Data;

@Data
public class UpdateEventCommand {

    private long eventId;
    private String description;
}
