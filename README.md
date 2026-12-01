# Encurtador de URL com Spring Boot e MongoDB

API REST para encurtar URLs e redirecionar os links gerados para seus endereços originais. Desenvolvida com Java, Spring Boot e MongoDB, com documentação interativa via Swagger.

A aplicação disponibiliza dois endpoints:

- **`POST /shorten-url`**: recebe uma URL completa e retorna sua versão encurtada.
- **`GET /{id}`**: redireciona para a URL original associada ao identificador.

Os links possuem validade configurada para **um minuto**. O MongoDB armazena os endereços e utiliza um índice TTL para remover os registros expirados. A escolha do banco atende ao modelo simples de documentos, que não exige relacionamentos entre entidades.

## Como executar

Com o Docker em execução, acesse a pasta que contém o arquivo de composição e execute:

```bash
docker compose up -d --build
```

Em seguida, inicie a aplicação Spring Boot:

```bash
./mvnw spring-boot:run
```

## Documentação da API

Com a aplicação em execução, acesse o Swagger:

[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
