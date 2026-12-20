# Kubernetes Deployment

## Project

Gestion des Projets

Student: Tasnim Ghorbel
Class: 4FINTECH3

## Architecture

- Minikube v1.39.0
- Kubernetes v1.37.0
- Docker driver
- Angular 22 and Nginx
- Spring Boot
- MySQL 8.0
- Namespace: devops

## Start the cluster

minikube start --driver=docker --cpus=3 --memory=3072

## Load application images

minikube image load tastoussaaa/tasnimghorbel-4fintech3-gestionprojets:build-11

minikube image load tastoussaaa/tasnimghorbel-4fintech3-frontend:build-11

The private images must first be available in the local Docker Engine.

## Create namespace

minikube kubectl -- apply -f kubernetes/01-namespace.yaml

## Create MySQL Secret

read -rs -p "MySQL password: " MYSQL_PASSWORD
echo

printf 'DB_PASSWORD=%s\n' "$MYSQL_PASSWORD" | minikube kubectl -- create secret generic mysql-secret --from-env-file=/dev/stdin -n devops

unset MYSQL_PASSWORD

## Deploy configuration and database

minikube kubectl -- apply -f kubernetes/02-configmap.yaml

minikube kubectl -- apply -f kubernetes/03-mysql.yaml

minikube kubectl -- rollout status deployment/mysql -n devops --timeout=300s

## Deploy backend

minikube kubectl -- apply -f kubernetes/04-backend.yaml

minikube kubectl -- rollout status deployment/backend -n devops --timeout=300s

## Deploy frontend

minikube kubectl -- apply -f kubernetes/05-frontend.yaml

minikube kubectl -- rollout status deployment/frontend -n devops --timeout=180s

## Access application

http://MINIKUBE_IP:30080

For Windows access through the Ubuntu VM:

minikube kubectl -- port-forward -n devops service/frontend 4200:80 --address=192.168.33.11

Application URL:

http://192.168.33.11:4200

## Validation

- Horizontal scaling from one to two backend replicas
- Automatic Pod recreation
- Persistent MySQL storage after Pod deletion
- Rolling restart with the same application image
- REST API accessibility through Nginx
- Startup, readiness and liveness probes
- ClusterIP and NodePort services

## Security

Database credentials are created separately using Kubernetes Secrets.
No passwords or Docker Hub tokens are stored in Git.

## Environment limitations

Single-node educational cluster.
Docker Compose and Kubernetes use separate MySQL storage.
