package ma.ens.tp8monitoring.config;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.context.annotation.*;

@Configuration
public class LoggingConfig {
    @Bean
    Counter requests(MeterRegistry registry) {
        return registry.counter("custom.requests.count");
    }
}
