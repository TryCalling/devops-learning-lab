APP_NAME=devops-learning-lab

.PHONY: test package run docker-build compose-up k8s-apply

test:
	mvn test

package:
	mvn clean package

run:
	mvn spring-boot:run

docker-build:
	docker build -t $(APP_NAME):local .

compose-up:
	docker compose up --build

k8s-apply:
	kubectl apply -f k8s/namespace.yaml
	kubectl apply -f k8s/configmap.yaml
	kubectl apply -f k8s/secret.example.yaml
	kubectl apply -f k8s/deployment.yaml
	kubectl apply -f k8s/service.yaml
	kubectl apply -f k8s/ingress.yaml
	kubectl apply -f k8s/hpa.yaml
	kubectl apply -f k8s/network-policy.yaml
