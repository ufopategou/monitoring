package ufo.poc.monitoring.generateur_cb.service_generate_cb.utils;

import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;
import ufo.poc.monitoring.generateur_cb.service_generate_cb.model.ValidationResult;

import java.util.concurrent.ThreadLocalRandom;

@Service
@NoArgsConstructor
public class CardValidationUtils {

    public  ValidationResult validerDemande() {
        //Simulation de 40% d'échec
        int nombreAleatoire = ThreadLocalRandom.current().nextInt(100);
        return nombreAleatoire < 40 ? ValidationResult.VALIDATION_KO: ValidationResult.VALIDATION_OK;
    }
}
