package ma.ens.tp8monitoring.service;

import io.micrometer.core.instrument.Counter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class DemoService {
    private final Counter requests;

    public String processData() {
        requests.increment();
        log.info("Démarrage du traitement des données");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Traitement interrompu", e);
            throw new IllegalStateException(e);
        }
        log.info("Traitement terminé avec succès");
        return "Traitement effectué";
    }
}
