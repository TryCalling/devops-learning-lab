# devops-learning-lab

Learning-focused Spring Boot, Docker, CI/CD, Kubernetes, and Helm practice repository.

## Purpose

This repository is part of my transition from banking system support and Python automation into Automation Engineering and Junior DevOps. It is designed as a practical lab to help me understand:

- backend application packaging with Docker
- continuous integration with GitHub Actions
- CI/CD pipeline structure with Jenkins
- Kubernetes deployment concepts and cluster basics
- environment configuration, health checks, and observability basics
- autoscaling, Helm, and network policy fundamentals

## Stack

- Java 17
- Spring Boot
- Maven
- Docker
- Docker Compose
- GitHub Actions
- Jenkins
- Kubernetes
- Helm

## Project Structure

```text
.
|-- .github/workflows
|-- .dockerignore
|-- Dockerfile
|-- Jenkinsfile
|-- Makefile
|-- docker-compose.yml
|-- helm/devops-learning-lab
|-- k8s
|   |-- configmap.yaml
|   |-- deployment.yaml
|   |-- hpa.yaml
|   |-- ingress.yaml
|   |-- namespace.yaml
|   |-- network-policy.yaml
|   |-- secret.example.yaml
|   `-- service.yaml
|-- pom.xml
`-- src
```

## Features

- simple Spring Boot API endpoints
- actuator health endpoint for readiness and liveness
- multi-stage Docker build
- Docker Compose local run with health check
- GitHub Actions CI workflow
- container publish workflow for GitHub Container Registry
- Jenkins pipeline example
- Kubernetes manifests for namespace, config, secret, deployment, service, ingress, HPA, and network policy
- Helm chart for reusable deployment configuration
- Makefile shortcuts for local practice

## API Endpoints

- `GET /api/v1/hello`
- `GET /api/v1/info`
- `GET /actuator/health`
- `GET /actuator/info`

## Local Run

### Run with Maven

```bash
mvn spring-boot:run
```

Then open:

- `http://localhost:8080/api/v1/hello`
- `http://localhost:8080/api/v1/info`
- `http://localhost:8080/actuator/health`

### Run tests

```bash
mvn test
```

### Common shortcuts

```bash
make test
make package
make docker-build
make compose-up
```

## Docker

### Build image

```bash
docker build -t devops-learning-lab:local .
```

### Run container

```bash
docker run -p 8080:8080 devops-learning-lab:local
```

### Run with Compose

```bash
docker compose up --build
```

## Kubernetes Basics

This repo includes basic Kubernetes resources:

- `namespace.yaml`: creates an isolated namespace
- `configmap.yaml`: stores app config
- `secret.example.yaml`: example secret file for sensitive values
- `deployment.yaml`: runs 2 replicas of the app
- `service.yaml`: exposes the app inside the cluster
- `ingress.yaml`: example HTTP routing for external access
- `hpa.yaml`: basic autoscaling example
- `network-policy.yaml`: simple network restriction example

### Apply resources

```bash
kubectl apply -f k8s/namespace.yaml
kubectl apply -f k8s/configmap.yaml
kubectl apply -f k8s/secret.example.yaml
kubectl apply -f k8s/deployment.yaml
kubectl apply -f k8s/service.yaml
kubectl apply -f k8s/ingress.yaml
kubectl apply -f k8s/hpa.yaml
kubectl apply -f k8s/network-policy.yaml
```

### Useful commands

```bash
kubectl get pods -n devops-lab
kubectl get deployments -n devops-lab
kubectl get svc -n devops-lab
kubectl get hpa -n devops-lab
kubectl logs -n devops-lab deployment/devops-learning-lab
kubectl describe pod <pod-name> -n devops-lab
```

## Helm

This repository also includes a beginner-friendly Helm chart:

```bash
helm install devops-learning-lab ./helm/devops-learning-lab
```

It is included to practice reusable deployment configuration and environment-based values.

## CI/CD Notes

### GitHub Actions

The CI workflow:

- checks out the code
- sets up Java 17
- runs Maven tests
- builds the JAR
- builds the Docker image
- uploads the JAR artifact

### Container Publish

The `docker-publish.yml` workflow is included for GitHub Container Registry practice. It supports:

- manual run with `workflow_dispatch`
- release-based image publishing
- image tags and labels with metadata

### Jenkins

The `Jenkinsfile` demonstrates a beginner-friendly pipeline:

- checkout
- build
- test
- Docker build
- artifact archive

## Architecture

```mermaid
flowchart LR
    Dev[Developer Push] --> CI[GitHub Actions CI]
    CI --> Jar[Build JAR]
    CI --> Img[Build Docker Image]
    Img --> Registry[GHCR]
    Registry --> K8s[Kubernetes Cluster]
    K8s --> Pods[Spring Boot Pods]
    Pods --> Service[ClusterIP Service]
    Service --> Ingress[Ingress]
```

## Interview Angle

This repository is intentionally learning-focused. I use it to practice real DevOps workflow concepts step by step while growing from banking operations and automation into platform engineering.

## Next Improvements

- add monitoring with Prometheus and Grafana
- add deployment to a local Kubernetes cluster with Minikube or Kind
- add Argo CD or GitOps workflow example
- add Terraform-based infrastructure practice
