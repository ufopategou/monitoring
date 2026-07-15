package ufo.poc.monitoring.generateur_cb.service_demande_cb.config;

import fr.ufo.commons.logger.service.Logger;
import fr.ufo.commons.logger.service.LoggerService;
import io.micrometer.tracing.Tracer;
import org.apache.kafka.clients.producer.ProducerRecord;

import org.slf4j.MDC;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.SendResult;

import java.util.concurrent.CompletableFuture;

@Configuration
public class KafkaTracingLogConfig {

    private static final Logger LOGGER = LoggerService.getLogger(KafkaTracingLogConfig.class);
    private final Tracer tracer;

    public KafkaTracingLogConfig(Tracer tracer) {
        this.tracer = tracer;
    }

    @Bean
    @Primary
    public KafkaTemplate<String, Object> kafkaTemplate(ProducerFactory<String, Object> pf) {

        // On surcharge 'send' pour éviter le conflit de signature
        KafkaTemplate<String, Object> template = new KafkaTemplate<>(pf) {

            @Override
            public CompletableFuture<SendResult<String, Object>> send(ProducerRecord<String, Object> record) {

                // On extrait le traceId et spanId actifs du thread HTTP
                final String traceIdPourCallback = tracer.currentSpan() != null ? tracer.currentSpan().context().traceId() : "";
                final String spanIdPourCallback = tracer.currentSpan() != null ? tracer.currentSpan().context().spanId() : "";


                //On appelle la méthode de la superclasse (KafkaTemplate)
                CompletableFuture<SendResult<String, Object>> future = super.send(record);

                //  Quand Kafka confirme la réception
                future.whenComplete((result, exception) -> {
                    try {
                        if (!traceIdPourCallback.isEmpty()) {
                            MDC.put("traceId", traceIdPourCallback);
                            MDC.put("spanId", spanIdPourCallback);
                        }

                        if (exception == null) {
                            LOGGER.info("CONFIRMATION DE KAFKA ! Topic: {} | Partition: {} | Offset: {}",
                                    result.getRecordMetadata().topic(),
                                    result.getRecordMetadata().partition(),
                                    result.getRecordMetadata().offset());
                        } else {
                            LOGGER.error("CONFIRMATION DE DANS KAFKA sur le topic [" + record.topic() + "]", exception);
                        }
                    } finally {
                        MDC.remove("traceId");
                        MDC.remove("spanId");
                    }
                });

                return future;
            }
        };

        // Active la création de la trace Micrometer qui sera poussée dans l'en-tête W3C
        template.setObservationEnabled(true);
        return template;
    }
}