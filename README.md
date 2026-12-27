# TP 16 — Supervision et journalisation Spring Boot

Projet Maven `ma.ens:tp8-monitoring` généré avec Spring Initializr. Chaque appel à `/process` simule 500 ms de traitement, écrit deux messages dans les logs et incrémente un compteur Micrometer.

## Démarrage

Avec Java 17, Maven et Docker Compose, exécuter à la racine du projet :

```bash
mvn clean package
docker compose up -d --build
docker compose ps
```

Pour tester Spring Boot seul, utiliser `mvn spring-boot:run` après avoir arrêté Compose.

## Vérifications

1. Appeler [process](http://localhost:8080/process) plusieurs fois. La réponse attendue est « Traitement effectué ».
2. Consulter [health](http://localhost:8080/actuator/health), [info](http://localhost:8080/actuator/info), [metrics](http://localhost:8080/actuator/metrics) et [prometheus](http://localhost:8080/actuator/prometheus).
3. Suivre les logs avec `tail -f logs/application.log` ou `Get-Content logs/application.log -Wait` sous PowerShell.
4. Vérifier la [cible Prometheus](http://localhost:9090/targets). La collecte se fait toutes les 5 secondes sur `app:8080` dans le réseau Compose.
5. Ouvrir [Grafana](http://localhost:3000/d/spring/spring). La source Prometheus et le tableau du TP sont préconfigurés. Au premier lancement local, utiliser `admin / admin` puis changer le mot de passe.


## Captures réelles

Prometheus confirme que la cible Spring Boot répond.

![Cible Prometheus disponible](captures/prometheus.png)
