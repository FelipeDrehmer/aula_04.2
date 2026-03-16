# Sistema de Gerenciamento de Alunos

Aplicação web desenvolvida com **Spring Boot** e **Thymeleaf** para gerenciamento de alunos.

O sistema permite cadastrar, editar, listar e excluir alunos através de uma interface web simples.

---

# Tecnologias

- Java 21
- Spring Boot
- Spring MVC
- Thymeleaf
- Maven
- HTML + CSS

---

# Funcionalidades

- Listar alunos cadastrados
- Cadastrar novos alunos
- Editar dados de alunos existentes
- Excluir alunos
- Interface web utilizando **Thymeleaf**
- Armazenamento de dados **em memória**

---

# Pré-requisitos

Antes de executar o projeto, é necessário ter instalado:

- **Java 21**
- **Maven** (ou utilizar o Maven Wrapper incluído no projeto)

---

# Como Executar

### 1. Clonar o repositório
git clone https://github.com/FelipeDrehmer/aula_04.2.git

### 2. Entrar na pasta do projeto


cd aula_04.2

cd aula_04_2


### 3. Executar a aplicação

Usando o **Maven Wrapper**:


./mvnw spring-boot:run


Ou usando **Maven instalado**:


mvn spring-boot:run

---

# Acessar a aplicação

Após iniciar o projeto, abra o navegador em:


http://localhost:8080/alunos


A aplicação será iniciada na porta **8080**.

---

# URLs Disponíveis

| URL | Método | Descrição |
|-----|--------|-----------|
| `/alunos` | GET | Lista todos os alunos |
| `/alunos/novo` | GET | Formulário para cadastro de aluno |
| `/alunos/salvar` | POST | Salvar aluno (criar ou atualizar) |
| `/alunos/editar/{id}` | GET | Formulário para editar aluno |
| `/alunos/excluir/{id}` | GET | Excluir aluno |

---

# Estrutura do Projeto


```
dev.aula.alunos/
├── AlunosApplication.java
├── controller/
│ └── AlunoController.java
├── service/
│ └── AlunoService.java
├── repository/
│ └── AlunoRepository.java
└── model/
└── Aluno.java
```

---

# Observações

- Os alunos são armazenados **em memória utilizando uma lista (`ArrayList`)**, portanto os dados são **perdidos ao reiniciar a aplicação**.
- O projeto foi desenvolvido com foco em **aprendizado de Spring Boot MVC e Thymeleaf**.
- Esta versão **não utiliza banco de dados**.