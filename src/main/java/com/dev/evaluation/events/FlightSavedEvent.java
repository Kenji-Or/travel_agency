package com.dev.evaluation.events;

import com.dev.evaluation.models.Flight;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class FlightSavedEvent extends ApplicationEvent {
    private final Flight flight;
    private final String action; // "CREATE" ou "UPDATE"

    public FlightSavedEvent(Object source, Flight flight, String action) {
        super(source);
        this.flight = flight;
        this.action = action;
    }

    public Flight getFlight() {
        return flight;
    }

    public String getAction() {
        return action;
    }
}
