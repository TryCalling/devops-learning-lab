# devops-learning-lab

Learning-focused Spring Boot, Docker, CI/CD, and Kubernetes practice repository.

## Purpose

This repository is part of my transition from banking system support and Python automation into Automation Engineering and Junior DevOps. It is designed as a practical lab to help me understand:

- backend application packaging with Docker
- continuous integration with GitHub Actions
- CI/CD pipeline structure with Jenkins
- Kubernetes deployment concepts and cluster basics
- environment configuration and health checks

## Stack

- Java 17
- Spring Boot
- Maven
- Docker
- Docker Compose
- GitHub Actions
- Jenkins
- Kubernetes

## Project Structure

```text
.
|-- .github/workflows/ci.yml
|-- Dockerfile
|-- Jenkinsfile
|-- docker-compose.yml
|-- k8s
|   |-- configmap.yaml
|   |-- deployment.yaml
|   |-- ingress.yaml
|   |-- namespace.yaml
|   `-- service.yaml
|-- pom.xml
`-- src
    |-- main
    |   |-- java/com/trycalling/devopslab
    |   `-- resources
    `-- test
```

## Features

- simple Spring Boot API endpoint
- actuator health endpoint for readiness and liveness
- Docker image build
- Docker Compose local run
- CI workflow for build and test
- Jenkins pipeline example
- Kubernetes manifests for namespace, config, deployment, service, and ingress

## Local Run

### Run with Maven

```bash
mvn spring-boot:run
```

Then open:

- `http://localhost:8080/api/v1/hello`
- `http://localhost:8080/actuator/health`

### Run tests

```bash
mvn test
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
- `deployment.yaml`: runs 2 replicas of the app
- `service.yaml`: exposes the app inside the cluster
- `ingress.yaml`: example HTTP routing for external access

### Apply resources

```bash
kubectl apply -f k8s/namespace.yaml
kubectl apply -f k8s/configmap.yaml
kubectl apply -f k8s/deployment.yaml
kubectl apply -f k8s/service.yaml
kubectl apply -f k8s/ingress.yaml
```

### Useful commands

```bash
kubectl get pods -n devops-lab
kubectl get deployments -n devops-lab
kubectl get svc -n devops-lab
kubectl logs -n devops-lab deployment/devops-learning-lab
kubectl describe pod <pod-name> -n devops-lab
```

## CI/CD Notes

### GitHub Actions

The workflow:

- checks out the code
- sets up Java 17
- runs Maven tests
- builds the JAR

### Jenkins

The `Jenkinsfile` demonstrates a beginner-friendly pipeline:

- checkout
- build
- test
- package
- Docker build

## Interview Angle

This repository is intentionally learning-focused. I use it to practice real DevOps workflow concepts step by step while growing from banking operations and automation into platform engineering.

## Next Improvements

- add image push to GitHub Container Registry
- add Helm chart version
- add monitoring with Prometheus and Grafana
- add deployment to a local Kubernetes cluster with Minikube or Kind

