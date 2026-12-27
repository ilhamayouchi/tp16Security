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

Pour importer aussi le tableau **JVM (Micrometer) 4701**, exécuter `python import4701.py` avec Python 3 et le mot de passe courant dans la variable d’environnement `GRAFANA_PASSWORD` si celui-ci a changé.

## Requêtes PromQL

| Mesure | Expression |
| --- | --- |
| Traitements | `custom_requests_count_total` |
| Requêtes par seconde | `rate(http_server_requests_seconds_count{uri="/process"}[1m])` |
| Mémoire JVM en octets | `sum(jvm_memory_used_bytes)` |

## Alertes

- **Prometheus** — Exécuter `docker compose stop app`, attendre environ 20 secondes puis consulter [ApplicationDown](http://localhost:9090/alerts). La règle critique exige 10 secondes d’indisponibilité. Relancer avec `docker compose start app`.
- **Grafana** — Une latence moyenne de `/process` supérieure à 2 secondes pendant une minute déclenche un avertissement. Les courriels de test restent dans [Mailpit](http://localhost:8025).

Les ports sont limités à la machine locale. Seuls les quatre endpoints Actuator nécessaires sont exposés. Pour arrêter les services, utiliser `docker compose down`.

## Captures réelles

Pendant le [test sur GitHub Actions](https://github.com/ilhamayouchi/tp16Security/actions/runs/52127189832), Grafana affiche 53 traitements et une latence moyenne de 502 ms, proche des 500 ms simulées.

![Tableau Grafana sous charge](captures/grafana.png)

Prometheus confirme que la cible Spring Boot répond.

![Cible Prometheus disponible](captures/prometheus.png)
