package com.dev.evaluation.services;

import com.dev.evaluation.events.FlightSavedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AuditLogService {
    private final List<String> logs = new ArrayList<>();

    public void log(String message) {
        String logEntry = LocalDateTime.now() + " : " + message;
        logs.add(logEntry);
        // Simulation d'écriture dans un journal (console)
        System.out.println("[AUDIT] " + logEntry);
    }

    @EventListener
    public void onFlightSaved(FlightSavedEvent event) {
        log("Action [" + event.getAction() + "] sur le vol " + event.getFlight().getFlightNumber());
    }

    public List<String> getAllLogs() {
        return new ArrayList<>(logs);
    }
}
