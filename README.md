# Atividade de Sistemas Distribuídos - UNIVÁS

Este projeto implementa uma arquitetura de microsserviços para cálculo de frete, utilizando **Java Spring Boot**, **WebClient** e **Docker Compose**.

##  Estrutura do Projeto
- **Service-A (Gateway):** Responsável por receber as requisições, comunicar com o Service-B, gerir timeouts de 2 segundos e aplicar o mecanismo de Fallback.
- **Service-B (Freight Service):** Responsável pelo cálculo lógico do frete com base no CEP e peso.

##  Como Executar
Certifique-se de que tem o Docker instalado e, na raiz do projeto, execute:

```bash
docker compose up --build