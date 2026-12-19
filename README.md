# TP 14 Jakarta EE : Automatisation et Déploiement Spring Boot avec Bash

Dépôt : `https://github.com/lahsainiyassine/tp14-jakarta`

Application **Spring Boot 3.2.5** (`ma.ens:springbash`) tournant sur le port **`8085`** avec **Spring Data JPA** et **H2 Database**, accompagnée de scripts **Bash** d'automatisation du cycle de vie (`run.sh`, `stop.sh`, `logs.sh`, `deploy.sh`).

## Structure du projet

```text
tp14-jakarta/
├── pom.xml
├── scripts/
│   ├── run.sh                                 # Démarrage en arrière-plan (nohup -> logs/app.log)
│   ├── stop.sh                                # Arrêt propre par PID (ps aux / grep / awk / kill -9)
│   ├── logs.sh                                # Supervision des 30 dernières lignes (tail -n 30)
│   └── deploy.sh                              # Compilation JAR & lancement (mvn clean package + java -jar)
└── src/
    ├── main/
    │   ├── java/ma/ens/springbash/SpringBashApplication.java
    │   └── resources/application.properties   # server.port=8085, H2 en mémoire
    └── test/java/ma/ens/springbash/SpringBashApplicationTests.java
```

## Exécution

Sous Linux / Git Bash :
```bash
chmod +x scripts/*.sh
./scripts/run.sh
./scripts/logs.sh
./scripts/stop.sh
./scripts/deploy.sh
```

Sous Windows :
```cmd
.\mvnw.cmd clean package
java -jar target\springbash-0.0.1-SNAPSHOT.jar
```

## Captures d'écran d'exécution

### 1. Application déployée via JAR live (`http://localhost:8085/`)
![Application Spring Bash live sur 8085](screenshots/01-app-live-8085.png)

### 2. Scripts Bash d'administration (`run.sh`, `stop.sh`, `logs.sh`, `deploy.sh`)
![Scripts Bash et validation syntaxique](screenshots/02-scripts-bash-validation.png)

### 3. Tests d'intégration et build du JAR (`mvnw clean package`)
![Tests et build JAR Spring Bash](screenshots/03-package-jar-et-tests.png)
