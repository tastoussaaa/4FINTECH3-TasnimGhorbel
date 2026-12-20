<div align="center">

# Gestion des Projets
## DevOps Full Stack CI/CD

**Projet académique | ESPRIT | 4FINTECH3**

![Build](https://img.shields.io/badge/Build%20%2319-SUCCESS-brightgreen)
![Quality Gate](https://img.shields.io/badge/Quality%20Gate-Passed-brightgreen)
![Tests](https://img.shields.io/badge/Tests-71%20passed-brightgreen)
![Coverage](https://img.shields.io/badge/Coverage-98.8%25-brightgreen)
![npm audit](https://img.shields.io/badge/npm%20audit-0%20vulnerabilities-brightgreen)

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.0-6DB33F?logo=springboot)
![Angular](https://img.shields.io/badge/Angular-22.3.4-DD0031?logo=angular)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?logo=mysql)
![Jenkins](https://img.shields.io/badge/Jenkins-CI%2FCD-D24939?logo=jenkins)
![Docker](https://img.shields.io/badge/Docker-Containerization-2496ED?logo=docker)
![Kubernetes](https://img.shields.io/badge/Kubernetes-Orchestration-326CE5?logo=kubernetes)
![SonarQube](https://img.shields.io/badge/SonarQube-Code%20Quality-4E9BCD?logo=sonarqube)
![Prometheus](https://img.shields.io/badge/Prometheus-Monitoring-E6522C?logo=prometheus)
![Grafana](https://img.shields.io/badge/Grafana-Observability-F46800?logo=grafana)

**Réalisé par Tasnim Ghorbel**

</div>

---

## Table des matières

1. [Présentation](#1-présentation)
2. [Objectifs](#2-objectifs)
3. [Architecture globale](#3-architecture-globale)
4. [Stack technique](#4-stack-technique)
5. [Structure du repository](#5-structure-du-repository)
6. [Modèle de données](#6-modèle-de-données)
7. [Installation et déploiement](#7-installation-et-déploiement)
8. [Pipeline CI/CD](#8-pipeline-cicd)
9. [Qualité du code](#9-qualité-du-code)
10. [Sécurité](#10-sécurité)
11. [Docker et Docker Hub](#11-docker-et-docker-hub)
12. [Kubernetes](#12-kubernetes)
13. [Monitoring et observabilité](#13-monitoring-et-observabilité)
14. [API REST](#14-api-rest)
15. [Résultats](#15-résultats)
16. [Interfaces](#16-interfaces)
17. [Limites et perspectives](#17-limites-et-perspectives)
18. [Auteur](#18-auteur)

---

## 1. Présentation

Ce projet s'inscrit dans le cadre du module DevOps à ESPRIT.

Il repose sur une application Full Stack de gestion des projets permettant de gérer les entreprises, les équipes, les projets et leurs détails techniques.

Le travail consiste à mettre en place une chaîne DevOps complète couvrant le cycle de vie logiciel, depuis la gestion du code source jusqu'au déploiement, à la qualité du code et à la supervision de l'application.

L'application initiale repose sur le projet pédagogique DevOps-AppGestionDesProjets. Les extensions DevOps, les tests, les configurations de déploiement et les améliorations de sécurité ont été réalisés dans le cadre de ce projet individuel.

## 2. Objectifs

- Versionner le code source avec Git et GitHub.
- Automatiser la compilation et le packaging avec Maven.
- Mettre en place des tests automatisés.
- Mesurer la couverture du code avec JaCoCo.
- Analyser la qualité du code avec SonarQube.
- Automatiser le cycle CI/CD avec Jenkins.
- Conteneuriser le backend et le frontend.
- Publier les images Docker dans Docker Hub.
- Déployer automatiquement l'application avec Docker Compose.
- Expérimenter l'orchestration avec Kubernetes.
- Superviser les performances avec Prometheus et Grafana.
- Améliorer la sécurité du code et des dépendances.

## 3. Architecture globale

```mermaid
flowchart TD
    DEV[Developer] -->|Git Push| GH[GitHub]
    GH -->|Webhook ou Poll SCM| J[Jenkins]
    J --> M[Maven Clean et Compile]
    M --> T[JUnit et Mockito]
    T --> JC[JaCoCo]
    JC --> S[SonarQube]
    S --> Q{Quality Gate}
    Q -->|Passed| P[Package et Archive]
    Q -->|Failed| F[Pipeline Failure]
    P --> DB[Docker Build Backend]
    DB --> DF[Docker Build Frontend]
    DF --> DH[Docker Hub]
    DH --> C[Docker Compose]
    DH -. Images versionnees .-> K[Kubernetes manuel]
    C --> SM[Smoke Tests]
    SM --> MAIL[Notification Email]
    F --> MAIL

    subgraph Runtime Docker
        N[Angular et Nginx]
        B[Spring Boot REST API]
        MYSQL[(MySQL)]
        V[(Volume persistant)]
        N -->|API REST| B
        B -->|JPA JDBC| MYSQL
        MYSQL --- V
    end

    C --> N
    B --> A[Actuator et Micrometer]
    PR[Prometheus] -->|Scrape| A
    G[Grafana] -->|PromQL| PR
```

L'infrastructure est hébergée sur une machine virtuelle Ubuntu créée avec Vagrant et VirtualBox.

Deux environnements de déploiement sont utilisés :

- Docker Compose : déploiement automatisé par Jenkins.
- Kubernetes : déploiement manuel sur un cluster Minikube.

## 4. Stack technique

| Catégorie | Technologie | Version utilisée |
|---|---|---|
| Virtualisation | VirtualBox et Vagrant | 7.2.22 / 2.4.9 |
| Système | Ubuntu | 22.04 |
| Backend | Spring Boot | 4.1.0 |
| Java | OpenJDK | 21, cible Java 17 |
| Frontend | Angular | 22.3.4 |
| Angular CLI | Angular CLI | 22.3.2 |
| Build frontend | Node.js / npm | 24 / 11.21.3 |
| Base de données | MySQL | 8.0 |
| ORM | Spring Data JPA / Hibernate | 7.4.1.Final pour Hibernate |
| Build backend | Maven Wrapper | 3.9.16 |
| Tests | JUnit / Mockito | Intégrés à Maven |
| Couverture | JaCoCo | 0.8.13 |
| CI/CD | Jenkins | 2.580.3 |
| Qualité | SonarQube Community Build | 26.12 |
| Conteneurisation | Docker | 29.1.3 |
| Déploiement | Docker Compose | 2.40.3 |
| Serveur web | Nginx | stable-alpine |
| Orchestration | Kubernetes | 1.37.0 |
| Cluster local | Minikube | 1.39.0 |
| Collecte | Prometheus | 3.17.0 |
| Visualisation | Grafana | 13.4.0 |

## 5. Structure du repository

```text
4FINTECH3-TasnimGhorbel/
|
|-- backend/
|   |-- src/
|   |   |-- main/
|   |   |   |-- java/tn/esprit/backend/
|   |   |   |   |-- controller/
|   |   |   |   |-- dto/
|   |   |   |   |-- entity/
|   |   |   |   |-- repository/
|   |   |   |   |-- service/
|   |   |   |-- resources/
|   |   |       |-- application.properties
|   |   |-- test/
|   |-- pom.xml
|   |-- mvnw
|   |-- Dockerfile
|   |-- .dockerignore
|
|-- frontend/
|   |-- src/
|   |-- angular.json
|   |-- package.json
|   |-- package-lock.json
|   |-- nginx.conf
|   |-- Dockerfile
|   |-- .dockerignore
|
|-- kubernetes/
|   |-- 01-namespace.yaml
|   |-- 02-configmap.yaml
|   |-- 03-mysql.yaml
|   |-- 04-backend.yaml
|   |-- 05-frontend.yaml
|   |-- README.md
|
|-- monitoring/
|   |-- prometheus.yml
|   |-- grafana-dashboard.json
|
|-- docker-compose.yml
|-- Jenkinsfile
|-- .gitignore
|-- README.md
```

Cette arborescence présente les fichiers effectivement utilisés par le pipeline. Le module backend actif est celui situé directement dans `backend/`, et non la copie imbriquée `backend/backend/`.

## 6. Modèle de données

```mermaid
erDiagram
    ENTREPRISE ||--o{ EQUIPE : regroupe
    EQUIPE }o--o{ PROJET : participe
    PROJET ||--o{ PROJET_DETAILLE : contient

    ENTREPRISE {
        Long id PK
        String nom
        String adresse
    }

    EQUIPE {
        Long id PK
        String nom
        String specialite
    }

    PROJET {
        Long id PK
        String sujet
    }

    PROJET_DETAILLE {
        Long id PK
        String description
        String technologie
        Double coutProvisoire
        LocalDate dateDebut
    }
```

L'application utilise une architecture multicouche :

- Controller : exposition des endpoints REST.
- DTO : contrôle des données reçues.
- Service : logique métier.
- Repository : accès aux données.
- Entity : représentation du modèle persistant.

## 7. Installation et déploiement

### 7.1 Prérequis

L'environnement de référence dispose de :

- Ubuntu 22.04.
- 4 Go de RAM.
- Java 21.
- Git.
- Docker et Docker Compose.
- Un accès aux images Docker Hub privées.

Node.js est fourni par l'image Docker utilisée pour construire le frontend. Son installation sur Ubuntu n'est pas nécessaire pour le déploiement conteneurisé.

### 7.2 Cloner le repository

```bash
git clone https://github.com/tastoussaaa/4FINTECH3-TasnimGhorbel.git

cd 4FINTECH3-TasnimGhorbel
```

### 7.3 Configurer le secret MySQL

```bash
umask 077
read -rs -p "MySQL password: " DB_PASSWORD
echo
printf 'DB_PASSWORD=%s\n' "$DB_PASSWORD" > .env
unset DB_PASSWORD
chmod 600 .env
```

Le fichier `.env` est exclu du versionnement Git.

Pour une installation existante, utiliser le mot de passe correspondant à la base MySQL déjà initialisée.

### 7.4 Créer le volume MySQL

```bash
docker volume create devops-mysql-data
```

### 7.5 Déploiement Docker Compose

Les images applicatives sont hébergées dans des repositories Docker Hub privés. Un compte autorisé est nécessaire.

```bash
docker login

export IMAGE_TAG=build-19
export FRONTEND_TAG=build-19

docker compose pull
docker compose up -d
docker compose ps
```

L'application est accessible sur le port 4200.

### 7.6 Vérifier le fonctionnement

```bash
curl -fsS http://localhost:8080/actuator/health

curl -fsS http://localhost:8080/entreprise/all

curl -fsS http://localhost:4200/api/entreprise/all
```

### 7.7 Compilation et tests du backend

Avec MySQL démarré :

```bash
cd backend

chmod +x mvnw

read -rs -p "MySQL password: " DB_PASSWORD
echo
export DB_PASSWORD

./mvnw clean
./mvnw compile
./mvnw test
./mvnw package -DskipTests
./mvnw install -DskipTests

unset DB_PASSWORD
```

Le livrable exécutable se trouve dans :

`backend/target/backend-1.0.0.jar`

Le rapport JaCoCo est généré dans :

`backend/target/site/jacoco/index.html`

## 8. Pipeline CI/CD

Le pipeline déclaratif est défini dans le fichier [Jenkinsfile](Jenkinsfile).

### Déclenchement

Deux mécanismes sont configurés :

- GitHub Webhook : déclenchement lors d'un push.
- Poll SCM : vérification périodique toutes les cinq minutes environ, en complément du webhook.

Le webhook utilise un tunnel HTTPS temporaire et un reverse proxy Nginx limitant les requêtes au chemin dédié. Une signature HMAC permet de vérifier l'authenticité des événements.

### Étapes du pipeline

| Etape | Description |
|---|---|
| Checkout SCM | Récupération du code GitHub |
| Clean | Nettoyage des anciens artefacts |
| Compile | Compilation Java |
| Test | Exécution des tests JUnit et Mockito |
| SonarQube Analysis | Analyse statique et import JaCoCo |
| Quality Gate | Contrôle des critères de qualité |
| Package | Construction du JAR Spring Boot |
| Archive | Archivage du JAR et du rapport JaCoCo |
| Docker Build Backend | Construction de l'image Spring Boot |
| Docker Build Frontend | Compilation Angular et image Nginx |
| Docker Push | Publication des deux images |
| Deploy Full Stack | Déploiement Docker Compose |
| Backend Smoke Test | Vérification de l'API REST |
| Frontend Smoke Test | Vérification HTTP et reverse proxy |
| Post Actions | Notification par email |

Le Quality Gate est bloquant : un résultat non conforme empêche la poursuite du pipeline.

Les tests de démarrage intègrent des tentatives répétées afin de laisser le temps à Spring Boot de devenir disponible.

### Gestion des secrets

Les identifiants utilisés par Jenkins sont conservés dans Jenkins Credentials :

| Credential ID | Usage |
|---|---|
| sonar-token | Authentification SonarQube |
| mysql-password | Connexion MySQL |
| dockerhub-credentials | Publication Docker Hub |
| gmail-smtp-credentials | Notifications email |
| github-webhook-secret | Vérification HMAC du webhook |

Aucune valeur secrète active ne doit être intégrée dans le Jenkinsfile.

## 9. Qualité du code

### Tests automatisés

Les tests vérifient les controllers, les services et le démarrage du contexte Spring.

| Classe de test | Tests |
|---|---:|
| EntrepriseServiceImplTest | 6 |
| EquipeServiceImplTest | 9 |
| ProjetServiceImplTest | 6 |
| ProjetDetailleServiceImplTest | 8 |
| EntrepriseControllerTest | 7 |
| EquipeControllerTest | 14 |
| ProjetControllerTest | 7 |
| ProjetDetailleControllerTest | 13 |
| BackendApplicationTests | 1 |
| **Total** | **71** |

Résultat confirmé lors du build 19 :

- Failures : 0.
- Errors : 0.
- Skipped : 0.
- Tests réussis : 71.

### JaCoCo

JaCoCo mesure la couverture du code Java pendant l'exécution des tests.

Derniers résultats détaillés validés :

| Métrique | Couverture |
|---|---:|
| Instructions | 99,23 % |
| Branches | 100 % |
| Lignes | 98,53 % |
| Méthodes | 98,36 % |
| Classes | 100 % |

### SonarQube

Derniers indicateurs détaillés confirmés :

| Indicateur | Résultat |
|---|---:|
| Coverage | 98,8 % |
| Duplication | 0,0 % |
| Open Issues | 0 |
| Security Issues | 0 |
| Quality Gate | Passed |

Le Quality Gate a également été validé lors du build 19.

La couverture SonarQube et la couverture des lignes JaCoCo sont des métriques distinctes.

## 10. Sécurité

### 10.1 Backend

Douze problèmes de sécurité signalés par SonarQube ont été traités.

Les principales corrections concernent :

- Remplacement des entités JPA reçues directement dans les requêtes par des DTO.
- Contrôle des attributs modifiables.
- Validation des identifiants.
- Vérification de l'existence des entités associées.
- Suppression des autorisations CORS génériques.
- Externalisation des paramètres de connexion.
- Ajout de tests de validation.

Les DTO limitent notamment le risque de modification non souhaitée des attributs persistants.

Le reverse proxy Nginx permet au frontend et à l'API de partager la même origine.

### 10.2 Frontend

L'audit npm initial a identifié 47 vulnérabilités.

| Sévérité | Avant | Après |
|---|---:|---:|
| Critical | 5 | 0 |
| High | 15 | 0 |
| Moderate | 25 | 0 |
| Low | 2 | 0 |
| **Total** | **47** | **0** |

Les dépendances Angular ont été synchronisées et le fichier package-lock.json régénéré.

Angular Core et les modules associés utilisent la version 22.3.4.

La compilation Docker et le pipeline Jenkins ont confirmé la compatibilité des dépendances mises à jour.

Les corrections ont été réalisées sans `--force` ni `--legacy-peer-deps`.

Ces résultats représentent les vulnérabilités détectées par les outils utilisés à la date de validation, et non une garantie de sécurité absolue.

## 11. Docker et Docker Hub

### Backend

L'image backend utilise Eclipse Temurin 21 JRE et exécute le fichier JAR Spring Boot.

### Frontend

L'image frontend repose sur un Multi-Stage Build :

1. Node.js installe les dépendances avec npm ci.
2. Angular génère le bundle de production.
3. Nginx héberge les fichiers statiques.
4. Nginx redirige les requêtes /api/ vers Spring Boot.

### Images publiées

| Image Docker Hub | Version Docker Compose |
|---|---|
| tastoussaaa/tasnimghorbel-4fintech3-gestionprojets | build-19 |
| tastoussaaa/tasnimghorbel-4fintech3-frontend | build-19 |
| mysql | 8.0 |

### Architecture Docker

```mermaid
flowchart LR
    U[Utilisateur] -->|4200| F[Angular Nginx]
    F -->|8080| B[Spring Boot]
    B -->|3306| M[(MySQL)]
    M --- V[(devops-mysql-data)]
```

Les services communiquent sur un réseau Docker dédié.

Le volume externe MySQL permet de conserver les données lors de la recréation des conteneurs applicatifs.

## 12. Kubernetes

Le cluster Kubernetes local a été déployé avec Minikube et le driver Docker.

Namespace utilisé : `devops`.

### Ressources mises en place

| Ressource | Usage |
|---|---|
| Namespace | Isolation logique |
| Deployment | Gestion des réplicas applicatifs |
| ReplicaSet | Maintien du nombre de Pods |
| Service ClusterIP | Communication interne |
| Service NodePort | Accès au frontend |
| ConfigMap | Configuration non sensible |
| Secret | Mot de passe MySQL |
| PersistentVolumeClaim | Stockage MySQL |
| Startup Probe | Vérification du démarrage |
| Readiness Probe | Disponibilité du service |
| Liveness Probe | Vérification de fonctionnement |

### Architecture Kubernetes

```mermaid
flowchart TD
    U[Utilisateur] --> NP[NodePort 30080]
    NP --> FP[Frontend Pod]
    FP --> BS[Backend ClusterIP]
    BS --> BP[Backend Pod]
    BP --> MS[MySQL ClusterIP]
    MS --> MP[MySQL Pod]
    MP --> PVC[PVC 1Gi]
    CM[ConfigMap] --> BP
    SC[Secret] --> BP
    SC --> MP
```

### Expérimentations validées

- Scaling horizontal manuel du backend de 1 à 2 réplicas.
- Recréation automatique d'un Pod supprimé.
- Conservation des données MySQL après recréation du Pod.
- Rolling Restart du backend.
- Rolling Update du backend et du frontend.
- Migration des images build-11 vers build-18.
- Vérification HTTP après déploiement.

Le Rolling Update final a conservé les données MySQL et le même volume persistant.

Les versions Kubernetes sont fixées à build-18, dernière version applicative validée dans le cluster.

La procédure détaillée de déploiement est disponible dans [kubernetes/README.md](kubernetes/README.md).

## 13. Monitoring et observabilité

Spring Boot Actuator et Micrometer exposent les métriques de l'application.

Prometheus collecte les métriques toutes les 15 secondes.

Grafana utilise Prometheus comme source de données pour visualiser les indicateurs.

```mermaid
flowchart LR
    B[Spring Boot] --> A[Actuator Micrometer]
    P[Prometheus] -->|Scrape 15s| A
    G[Grafana] -->|PromQL| P
```

### Configuration

- [Configuration Prometheus](monitoring/prometheus.yml)
- [Dashboard Grafana JSON](monitoring/grafana-dashboard.json)

### Dashboard Grafana

Le dashboard Gestion des Projets - Monitoring complet contient dix panneaux :

1. Application Status.
2. Application Uptime.
3. CPU Usage.
4. JVM Heap Memory.
5. JVM Memory Evolution.
6. HTTP Requests Rate.
7. HTTP Response Time.
8. HTTP Error Rate.
9. Database Connections.
10. JVM Threads.

### Dernières mesures observées

| Indicateur | Valeur |
|---|---:|
| Application Status | UP |
| Prometheus Targets | 2/2 UP |
| Application Uptime | 36,4 min |
| CPU Usage | 8,32 % |
| JVM Heap Memory | 12,77 % |
| HTTP Error Rate 5xx | 0 % |
| Application Startup | 22,283 s |
| Application Ready | 22,664 s |

Un trafic de 120 requêtes HTTP séquentielles a été généré pour vérifier la collecte et l'affichage des métriques.

Ces valeurs correspondent à une observation ponctuelle dans un environnement académique et ne constituent pas un benchmark de performance.

## 14. API REST

### Endpoints CRUD

| Méthode | Endpoint | Fonction |
|---|---|---|
| GET | /entreprise/all | Liste des entreprises |
| GET | /entreprise/get/{id} | Recherche par ID |
| POST | /entreprise/add | Ajout |
| PUT | /entreprise/update | Modification |
| DELETE | /entreprise/delete/{id} | Suppression |
| GET | /equipe/all | Liste des équipes |
| GET | /equipe/get/{id} | Recherche par ID |
| POST | /equipe/add | Ajout |
| PUT | /equipe/update | Modification |
| DELETE | /equipe/delete/{id} | Suppression |
| GET | /projet/all | Liste des projets |
| GET | /projet/get/{id} | Recherche par ID |
| POST | /projet/add | Ajout |
| PUT | /projet/update | Modification |
| DELETE | /projet/delete/{id} | Suppression |
| GET | /projet-detaille/all | Liste des détails |
| GET | /projet-detaille/get/{id} | Recherche par ID |
| POST | /projet-detaille/add | Ajout |
| PUT | /projet-detaille/update | Modification |
| DELETE | /projet-detaille/delete/{id} | Suppression |

### Endpoints d'association

| Méthode | Endpoint |
|---|---|
| GET | /equipe/by-entreprise/{entrepriseId} |
| PUT | /equipe/assign-entreprise/{equipeId}/{entrepriseId} |
| PUT | /equipe/assign-projet/{equipeId}/{projetId} |
| GET | /projet-detaille/by-projet/{projetId} |
| PUT | /projet-detaille/assign-projet/{pdId}/{projetId} |

### Endpoints de supervision

| Endpoint | Fonction |
|---|---|
| /actuator/health | Etat de santé |
| /actuator/info | Informations |
| /actuator/metrics | Métriques |
| /actuator/prometheus | Export Prometheus |

## 15. Résultats

Les résultats suivants ont été obtenus lors des validations réalisées le 20 décembre 2026.

| Critère | Résultat |
|---|---|
| Pipeline Jenkins de référence | Build 19 SUCCESS |
| Déclenchement GitHub Webhook | Validé |
| Tests automatisés | 71/71 |
| Quality Gate | Passed |
| Dernière couverture SonarQube confirmée | 98,8 % |
| Duplication du code | 0 % |
| Problèmes SonarQube corrigés | 12 |
| Vulnérabilités npm | 47 à 0 |
| Images applicatives publiées | Backend et Frontend |
| Docker Compose | build-19 |
| Kubernetes | build-18 |
| Rolling Update | Validé |
| Persistance MySQL | Validée |
| Prometheus Targets | 2/2 UP |
| Grafana | 10 panneaux |
| Notifications Jenkins | Configurées et testées |

Les badges affichés en haut du README représentent les résultats de cette validation et ne sont pas des indicateurs dynamiques.

## 16. Interfaces

Les adresses suivantes sont accessibles depuis l'environnement local Vagrant lorsque les services correspondants sont démarrés.

| Service | URL |
|---|---|
| Application Angular | http://192.168.33.11:4200 |
| Backend Spring Boot | http://192.168.33.11:8080 |
| Jenkins | http://192.168.33.11:8081 |
| SonarQube | http://192.168.33.11:9000 |
| Prometheus | http://192.168.33.11:9090 |
| Grafana | http://192.168.33.11:3000 |
| Actuator | http://192.168.33.11:8080/actuator/health |

Ces interfaces utilisent une adresse réseau privée et ne sont pas directement accessibles depuis Internet.

## 17. Limites et perspectives

L'infrastructure constitue un environnement académique local.

Les principales limites identifiées sont :

- Ressources matérielles limitées à 4 Go de RAM.
- Exécution alternée des services lourds.
- Cluster Kubernetes à un seul noeud.
- Déploiement Kubernetes manuel.
- Tunnel GitHub Webhook temporaire.
- Analyse des dépendances Maven non activée dans SonarQube.
- Absence de test de charge approfondi.
- Disponibilité continue pendant le Rolling Update non mesurée.
- Authentification applicative et gestion des rôles à renforcer.

Les perspectives d'amélioration comprennent :

- Automatisation du déploiement Kubernetes.
- Infrastructure multi-noeuds.
- Gestion centralisée des secrets.
- Analyse des vulnérabilités des images Docker.
- Analyse des dépendances Maven.
- Mise en place d'un système d'alerting.
- Tests de charge et de résilience.
- Environnement de staging distinct.
- Hébergement cloud et HTTPS permanent.

## 18. Auteur

**Tasnim Ghorbel**

- Ecole : ESPRIT
- Classe : 4FINTECH3
- Module : DevOps
- Année universitaire : 2026-2027

GitHub : [tastoussaaa](https://github.com/tastoussaaa)

Projet pédagogique initial : [DevOps-AppGestionDesProjets](https://github.com/Alaa-Rami/DevOps-AppGestionDesProjets)

---

<div align="center">

**ESPRIT | Projet DevOps Full Stack**

Continuous Integration · Continuous Deployment · Quality · Security · Observability

</div>
