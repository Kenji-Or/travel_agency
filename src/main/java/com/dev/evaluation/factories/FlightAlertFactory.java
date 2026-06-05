package com.dev.evaluation.factories;

import com.dev.evaluation.models.FlightStatus;
import org.springframework.stereotype.Component;

@Component
public class FlightAlertFactory {

    public String generateAlert(FlightStatus status) {
        if (status == null) {
            return "Statut du vol inconnu";
        }

        return switch (status) {
            case ON_TIME -> "Vol prévu à l'heure";
            case CANCELLED -> "Vol annulé";
            default -> "Statut non géré";
        };
    }
}
