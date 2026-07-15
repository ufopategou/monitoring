package ufo.poc.monitoring.generateur_cb.service_generate_cb.services;

import fr.ufo.commons.logger.service.Logger;
import fr.ufo.commons.logger.service.LoggerService;
import org.springframework.stereotype.Service;
import ufo.poc.monitoring.generateur_cb.service_generate_cb.DemandeCarteDto;
import ufo.poc.monitoring.generateur_cb.service_generate_cb.model.ResponseCarte;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

@Service
public class CardGeneratorService {

    private static final Logger LOGGER = LoggerService.getLogger(CardGeneratorService.class);

    private final Random random = new Random();

    public String generateCardNumber(){
        StringBuilder builder = new StringBuilder("4");

        for(int i = 0; i<15 ; i++){
            builder.append(random.nextInt(10));
        }
        return builder.toString();
    }

    public String genererDateExpiration() {
        LocalDate dateExpiration = LocalDate.now().plusYears(4);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/yy");
        String dateFormatee = dateExpiration.format(formatter);
        LOGGER.debug("Date d'expiration calculée automatiquement : {}", dateFormatee);
        return dateFormatee;
    }

    public String genererCvv() {
        // random.nextInt(900) donne un chiffre entre 0 et 899. En ajoutant 100, on a entre 100 et 999.
        int cvvId = 100 + random.nextInt(900);
        String cvvFormate = String.valueOf(cvvId);
        LOGGER.debug("CVV généré automatiquement."); // On ne loggue jamais le vrai CVV pour la sécurité
        return cvvFormate;
    }
    public ResponseCarte generateFullCard(DemandeCarteDto demandeCarteDto) {
        String numero = generateCardNumber();
        String expiration = genererDateExpiration();
        String cvv = genererCvv();
        return new ResponseCarte(demandeCarteDto.nom(), demandeCarteDto.prenom(), demandeCarteDto.dateNaissance(),
                numero, demandeCarteDto.typeCarte(), expiration, cvv);
    }


}
