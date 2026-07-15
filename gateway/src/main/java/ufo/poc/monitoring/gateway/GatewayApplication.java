package ufo.poc.monitoring.gateway;

import fr.ufo.commons.logger.service.Logger;
import fr.ufo.commons.logger.service.LoggerService;
import fr.ufo.commons.logger.utils.PatternLog;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class GatewayApplication {
	private static final Logger LOGGER = LoggerService.getLogger(GatewayApplication.class);

	public static void main(String[] args) {
		initPatternLogger();
		LOGGER.info("Starting GatewayApplication");
		SpringApplication.run(GatewayApplication.class, args);
	}
	public static void initPatternLogger(){
		String pattern = PatternLog.PATTERN_LOG_GATEWAY;
		System.setProperty("patternLog", pattern);
		// Indispensable pour que Log4j2 lise le MDC réactif de Micrometer
		System.setProperty("log4j2.ContextDataInjector", "io.micrometer.tracing.otel.bridge.Log4j2ContextDataInjector");
	}




}
