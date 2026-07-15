package ufo.poc.monitoring.generateur_cb.service_generate_cb.model;


import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Card {

    private String nom;
    private String prenom;
    private String dateNaissance;
    private String cardNumber;
    private String cardType;
    private LocalDateTime generationDate;
}
