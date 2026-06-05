package com.dev.evaluation.services;

import com.dev.evaluation.events.FlightSavedEvent;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Service de notification.
 * Agit comme un Observateur (Observer) pour les événements de vol.
 */
@Service
@Slf4j
public class NotificationService {

    @EventListener
    public void onFlightSaved(FlightSavedEvent event) {
        log.info("[NOTIFICATION] Envoi d'email aux passagers pour le vol {} (Action: {})", 
                 event.getFlight().getFlightNumber(), event.getAction());
        System.out.println("[NOTIFICATION] Email envoyé : Le vol " + event.getFlight().getFlightNumber() + " a été mis à jour.");
    }
}
