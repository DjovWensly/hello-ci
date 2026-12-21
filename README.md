# hello-ci

Projet Maven minimal pour l'atelier Jenkins (Activité S2 du cours DevOps).

## Prérequis

- JDK 11 ou plus récent (`java -version`)
- Maven 3.9 ou plus récent (`mvn -version`)

## Construire en local

```bash
mvn -B clean package
java -jar target/hello-ci-1.0.0.jar Djov
```

Résultat attendu : `Tests run: 3, Failures: 0` puis `BUILD SUCCESS`.

## Dans Jenkins (job Maven)

- POM racine : `pom.xml`
- Goals et options : `clean package`
- Rapports de tests : `target/surefire-reports/` (affichés automatiquement par le job Maven)
- Artefact : `target/hello-ci-1.0.0.jar`
