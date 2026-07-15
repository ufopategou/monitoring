package ufo.poc.monitoring.generateur_cb.service_demande_cb.controllers;

import fr.ufo.commons.logger.service.Logger;
import fr.ufo.commons.logger.service.LoggerService;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ufo.poc.monitoring.generateur_cb.service_demande_cb.dto.DemandeCarteDto;

import java.util.Map;


@RestController
@RequestMapping("/api/demande-cb/cartes")
public class DemandeCbController {

    private static final Logger LOGGER = LoggerService.getLogger(DemandeCbController.class);

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private static final String TOPIC = "banque.cartes.demandes-generate-cb";

    public DemandeCbController(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping("/generer")
    public ResponseEntity<Map<String, String>> creerDemande(@RequestBody DemandeCarteDto demandeDto) {

        LOGGER.info("Réception d'une nouvelle demande de carte pour : {} {}", demandeDto.prenom(), demandeDto.nom());

        try {
            // Envoi asynchrone du DTO sur Kafka
            kafkaTemplate.send(TOPIC, demandeDto);

            LOGGER.info("Message publié avec succès sur le topic : {}", TOPIC);

            return ResponseEntity.ok(Map.of("statut", "DEMANDE_ENVOYEE", "message", "La demande de fabrication est en cours de traitement."
            ));

        } catch (Exception e) {
            LOGGER.error(" RREUR CRITIQUE D'ENVOI KAFKA : ", e);
            return ResponseEntity.status(500).body(Map.of("statut", "ERREUR", "message", "Impossible de joindre le broker Kafka : " + e.getMessage()
            ));
        }
    }
}