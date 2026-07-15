package ufo.poc.monitoring.generateur_cb.service_generate_cb;

import fr.ufo.commons.logger.service.Logger;
import fr.ufo.commons.logger.service.LoggerService;

import fr.ufo.commons.logger.utils.PatternLog;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.scheduling.annotation.EnableAsync;


@SpringBootApplication
@EnableKafka
@ComponentScan(basePackages = "ufo.poc.monitoring")
@EnableAsync
public class GenerateurCbApplication {

	private static final Logger LOGGER = LoggerService.getLogger(GenerateurCbApplication.class);
	public static void main(String[] args) {

		initPatternLogger();
		LOGGER.info("Début génération carte");
		SpringApplication.run(GenerateurCbApplication.class, args);
	}

	public static void initPatternLogger(){
		String pattern = PatternLog.PATTERN_LOG_GENERATE_CB;
		System.setProperty("patternLog", pattern);
	}

}
