package ufo.poc.monitoring.generateur_cb.service_generate_cb.utils;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class CardMaskingUtil {

    public static String mask(String card){
        return card.substring(0,4)+ "****************"+ card.substring(card.length()-4);
    }
}
