package ufo.poc.monitoring.generateur_cb.service_generate_cb.config;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.boot.actuate.autoconfigure.metrics.MeterRegistryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Deprecated
public class MetricsConfiguration {

    @Bean
    public Counter generatedCardsCounter(MeterRegistry registry){
        return Counter.builder("card.generated.total")
                .description("Total generated cards")
                .register(registry);
    }

    @Bean
    public Counter generationErrorCounter(MeterRegistry registry){
        return Counter.builder("card.generated.total")
                .description("Total generation errors")
                .register(registry);
    }


    @Bean
    MeterRegistryCustomizer<MeterRegistry> metricsCommonTags() {
        return registry -> registry.config().commonTags("application", "generateur-cb");
    }


    @Bean
    public Timer generationTimer(MeterRegistry registry){
        return Timer.builder("card.generation.duration")
                .description("Batch execution duration")
                .register(registry);
    }


}
