"Cadastro de Usuário" 
Projeto de exemplo para cadastro, busca, atualização e remoção de usuários usando Spring Boot, JPA/Hibernate e banco de dados(H2).

🧾 Descrição  
Este projeto permite realizar operações básicas de CRUD (Criar, Ler, Atualizar, Excluir) para entidade **Usuário**, com os seguintes campos principais:  
Arquitetura Simples, porém organizada e fácil de explicar código. 
- id (Integer)  
- email (String, único)  
- nome (String)  

O backend foi desenvolvido com:  
- Java  
- Spring Boot  
- Hibernate / JPA  
- Banco de dados relacional (configuração conforme application.properties)  

🚀 Funcionalidades  
- Criar um novo usuário (`POST /usuario`)  
- Buscar usuário por email (`GET /usuario?email=<email>`)  
- Atualizar usuário por ID (`PUT /usuario?id=<id>`)  
- Deletar usuário por email (`DELETE /usuario?email=<email>`)  

🛠️ Tecnologias  
- Spring Boot  
- Spring Web (REST API)  
- JPA / Hibernate  
- Banco de dados (H2 - conforme configuração)  
- Lombok (para getters/setters, construtores, builder)  
- Maven para gerenciamento de dependências  

📦 Pré-requisitos  
- Java 17+ (ou a versão que você configurou)  
- Maven ou Gradle instalado  
- Banco de dados configurado (ou usar H2 em memória)  





