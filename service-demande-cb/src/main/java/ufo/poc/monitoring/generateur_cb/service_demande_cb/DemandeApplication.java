package ufo.poc.monitoring.generateur_cb.service_demande_cb;

import fr.ufo.commons.logger.service.Logger;
import fr.ufo.commons.logger.service.LoggerService;

import fr.ufo.commons.logger.utils.PatternLog;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.scheduling.annotation.EnableScheduling;
import ufo.poc.monitoring.generateur_cb.service_demande_cb.controllers.DemandeCbController;


@EnableScheduling
@SpringBootApplication
@EnableDiscoveryClient
public class DemandeApplication {

	private static final Logger LOGGER = LoggerService.getLogger(DemandeApplication.class);

	public static void main(String[] args) {

		initPatternLogger();
		LOGGER.info("Début génération carte");
		SpringApplication.run(DemandeApplication.class, args);
	}

	public static void initPatternLogger(){
		String pattern = PatternLog.PATTERN_LOG_GENERATE_CB;
		System.setProperty("patternLog", pattern);
	}

}
