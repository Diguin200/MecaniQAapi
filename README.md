# MecaniQA API

Projeto da **MecâniQA Tech** — Desenvolvimento Back-end, Etapa 4: migração para Spring Data JPA, arquitetura em camadas e desenvolvimento de uma API REST.

## Contexto

A MecâniQA Tech é uma startup voltada ao desenvolvimento de soluções tecnológicas para oficinas mecânicas. A MecaniQA API tem como objetivo centralizar o gerenciamento de peças, serviços, ordens de serviço e pedidos de peças, disponibilizando recursos por meio de uma API REST.

Nesta etapa, o projeto contempla:

- Desenvolvimento da API com **Java 21 e Spring Boot**;
- Persistência de dados em **MySQL**, utilizando Spring Data JPA e Hibernate;
- Separação de responsabilidades por meio de arquitetura em camadas;
- Utilização de DTOs e Mappers para transferência e conversão de dados;
- Validação de dados, regras de negócio e tratamento de exceções personalizadas;
- Disponibilização de endpoints HTTP para gerenciamento dos recursos da oficina.

## Tecnologias utilizadas

| Tecnologia | Finalidade |
| --- | --- |
| Java 21 | Linguagem de desenvolvimento |
| Spring Boot | Desenvolvimento da API REST |
| MySQL | Banco de dados relacional |
| Spring Data JPA / Hibernate | Persistência ORM |
| Maven | Gerenciamento de dependências e build |
| JSON | Formato de troca de dados |
| Git e GitHub | Controle de versão |

## Estrutura do repositório

```text
.
├── .mvn/wrapper/          # Maven Wrapper
├── apresentacoes/         # Materiais de apresentação
├── database/
│   └── mecaniqa.sql       # Inicialização do banco de dados
├── src/                   # Código-fonte da aplicação
├── .gitattributes
├── .gitignore
├── mvnw                   # Maven Wrapper (Linux/macOS)
├── mvnw.cmd               # Maven Wrapper (Windows)
├── pom.xml                # Configuração e dependências Maven
└── README.md              # Documentação do projeto
```

## Arquitetura da aplicação

A aplicação adota uma arquitetura em camadas, permitindo separar a comunicação HTTP, as regras de negócio e a persistência de dados.

```mermaid
flowchart TD
    A[Cliente HTTP] --> B[Controller]
    B --> C[Service]
    C --> D[Repository]
    D --> E[(MySQL)]
    D -.-> F[Hibernate / Entidades JPA]
    C -.-> G[DTO e Mapper]
    B -.-> H[GlobalExceptionHandler]
```

| Componente | Responsabilidade |
| --- | --- |
| Controller | Receber requisições, trabalhar com DTOs e retornar respostas HTTP |
| Service | Validar dados, executar regras de negócio e realizar cálculos |
| Repository | Persistir entidades via JpaRepository |
| Mapper | Converter objetos de domínio em DTOs e vice-versa |
| Entidades JPA | Mapear tabelas e relacionamentos |
| Exception | Representar erros específicos da aplicação |
| Spring IoC | Gerenciar beans e injeção de dependências |

## Funcionalidades

### Peças

Cadastro, consulta, atualização e exclusão de peças.

### Serviços

Cadastro, consulta, atualização e exclusão de serviços oferecidos pela oficina.

### Ordens de serviço

Criação, consulta, exclusão e atualização do status das ordens de serviço.

### Pedidos de peças

Criação e consulta de pedidos, inclusão de itens, cálculo do valor total, alteração de status e exclusão de pedidos.

## Persistência de dados

A persistência utiliza interfaces `JpaRepository`, entidades `@Entity` e relacionamentos `@OneToMany` e `@ManyToOne`. Peças e serviços preservam UUIDs String; ordens, pedidos e itens usam Long com IDENTITY. Os serviços utilizam `@Transactional` e os mappers são componentes injetados por construtor. O `GlobalExceptionHandler` centraliza erros HTTP 400, 404, 409 e 500. A migração foi gerada com IA (ChatGPT), preservando os DTOs e rotas da OAT 3.

O script `database/mecaniqa.sql` disponibiliza a estrutura e os dados iniciais necessários à aplicação.

## Como rodar — Ambiente local

Pré-requisitos: Java 21, MySQL em execução e Git. O Maven Wrapper incluído no projeto permite executar o build sem instalar o Maven separadamente.

### 1. Clonar o repositório

```bash
git clone https://github.com/Diguin200/MecaniQAapi.git
cd MecaniQAapi
```

### 2. Inicializar o banco de dados

Em um terminal compatível com redirecionamento de entrada, como CMD ou Bash:

```bash
mysql -u root -p < database/mecaniqa.sql
```

Alternativamente, execute o script SQL pelo MySQL Workbench. **Atenção:** o script contém DROP TABLE e apaga dados existentes. Use apenas em banco de testes ou após backup. Se o banco da OAT 3 já existe, não é necessário executar novamente.

### 3. Configurar a conexão

Ajuste as credenciais no `application.properties` ou configure as variáveis de ambiente abaixo:

| Variável | Descrição |
| --- | --- |
| `DB_URL` | URL JDBC do banco MySQL |
| `DB_USER` | Usuário do banco |
| `DB_PASSWORD` | Senha do banco |

Não versione credenciais reais no GitHub.

### 4. Executar a aplicação

Windows (PowerShell):

```powershell
.\mvnw.cmd spring-boot:run
```

Linux/macOS:

```bash
./mvnw spring-boot:run
```

A API utiliza a porta **8081**. URL base: `http://localhost:8081/api`.

## Endpoints da API

### Peças

| Método | Endpoint | Descrição |
| --- | --- | --- |
| GET | `/api/pecas` | Listar peças |
| GET | `/api/pecas/{codigo}` | Consultar peça |
| POST | `/api/pecas` | Cadastrar peça |
| PUT | `/api/pecas/{codigo}` | Atualizar peça |
| DELETE | `/api/pecas/{codigo}` | Excluir peça |

### Serviços

| Método | Endpoint | Descrição |
| --- | --- | --- |
| GET | `/api/servicos` | Listar serviços |
| GET | `/api/servicos/{codigo}` | Consultar serviço |
| POST | `/api/servicos` | Cadastrar serviço |
| PUT | `/api/servicos/{codigo}` | Atualizar serviço |
| DELETE | `/api/servicos/{codigo}` | Excluir serviço |

### Ordens de serviço

| Método | Endpoint | Descrição |
| --- | --- | --- |
| GET | `/api/ordens-servico` | Listar ordens |
| GET | `/api/ordens-servico/{id}` | Consultar ordem |
| POST | `/api/ordens-servico` | Criar ordem |
| DELETE | `/api/ordens-servico/{id}` | Excluir ordem |
| PATCH | `/api/ordens-servico/{id}/status` | Alterar status |

### Pedidos de peças

| Método | Endpoint | Descrição |
| --- | --- | --- |
| GET | `/api/pedidos-pecas` | Listar pedidos |
| GET | `/api/pedidos-pecas/{id}` | Consultar pedido |
| POST | `/api/pedidos-pecas` | Criar pedido |
| DELETE | `/api/pedidos-pecas/{id}` | Excluir pedido |
| POST | `/api/pedidos-pecas/{id}/itens` | Adicionar item |
| PATCH | `/api/pedidos-pecas/{id}/status` | Alterar status |

## Tratamento de exceções

O tratamento de erros utiliza exceções personalizadas, como `DadosInvalidosException` e `PecaNaoEncontradaException`, e um `GlobalExceptionHandler` com `@RestControllerAdvice` para retornar os códigos HTTP adequados.

| Código HTTP | Significado |
| --- | --- |
| 200 | Operação realizada com sucesso |
| 201 | Recurso criado |
| 204 | Sucesso sem conteúdo de resposta |
| 400 | Dados inválidos |
| 404 | Recurso não encontrado |
| 409 | Conflito com regra de negócio |
| 500 | Erro interno ou de banco de dados |

## Validação rápida

Com a aplicação em execução, consulte os recursos pelo PowerShell:

```powershell
Invoke-RestMethod -Uri "http://localhost:8081/api/pecas"
Invoke-RestMethod -Uri "http://localhost:8081/api/servicos"
Invoke-RestMethod -Uri "http://localhost:8081/api/ordens-servico"
Invoke-RestMethod -Uri "http://localhost:8081/api/pedidos-pecas"
```

### Exemplo — Adicionar uma peça ao pedido

Utilize o código de uma peça existente e o ID de um pedido previamente cadastrado. O exemplo considera o pedido de ID 1 e uma peça dos dados iniciais.

```json
{
  "codigoPeca": "11111111-1111-1111-1111-111111111111",
  "quantidade": 2
}
```

```powershell
$body = @{
    codigoPeca = "11111111-1111-1111-1111-111111111111"
    quantidade = 2
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8081/api/pedidos-pecas/1/itens" `
    -Method Post -ContentType "application/json" -Body $body
```

## Build e testes

Para executar a etapa de testes configurada pelo Maven e gerar o pacote da aplicação, utilize:

```powershell
.\mvnw.cmd test
.\mvnw.cmd clean package
```

No Linux/macOS, substitua `.\mvnw.cmd` por `./mvnw`.

## Conceitos aplicados

- Programação orientada a objetos;
- Interfaces e generics;
- Separação de responsabilidades;
- Padrões Repository, DTO e Mapper;
- Operações CRUD e consultas SQL;
- Comunicação REST e códigos de resposta HTTP;
- Tratamento de exceções e validação de regras de negócio.

## Considerações finais

O projeto integra conceitos de desenvolvimento back-end, orientação a objetos e persistência relacional em uma solução voltada à gestão de oficinas mecânicas. A arquitetura em camadas favorece a manutenção e a evolução da aplicação, mantendo as responsabilidades de cada componente separadas.

---

**MecâniQA Tech — MecaniQA API**
