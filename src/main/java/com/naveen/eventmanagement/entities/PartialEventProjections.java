package com.naveen.eventmanagement.entities;

import java.time.ZonedDateTime;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "partial", types = Event.class)
public interface PartialEventProjections {
    String geString();
    ZonedDateTime getStartTime();
    ZonedDateTime getEndTime();

}
