package ufo.poc.monitoring.generateur_cb.service_generate_cb.services;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

@Component
public class CardTypeService {

    private final List<String> types = List.of("VISA","MASTERCARD","AMEX");
    private final Random random = new Random();

    public String generateCardType(){
        return types.get(random.nextInt(types.size()));
    }
}
