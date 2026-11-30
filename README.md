# Cadastro de Usuário · API REST com Spring Boot

![Java](https://img.shields.io/badge/Java_21-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot_3.5-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![H2](https://img.shields.io/badge/H2-1021FF?style=flat-square&logo=databricks&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-85EA2D?style=flat-square&logo=swagger&logoColor=black)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=flat-square&logo=docker&logoColor=white)

API de CRUD de usuários feita em camadas, com documentação interativa no Swagger, testes de integração e deploy com Docker no Render. Foi meu primeiro projeto Spring Boot de ponta a ponta.

**API no ar:** https://cadastro-usuario-myh6.onrender.com/ (abre o Swagger; no plano gratuito do Render, a primeira chamada pode levar uns 50 segundos para acordar o servidor)

## Endpoints

| Método | Rota | O que faz | Erros |
|---|---|---|---|
| `POST` | `/usuario` | Cadastra um usuário | `409` se o e-mail já existe |
| `GET` | `/usuario?email={email}` | Busca pelo e-mail | `404` se não encontrar |
| `PUT` | `/usuario?id={id}` | Atualiza só os campos enviados | `404` se o id não existe |
| `DELETE` | `/usuario?email={email}` | Exclui pelo e-mail | |

Exemplo:

```bash
curl -X POST http://localhost:8082/usuario \
  -H "Content-Type: application/json" \
  -d '{"nome": "Thiago", "email": "thiago@email.com"}'

curl "http://localhost:8082/usuario?email=thiago@email.com"
# {"id":1,"email":"thiago@email.com","nome":"Thiago"}
```

Os erros voltam em JSON, por exemplo `{"erro": "Email não encontrado"}`, tratados num único `ApiExceptionHandler`.

## Arquitetura

```
src/main/java/com/projeto/cadastrousuario/
├── controller/       rotas REST, tratamento de erros e redirecionamento da raiz para o Swagger
├── business/         regras de negócio (UsuarioService) e exceções
├── infrastructure/
│   ├── entitys/      entidade Usuario (JPA)
│   └── repository/   UsuarioRepository (Spring Data JPA)
└── config/           configuração do OpenAPI
```

O controller só recebe e responde; a regra fica no service; o acesso ao banco fica no repository.

## Como rodar

Requisitos: **Java 21**. O Maven vem junto pelo wrapper (`mvnw`).

```bash
./mvnw spring-boot:run
```

Abra http://localhost:8082/ para usar o Swagger.

Com Docker:

```bash
docker build -t cadastro-usuario .
docker run -p 8082:8082 cadastro-usuario
```

## Testes

```bash
./mvnw test
```

Os testes de integração (`UsuarioControllerTest`) sobem a aplicação e percorrem o ciclo completo: criar, buscar, atualizar, excluir e os casos de erro.

## Deploy e segurança

- `Dockerfile` em duas etapas: compila com Maven e roda só com o JRE
- `render.yaml` publica no Render no plano gratuito; a porta vem da variável `PORT`
- O console do H2 fica **desligado** por padrão, porque num servidor público ele permitiria executar código remotamente. Para usar localmente: `H2_CONSOLE_ENABLED=true ./mvnw spring-boot:run`

## Tecnologias

Java 21 · Spring Boot (Web, Data JPA) · Hibernate · H2 · Lombok · springdoc-openapi · JUnit 5 · Maven · Docker

---

Feito por [Thiago Brito](https://thiagobrito.is-a.dev) · [LinkedIn](https://www.linkedin.com/in/thiago-da-costa-brito/)
