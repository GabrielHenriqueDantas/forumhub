ForumHub API 🚀

O ForumHub é uma API REST desenvolvida com o ecossistema Spring, projetada para gerenciar tópicos de um fórum de discussões. O projeto foca em persistência de dados, validações de regras de negócio e segurança robusta via tokens.

🛠️ Tecnologias e Ferramentas

Java 17 & Spring Boot 3

Spring Security: Controle de acesso e autenticação.

JWT (JSON Web Token): Geração e validação de tokens para segurança stateless.

Spring Data JPA: Abstração da camada de persistência.

Flyway: Gerenciamento de migrações do banco de dados (Migrations).

Hibernate: Mapeamento Objeto-Relacional (ORM).

MySQL/PostgreSQL: Banco de dados relacional.

Lombok: Redução de código boilerplate.

Validation (Bean Validation): Validação de dados de entrada.

🔑 Segurança e Autenticação

A API utiliza um fluxo de autenticação moderno:

Login: O usuário envia credenciais para o endpoint /login.

Validação: O Spring Security valida a senha via BCryptPasswordEncoder.

Token: Se bem-sucedido, a API retorna um Token JWT.

Autorização: O token deve ser enviado no cabeçalho Authorization para acessar as rotas protegidas.

📂 Funcionalidades Principais

Tópicos:

Cadastro de novos tópicos.

Listagem com paginação e ordenação.

Detalhamento de um tópico específico.

Atualização de informações.

Exclusão (Remoção lógica ou física).

Usuários:

Autenticação e controle de perfis.
