package ufo.poc.monitoring.gateway.config;

import fr.ufo.commons.logger.service.Logger;
import fr.ufo.commons.logger.service.LoggerService;
import io.micrometer.observation.ObservationRegistry;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.filter.ServerHttpObservationFilter;

import java.io.IOException;

@Configuration
public class GatewayRoutingConfig {
    private static final Logger LOGGER = LoggerService.getLogger(GatewayRoutingConfig.class);


    /**
     * Activer l'observation Micrometer globale sur le serveur Tomcat
     */
    @Bean
    public ServerHttpObservationFilter observationFilter(ObservationRegistry registry) {
        return new ServerHttpObservationFilter(registry);
    }

    /**
     * Filtre global personnalisé : s'exécute sur TOUTES les routes qui extrait l'IP du client et génère le log de transit de la Gateway.
     */
    @Bean
    public OncePerRequestFilter globalGatewayLoggingFilter() {
        return new OncePerRequestFilter() {
            @Override
            protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {


                String clientIp = request.getHeader("X-Forwarded-For");
                if (clientIp == null || clientIp.isEmpty() || "unknown".equalsIgnoreCase(clientIp)) {
                    clientIp = request.getRemoteAddr();
                }

                // injection de l'IP dans le MDC pour alimenter le %X{clientIp} du log pattern
                MDC.put("clientIp", clientIp);

                try {
                    LOGGER.info("Gateway achemine la requete [" + request.getMethod() + "] vers : " + request.getRequestURI());
                    // On continue le traitement vers le microservice cible
                    filterChain.doFilter(request, response);
                } finally {
                    // Nettoyage du MDC en fin de requête pour éviter les fuites de mémoire entre les threads
                    MDC.remove("clientIp");
                }
            }
        };
    }
}
