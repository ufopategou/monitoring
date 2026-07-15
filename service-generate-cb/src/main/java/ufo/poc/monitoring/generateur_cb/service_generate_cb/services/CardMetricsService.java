package ufo.poc.monitoring.generateur_cb.service_generate_cb.services;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ufo.poc.monitoring.generateur_cb.service_generate_cb.model.GenerationEventCode;

import java.util.concurrent.TimeUnit;

@Service

public class CardMetricsService {

    private final Counter generatedCardsCounter;
    private final Counter generationErrorCounter;
    private final Timer generationTimer;
    private final MeterRegistry registry;

    public CardMetricsService(Counter generatedCardsCounter, Counter generationErrorCounter, Timer generationTimer, MeterRegistry registry) {
        this.generatedCardsCounter = generatedCardsCounter;
        this.generationErrorCounter = generationErrorCounter;
        this.generationTimer = generationTimer;
        this.registry = registry;
    }


    public void incrementGeneratedCard(String type){
        generatedCardsCounter.increment();

        registry.counter("card.generated.by.type","type", type).increment();
    }
    public void incrementErrors() {
        generationErrorCounter.increment();
    }
    public void incrementErrors(GenerationEventCode eventCode , String type){
        registry.counter("card.generation.errors",
                "code", eventCode.getCode(),
                "category", eventCode.getCategory(),
                "type",type).increment();
    }

    public void publishBatchEvent(GenerationEventCode eventCode, String type ,String lotId ){
        registry.counter("card.generation.batch.events",
                "code", eventCode.getCode(),
                "category", eventCode.getCategory(),
                "type",type,
                "lot",lotId).increment();
    }


    public void recordDuration(long durationMs) {
        Timer.builder("card.batch.duration")
                .register(registry)
                .record(durationMs, TimeUnit.MILLISECONDS);
    }

}
