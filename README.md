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






---

## 📘 Documentação interativa (Swagger)

Com a aplicação rodando, abra `http://localhost:8082/` — a raiz leva para o Swagger UI
(`/swagger-ui/index.html`), onde dá para testar cada rota direto no navegador.

Respostas de erro:

- `404` quando o e-mail ou o id não existe: `{"erro": "Email não encontrado"}`
- `409` quando o e-mail já está cadastrado

## ✅ Testes

```bash
./mvnw test
```

Os testes de integração (`UsuarioControllerTest`) sobem a aplicação e percorrem o ciclo completo:
criar, buscar, atualizar, excluir e os casos de erro.

## ☁️ Deploy

O projeto tem `Dockerfile` e `render.yaml` para publicar no [Render](https://render.com) no plano gratuito.
A porta vem da variável `PORT` (localmente, 8082).

O console do H2 fica desligado por padrão, porque num servidor público ele permitiria executar
código remotamente. Para usar localmente: `H2_CONSOLE_ENABLED=true ./mvnw spring-boot:run`.
