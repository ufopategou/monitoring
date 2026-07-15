package ufo.poc.monitoring.generateur_cb.service_generate_cb.listener;

import fr.ufo.commons.logger.service.Logger;
import fr.ufo.commons.logger.service.LoggerService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import ufo.poc.monitoring.generateur_cb.service_generate_cb.DemandeCarteDto;
import ufo.poc.monitoring.generateur_cb.service_generate_cb.GenerateurCbApplication;
import ufo.poc.monitoring.generateur_cb.service_generate_cb.model.ResponseCarte;
import ufo.poc.monitoring.generateur_cb.service_generate_cb.model.ValidationResult;
import ufo.poc.monitoring.generateur_cb.service_generate_cb.services.CardGeneratorService;
import ufo.poc.monitoring.generateur_cb.service_generate_cb.services.CsvExportService;
import ufo.poc.monitoring.generateur_cb.service_generate_cb.utils.CardValidationUtils;


@Component
public class CarteDemandeListener {
    private static final Logger LOGGER = LoggerService.getLogger(GenerateurCbApplication.class);

    private final CardGeneratorService cardGeneratorService;
    private final CsvExportService csvExportService;
    private final CardValidationUtils cardValidationUtils;

    public CarteDemandeListener(CardGeneratorService cardGeneratorService, CsvExportService csvExportService, CardValidationUtils cardValidationUtils) {
        this.cardGeneratorService = cardGeneratorService;
        this.csvExportService = csvExportService;
        this.cardValidationUtils = cardValidationUtils;
    }


    @KafkaListener(topics = "banque.cartes.demandes-generate-cb")
    public void ecouterDemandes(DemandeCarteDto demandeCarteDto) {
        LOGGER.info("La demande de : " + demandeCarteDto.nom() + " " + demandeCarteDto.prenom() +" a bien été reçu");

        ValidationResult validationResult = cardValidationUtils.validerDemande();

        if(validationResult == ValidationResult.VALIDATION_KO){
            LOGGER.error("Erreur de validation pour la generation de la carte de {} {}", demandeCarteDto.nom(), demandeCarteDto.prenom());
            //TODO UFO publication de message dans file kafka à venir
            return;
        }
        LOGGER.info("Validation OK pour {} {}", demandeCarteDto.nom(), demandeCarteDto.prenom());
         LOGGER.info("Traitement de la génération en cours...");
         ResponseCarte carteGeneree = cardGeneratorService.generateFullCard(demandeCarteDto);
         csvExportService.appendToCsv(carteGeneree);

        LOGGER.info("Creation de carte terminée et enregistrement en base...");
    }




}
