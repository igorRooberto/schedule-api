# Schedule API

API REST desenvolvida em Java e Spring Boot para gerenciamento de agendamentos, com controle de disponibilidade de profissionais, duração de serviços e prevenção de conflitos de horários.

O projeto tem como objetivo desenvolver uma solução para gerenciamento de reservas, aplicando conceitos de desenvolvimento Back-End, modelagem de dados, persistência e implementação de regras de negócio.

## Funcionalidades

- Consulta de horários disponíveis por profissional, serviço e data.
- Geração dinâmica de horários considerando a duração de cada serviço.
- Controle de disponibilidade dos profissionais por dia da semana e turno.
- Verificação de conflitos entre intervalos de agendamento.
- Validação de datas e horários, impedindo agendamentos no passado.
- Registro de agendamentos associados a clientes, profissionais e serviços.
- Tratamento centralizado de exceções.
- Versionamento do banco de dados com Flyway.

## Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Linguagem de programação |
| Spring Boot | Desenvolvimento da API |
| Spring Data JPA | Persistência e acesso aos dados |
| Hibernate | Mapeamento objeto-relacional |
| PostgreSQL | Banco de dados relacional |
| Flyway | Versionamento do banco de dados |
| Maven | Gerenciamento de dependências |
| Docker | Containerização da aplicação |
| Springdoc OpenAPI | Documentação dos endpoints |

## Arquitetura do projeto

O projeto segue uma organização em camadas, separando as responsabilidades da aplicação:

- **Controller:** recebe as requisições HTTP e disponibiliza os endpoints.
- **Service:** concentra as regras de negócio e a lógica dos agendamentos.
- **Repository:** realiza as operações de persistência no banco de dados.
- **Entity:** representa as entidades do domínio.
- **DTO:** define os dados utilizados na comunicação entre cliente e API.
- **Exception:** contém as exceções personalizadas e o tratamento global de erros.

## Desafios técnicos e soluções

### 1. Prevenção de conflitos entre agendamentos

Um dos principais desafios foi desenvolver uma lógica capaz de identificar conflitos entre agendamentos, considerando todo o intervalo de atendimento, e não apenas o horário de início.

Para solucionar esse problema, foi implementada uma condição de comparação entre intervalos:

```java
currentStart.isBefore(scheduling.getEndTime())
    && currentEnd.isAfter(scheduling.getStartTime())
```

Essa condição identifica a sobreposição entre dois intervalos de horário.

Além da validação na aplicação, o PostgreSQL utiliza uma restrição de exclusão (*EXCLUDE USING GIST*) para impedir que dois agendamentos do mesmo profissional ocupem períodos sobrepostos.

### 2. Geração dinâmica de horários

Os horários disponíveis são gerados dinamicamente com base na duração do serviço e nos períodos de atendimento do profissional.

Dessa forma, serviços com durações diferentes produzem intervalos de agendamento compatíveis com o tempo necessário para cada atendimento.

### 3. Controle de disponibilidade por profissional

A disponibilidade é definida considerando o dia da semana e os turnos cadastrados para cada profissional.

A consulta combina essas informações com os agendamentos existentes para identificar os horários que ainda podem ser reservados.

### 4. Integridade e evolução do banco de dados

O Flyway é utilizado para versionar as alterações no banco de dados por meio de scripts SQL.

As migrations criam as tabelas, relacionamentos, restrições e dados iniciais dos turnos, mantendo a estrutura do banco de dados sob controle de versão.

## Banco de dados

O PostgreSQL é utilizado para armazenar as informações da aplicação.

As principais entidades do domínio são:

- **Client:** representa os clientes.
- **Professional:** representa os profissionais responsáveis pelos atendimentos.
- **ServiceItem:** representa os serviços oferecidos.
- **Shift:** representa os turnos de atendimento.
- **ProfessionalAvailability:** define a disponibilidade dos profissionais.
- **Scheduling:** representa os agendamentos realizados.

As alterações estruturais do banco são gerenciadas pelo Flyway, com scripts localizados em:

```text
src/main/resources/db/migration/
```

## Como executar o projeto

### Pré-requisitos

- Git
- Docker
- Docker Compose

### 1. Clone o repositório

```bash
git clone https://github.com/igorRooberto/schedule-api.git
```

### 2. Acesse o diretório do projeto

```bash
cd schedule-api/schedule-v1
```

### 3. Execute a aplicação

```bash
docker compose up --build
```

O Docker Compose será responsável por iniciar o banco de dados PostgreSQL e a API.

Após a inicialização, a aplicação estará disponível em:

```text
http://localhost:8080
```

Para encerrar os containers:

```bash
docker compose down
```

## Endpoints

### Consultar horários disponíveis

```http
GET /api/scheduling/available
```

**Parâmetros:**

| Parâmetro | Tipo | Descrição |
|---|---|---|
| professionalId | Long | Identificador do profissional |
| serviceId | Long | Identificador do serviço |
| appointmentDate | LocalDate | Data desejada para o agendamento |

**Exemplo:**

```http
GET /api/scheduling/available?professionalId=1&serviceId=1&appointmentDate=2026-11-20
```

### Criar agendamento

```http
POST /api/scheduling
```

**Exemplo de requisição:**

```json
{
  "clientId": 1,
  "professionalId": 1,
  "serviceId": 1,
  "appointmentDate": "2026-11-20",
  "startTime": "09:00"
}
```

## Melhorias futuras

- Implementação de testes unitários e de integração.
- Aprimoramento das validações de entrada com Bean Validation.
- Validação de vínculo entre profissionais e serviços oferecidos.
- Aprimoramento do tratamento de concorrência em agendamentos.
- Implementação de funcionalidades para atualização e cancelamento de agendamentos.
- Implementação de autenticação e autorização.

## Autor

**Igor Roberto**
