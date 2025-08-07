# ForumHub - API de Fórum da Alura 📚

Esta aplicação é uma API REST desenvolvida em Java com Spring Boot para simular um **fórum de perguntas e respostas**, como nos cursos da **Alura**. É um CRUD completo com autenticação via JWT, validação, paginação e filtros avançados.

O sistema permite cadastrar usuários, efetuar login com JWT, e então acessar todas as funcionalidades do fórum (CRUD de tópicos).

## 🛠️ Tecnologias utilizadas

- Java 17
- Spring Boot
- Spring Security + JWT
- Spring Data JPA
- PostgreSQL
- Flyway (migrations)
- Postman ou Insominia (para testar)
- IntelliJ IDEA (ou outra IDE)

---

## 🎯 Funcionalidades
### ✅ Cadastro de usuário
- **Endpoint:** `POST /cadastrar`
- Campos obrigatórios:
  ```json
  {
    "nome": "Seu nome",
    "email": "seu@email.com",
    "senha": "suaSenha"
  }


### 👉 Login do Usuário
- **Endpoint:** `POST /login`

Envie email e senha:

```json

{
"login": "ana@email.com",
"senha": "123456"
}
````
#### Retorna um Token JWT para autenticação nas próximas requisições.

---
## 👉 CRUD de Tópicos (Requer Token JWT)
### ✔ Criar novo tópico:
- **Endpoint:** `POST /topicos`

Exemplo de body:

```json
{
"titulo": "Dúvida sobre Spring Security",
"mensagem": "Alguém pode me ajudar?",
"nomeCurso": "Spring Boot",
"nomeAutor": "Ana Oliveira"
}

```
### ✔ Listar todos os tópicos:
- **Endpoint:** `GET /topicos`

### ✔ Filtrar tópicos por curso e ano:
- **Endpoint:** ` GET /topicos/filtrar?curso={curso}&ano={ano}`

#### Exemplo:

````
http://localhost:8080/topicos/filtrar?curso=javascript&ano=2025
````


### ✔ Atualizar tópico:
- **Endpoint:** `PUT /topicos/{id}`

Exemplo de body:
````
{
"titulo": "Tópico alterado por ID",
"mensagem": "Atualizei o conteúdo do tópico."
}
````
### ✔ Deletar tópico
- **Endpoint:** ` DELETE /topicos/deletar/{id}`

**📌Observação: Somente o usuário que criou o tópico tem permissão para deletá-lo.
Se outro usuário tentar excluir, será lançada uma exceção personalizada.**
***
## ✅ Requisitos para rodar o projeto:

- IDE Java (ex: IntelliJ, Eclipse, VS Code)

- JDK 17 ou superior

- PostgreSQL 

- Postman ou outro cliente para testes de API
---
### 🎯 Como testar:

 1. **Faça o clone deste repositório:**

````
git clone https://github.com/thalyaalves98/ForumHub.git
````
2. **Configure o Banco de Dados:**

No application.properties, adicione as configurações necessárias para o banco de dados.

3. **Execute o Projeto:**
````
./mvnw spring-boot:run
````

 4. **Cadastre um novo usuário: POST /cadastrar**

5. **Faça login para obter o token: POST /login**

6. **Copie o token e envie no Header Authorization: Bearer {seu_token}**

7. **Acesse as demais funcionalidades (CRUD de tópicos).**

---
#### Este projeto foi inspirado na API de fórum da Alura, implementado com foco em boas práticas, incluindo:


- Validação de dados com Bean Validation

- Tratamento global de exceções (@RestControllerAdvice)

- Controle de acesso com Spring Security e JWT

- Camada de serviços bem definida
---



Desenvolvido por [**Sulamita Mendes**](linkedin.com/in/sulamita-mendes-2019p) 💻✨
