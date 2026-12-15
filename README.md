# CodeBridge API

API RESTful desenvolvida como projeto integrador, com o objetivo de conectar **Clientes** que precisam de soluções rápidas e práticas a **Freelancers** qualificados, gerenciando todo o ciclo de projetos e propostas.

---

## Equipe de Desenvolvimento

* **Luiz** (Repositório Principal)
* **sousaaraujo226-png** — `sousa.araujo226@gmail.com`
* **andryerLuciano** — `andryervluciano@gmail.com`
* **gabrielcalixto16** — `gabrielsilvafg15@gmail.com`

---

## Tecnologias Utilizadas

* **Java 17**
* **Spring Boot 3.4.3** (Web, Data JPA, Validation, Security)
* **JWT (JSON Web Token — JJWT 0.12.6)** para autenticação stateless e controle de acesso
* **MySQL** (persistência em produção) e **H2 Database** (testes/desenvolvimento)
* **Springdoc OpenAPI / Swagger UI** documentação interativa da API
* **Lombok** e **Maven**

---

## Arquitetura e Entidades

O projeto segue uma arquitetura em camadas (`Controller`, `Service`, `Repository`, `DTO`, `Model`, `Security`, `Exception`) com os seguintes relacionamentos:

* **Usuários (`usuarios`)**: Armazena perfis do tipo `CLIENTE` e `FREELANCER` com senhas criptografadas via BCrypt.
* **Projetos (`projetos`)**: Pertencem a um `CLIENTE` (`N:1`) e transitam pelos status `ABERTO` $\rightarrow$ `EM_ANDAMENTO` $\rightarrow$ `CONCLUIDO`.
* **Propostas (`propostas`)**: Enviadas por um `FREELANCER` (`N:1`) para um `PROJETO` (`N:1`), com status `PENDENTE`, `ACEITA` ou `RECUSADA`. Ao aceitar uma proposta, as demais propostas do mesmo projeto são recusadas automaticamente.

---

## Como Configurar e Executar

### Pré-requisitos
* JDK 17 instalado
* MySQL Server ativo
* Maven 3.8+ (ou IDE como IntelliJ IDEA)

### Passo a passo

1. **Clone o repositório:**
   ```bash
   git clone https://github.com/LuizzG27/CodeBridge
   cd api-v1-definitivo