# 📌 FutureOfWork – WebServices
API de Autenticação e Gerenciamento de Usuários (SOA & WebServices)

Projeto desenvolvido para a disciplina SOA & WebServices, FIAP – Global Solution.

## 👥 Integrantes do Grupo
## Paulo Lopes	551137
## Gustavo Melo	98809
## Carlos Ganzerli	98840
🎯 Descrição do Projeto

Este projeto implementa um sistema de autenticação e gerenciamento de usuários, alinhado ao tema Future of Work e aos critérios da Global Solution.
A aplicação foi desenvolvida em Java + Spring Boot, seguindo princípios de arquitetura orientada a serviços (SOA), modulação por camadas e boas práticas de segurança.

O sistema contém:

- Criação de usuários comuns e administradores

- Login com validação de credenciais

- Geração de token JWT (JSON Web Token)

- Camadas organizadas segundo boas práticas de engenharia de software

- Tratamento global de exceções

- DTOs, Controllers, Services e Repositories estruturados

- Enum de perfis (ADMIN e USER)

- Validações com anotações customizadas

- Arquitetura de portas (ports) para entrada/saída de serviços

🧩 Objetivo do Projeto

O objetivo é fornecer um serviço backend modular e seguro, capaz de:

- Realizar autenticação via credenciais de usuário

- Gerar tokens de acesso JWT

- Permitir criação de contas com perfis diferentes

- Demonstrar práticas de segurança e boas práticas de arquitetura

- Aplicar padrões exigidos na disciplina, como:

- Entities, DTOs, Enums

- Controllers padronizados

- ResponseEntity

- Tratamento global de exceções

- Serviços isolados por responsabilidade

- Modularização e uso de Design Patterns (Ports & Adapters)



🔐 Segurança

O sistema utiliza:

- Validação de usuário

- Geração de JWT (via JwtTokenProvider)

- Configuração de segurança via SecurityFilterChain

- Criptografia de senha com BCryptPasswordEncoder

- Validação de e-mail e senha customizada

⚙️ Tecnologias Utilizadas

Java 17+
Spring Boot
Spring Web
Spring Security
Validation
Maven
Lombok
JWT (jjwt)
BCrypt
MySQL (ou outro banco configurável via application.yml)

🚀 Como Rodar o Projeto
✔️ Pré-requisitos

JDK 17+

Maven

MySQL (opcional para rodar integrações reais)

IntelliJ / Eclipse ou terminal

✔️ Passos para executar
- git clone https://github.com/paulopes1/FutureOfWork_WebServices.git
- cd FutureOfWork_WebServices/user
- mvn spring-boot:run


A API subirá em:

http://localhost:8080
