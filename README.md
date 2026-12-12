# Inventory Management

Sistema de gerenciamento de estoque desenvolvido em **Java**, utilizando **JDBC** e **MySQL**, com foco na prática de programação orientada a objetos, persistência de dados e controle de concorrência.

## Tecnologias utilizadas

- **Java 25**
- **MySQL** (InnoDB)
- **JDBC**
- **Maven**
- **Git e GitHub**
- **IntelliJ IDEA**

## Funcionalidades

- Cadastro de produtos
- Consulta de produtos por ID
- Listagem de todos os produtos
- Atualização de produtos
- Exclusão de produtos
- Controle de entrada e saída de estoque
- Validação de dados dos produtos e prevenção de estoque negativo
- Controle de concorrência em operações de retirada de estoque

## Arquitetura

O projeto utiliza o padrão **DAO (Data Access Object)** com conexões isoladas por operação para separar o acesso a dados da regra de negócio e garantir segurança em execuções paralelas.

```text
com.inventory
├── application
│   ├── Program
│   └── ConcurrencyTest
├── db
│   ├── DB
│   └── DbException
└── model
    ├── dao
    │   ├── ProductDAO
    │   ├── DaoFactory
    │   └── impl
    │       └── ProductDAOImpl
    └── entities
        └── Product

```

## Controle de concorrência

Para evitar *race conditions* e estoque negativo sob acessos simultâneos, a operação de baixa no estoque utiliza uma atualização atômica condicional diretamente no banco de dados:

```sql
UPDATE product
SET quantity = quantity - ?
WHERE id = ? AND quantity >= ?;

```

Com o bloqueio em nível de linha (*row-level lock*) do motor **InnoDB** do MySQL, apenas as transações que encontram saldo suficiente conseguem efetivar a subtração; caso contrário, nenhuma linha é afetada e a aplicação lança uma `DbException`.

O comportamento é validado na classe `ConcurrencyTest`, que utiliza `Thread`, `CountDownLatch` (para sincronizar a largada simultânea das requisições) e `join()` para verificar a integridade do saldo final.

## Banco de dados

**Banco:** `inventory_management`

**Tabela principal:** `product`

| Campo | Tipo | Restrições |
| --- | --- | --- |
| `id` | `INT` | `PRIMARY KEY AUTO_INCREMENT` |
| `name` | `VARCHAR(100)` | `NOT NULL` (obrigatório) |
| `price` | `DECIMAL(10,2)` | Não pode ser negativo (`>= 0`) |
| `quantity` | `INT` | Não pode ser negativa (`>= 0`) |

### Script de criação

```sql
CREATE DATABASE IF NOT EXISTS inventory_management;
USE inventory_management;

CREATE TABLE product (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL CHECK (price >= 0),
    quantity INT NOT NULL CHECK (quantity >= 0)
);

```

## Como executar

1. Clone o repositório:
```bash
git clone git@github.com:Bex30/Inventory-Management-System.git

```


2. Execute o script SQL acima no seu servidor MySQL.
3. Configure as credenciais de acesso no arquivo `db.properties` na raiz do projeto:
```properties
user=seu_usuario
password=sua_senha
dburl=jdbc:mysql://localhost:3306/inventory_management
useSSL=false

```


4. Execute `Program` para usar o sistema ou `ConcurrencyTest` para simular requisições simultâneas.

## Objetivo do projeto

Consolidar conhecimentos de Java e desenvolvimento back-end por meio de um projeto prático, explorando JDBC, SQL, organização em camadas, tratamento de exceções e controle de concorrência.

## Melhorias futuras

* [ ] Sistema de autenticação e autorização (perfis de usuário e permissões)
* [ ] Histórico de movimentações de estoque (auditoria de entradas, saídas e ajustes)
* [ ] Relatórios e indicadores de estoque
* [ ] Migração da camada de persistência/API para Spring Boot e JPA

---

**Status:** Projeto V1 desenvolvido para consolidação de fundamentos em Java Back-end.
