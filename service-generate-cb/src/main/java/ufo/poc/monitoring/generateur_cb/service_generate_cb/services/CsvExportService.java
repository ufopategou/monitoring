package ufo.poc.monitoring.generateur_cb.service_generate_cb.services;

import com.opencsv.CSVWriter;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import fr.ufo.commons.logger.service.Logger;
import fr.ufo.commons.logger.service.LoggerService;
import ufo.poc.monitoring.generateur_cb.service_generate_cb.model.Card;
import ufo.poc.monitoring.generateur_cb.service_generate_cb.model.ResponseCarte;


import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;


@Service
public class CsvExportService {

    private static final Logger LOGGER = LoggerService.getLogger(CsvExportService.class);
    private static final String FILE_PATH ="generated-cards.csv";

    @Async
    public  void appendToCsv(ResponseCarte carte) {
        boolean fileExists = Files.exists(Paths.get(FILE_PATH));


        synchronized (this) {
            // Utilisation du try-with-resources pour fermer automatiquement les flux
            try (FileWriter fw = new FileWriter(FILE_PATH, true);
                 PrintWriter pw = new PrintWriter(fw)) {

                // Si le fichier est nouveau, on écrit l'en-tête (Header)
                if (!fileExists) {
                    pw.println("Nom;Prenom;DateDeNaissance;Numero;TypeCarte;DateExpiration;CVV");
                }

                // 2. Écriture de la ligne de données (séparateur point-virgule pour Excel)
                pw.printf("%s;%s;%s;%s;%s;%s;%s%n",
                        carte.nom(),
                        carte.prenom(),
                        carte.dateDeNaissance(),
                        carte.numeroCarte(),
                        carte.type(),
                        carte.expiration(),
                        carte.cvv()
                );

                LOGGER.info("Informations de la carte sauvegardées avec succès dans le fichier CSV local.");

            } catch (IOException e) {
                LOGGER.error("Erreur critique lors de l'écriture dans le fichier CSV : " + e.getMessage());
            }
        }

    }
}
