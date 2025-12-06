# 🚀 API REST de Gerenciamento de Usuários (CRUD)

Esta é uma API REST desenvolvida em Java com Spring Boot 4.x, utilizando Spring Data JPA e MySQL para persistência de dados. A aplicação implementa o padrão CRUD (Create, Read, Update, Delete) para o recurso `User` (Usuário).

**Pacote Base do Projeto:** `com.micael.demo`

---

## 🛠️ Requisitos e Configuração

Para executar este projeto localmente, você precisará dos seguintes softwares instalados:

1.  **Java Development Kit (JDK):** Versão 17 ou superior.
2.  **MySQL Server:** Versão 8.0 ou superior.
3.  **Ferramenta de Teste:** Postman, Insomnia ou VS Code REST Client.

### Configuração do Banco de Dados

O Spring Boot está configurado para se conectar ao seu servidor MySQL local na porta padrão (`3306`).

| Configuração | Valor | Notas |
| :--- | :--- | :--- |
| **Driver** | `mysql-connector-j` | Incluído como dependência no `pom.xml`. |
| **Database** | `db_api_users` | O banco de dados será **criado automaticamente** na primeira execução, graças à propriedade `createDatabaseIfNotExist=true` no `application.properties`. |
| **Usuário** | `root` | Usuário administrador do seu MySQL. |
| **Senha** | `Marco2004@` | **Senha configurada para o usuário `root` no `application.properties`.** |

---

## ▶️ Como Rodar o Projeto

### 1. Preparação

1.  Certifique-se de que o **servidor MySQL** esteja ativo e rodando na porta **`3306`**.
2.  Abra o projeto na sua IDE (IntelliJ IDEA, VS Code, Eclipse).
3.  Garanta que todas as dependências do Maven (`pom.xml`) foram baixadas e resolvidas.

### 2. Execução

Você tem duas opções para iniciar a aplicação:

* **Opção A (IDE):** Localize a classe principal `DemoApplication.java` (no pacote `com.micael.demo`) e execute-a (botão **Run**).
* **Opção B (Terminal com Maven):** Abra o terminal na pasta raiz do projeto (onde está o `pom.xml`) e execute o comando:
    ```bash
    mvn spring-boot:run
    ```

O servidor será iniciado na porta padrão **8080**.

---

## 🌐 Endpoints da API (CRUD)

A API utiliza a URL base `http://localhost:8080/v1/users`.

| Operação | Método HTTP | Endpoint | Descrição | Corpo da Requisição (JSON Exemplo) |
| :--- | :--- | :--- | :--- | :--- |
| **CRIAR** | `POST` | `/v1/users` | Cria um novo usuário no banco de dados. | `{"username": "Marco Silva", "email": "marco@email.com", "password": "senha123"}` |
| **LISTAR** | `GET` | `/v1/users` | Retorna uma lista de todos os usuários cadastrados. | **N/A** |
| **BUSCAR** | `GET` | `/v1/users/{id}` | Retorna os detalhes de um usuário específico pelo seu UUID. | **N/A** |
| **ATUALIZAR**| `PUT` | `/v1/users/{id}` | Atualiza o nome de usuário e/ou a senha de um usuário existente. | `{"username": "Novo Nome", "password": "NovaSenha"}` |
| **DELETAR** | `DELETE`| `/v1/users/{id}` | Remove um usuário do banco de dados pelo seu UUID. | **N/A** |

### Exemplo de Teste de Criação (POST)

Para verificar se tudo está funcionando, envie a seguinte requisição no Postman:

* **URL:** `http://localhost:8080/v1/users`
* **Método:** `POST`
* **Headers:** `Content-Type: application/json`
* **Body (JSON):**
    ```json
    {
        "username": "TesteInicial",
        "email": "teste@api.com",
        "password": "senhaforte"
    }
    ```
  **Resultado Esperado:** Status de Resposta **`201 Created`**.