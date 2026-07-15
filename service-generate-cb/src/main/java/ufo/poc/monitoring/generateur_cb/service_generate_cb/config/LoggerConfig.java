package ufo.poc.monitoring.generateur_cb.service_generate_cb.config;

import fr.ufo.commons.logger.context.ExecutionContext;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoggerConfig {

    @Value("${spring.application.name:unknown-app}")
    private String appName;


    @Value("${spring.profiles.active:unknown-env}")
    private String env;

    @Bean
    public ExecutionContext executionContext() {
        return new ExecutionContext(appName, env);
    }
}
