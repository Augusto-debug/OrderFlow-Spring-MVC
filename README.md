# OrderFlow Spring MVC

Projeto de portfolio backend para simular um fluxo corporativo de pedidos, estoque e autenticacao usando Java 21 e Spring Boot MVC.

## Estado atual

Esta versao e uma primeira base simples em **monolito modular**. A aplicacao roda como um unico projeto Spring Boot, mas o codigo ja esta separado por dominio para facilitar a evolucao futura para microsservicos.

Dominios implementados:

- `auth`: cadastro de usuario, login, token de desenvolvimento e endpoint `/auth/me`.
- `inventory`: cadastro de produtos, listagem, busca por ID, adicao e consulta de estoque.
- `order`: criacao de pedidos, listagem, busca por ID, cancelamento e consulta de status.
- `common`: configuracao basica de seguranca e tratamento global de erros.

Todos os dados sao armazenados **em memoria**. Ao reiniciar a aplicacao, usuarios, produtos, estoques, pedidos e tokens sao perdidos.

## O que ja foi feito

- Estrutura inicial por camadas: `controller`, `service`, `repository`, `model`, `dto`, `event` e `messaging`.
- Endpoints REST basicos para autenticacao, produtos, estoque e pedidos.
- Repositorios em memoria usando `ConcurrentHashMap`.
- Senhas com hash BCrypt no cadastro de usuario.
- Token de desenvolvimento no formato `Bearer dev-token-*`.
- Expiracao de token em memoria usando `expiresAt`.
- Tratamento global de excecoes com resposta padronizada.
- Configuracao do Spring Security liberando as rotas nesta V1.
- Eventos de pedido modelados e publisher inicial com log.
- `docker-compose.yml` com RabbitMQ e tres bancos PostgreSQL opcionais.
- Testes basicos de service e inicializacao do contexto Spring.

## Tecnologias atuais

- Java 21
- Spring Boot 4.1
- Spring MVC
- Spring Security
- Maven Wrapper
- JUnit
- PostgreSQL driver disponivel no projeto, mas ainda nao usado pela aplicacao

## Proximos passos

- Adicionar Bean Validation nas requests.
- Trocar armazenamento em memoria por PostgreSQL com JPA.
- Adicionar migrations com Flyway.
- Implementar JWT real com assinatura e validacao.
- Restringir rotas por roles no Spring Security.
- Integrar RabbitMQ com publicacao e consumo reais.
- Adicionar Swagger/OpenAPI.
- Criar testes de integracao com Testcontainers.
