# 🚗 Sistema CRUD Automotivo — Spring Boot + MySQL

Projeto desenvolvido para a disciplina **Object Oriented Programming** da **UniFECAF**.

O sistema consiste em uma API REST para gerenciamento de estoque de veículos, permitindo realizar operações CRUD utilizando Java com Spring Boot e banco de dados MySQL.

---

# 📚 Tecnologias Utilizadas

* Java
* Spring Boot
* MySQL
* Maven
* JPA / Hibernate
* Thunder Client
* Visual Studio Code

---

# 🎯 Funcionalidades

✅ Cadastro de veículos
✅ Consulta de veículos
✅ Atualização de informações
✅ Remoção de veículos
✅ Integração com banco MySQL
✅ API REST com Spring Boot

---

# 📂 Estrutura do Projeto

```bash
src
 ├── controller
 ├── model
 ├── repository
 ├── service
 └── resources
```

---

# 🚘 Entidade Veículo

O sistema trabalha com os seguintes atributos:

* modelo
* marca
* ano
* cor
* preco
* quilometragem
* status

---

# ⚙️ Configuração do Banco de Dados

Criar banco MySQL:

```sql
CREATE DATABASE sistema_automotivo;
```

Configuração no arquivo:

```bash
src/main/resources/application.properties
```

---

# ▶️ Executando o Projeto

## 1 — Abrir o projeto no VS Code

## 2 — Executar a aplicação Spring Boot

Executar:

```bash
AutomotivoApplication.java
```

Ou utilizar:

```bash
Run → Start Debugging
```

---

# 🔥 Endpoints da API

## POST — Cadastrar veículo

```http
POST http://localhost:8080/veiculos
```

### JSON

```json
{
  "modelo": "Corolla",
  "marca": "Toyota",
  "ano": 2023,
  "cor": "Branco",
  "preco": 145000,
  "quilometragem": 12000,
  "status": "Disponível"
}
```

---

## GET — Listar veículos

```http
GET http://localhost:8080/veiculos
```

---

## PUT — Atualizar veículo

```http
PUT http://localhost:8080/veiculos/1
```

### JSON

```json
{
  "modelo": "Civic",
  "marca": "Honda",
  "ano": 2024,
  "cor": "Preto",
  "preco": 160000,
  "quilometragem": 5000,
  "status": "Vendido"
}
```

---

## DELETE — Remover veículo

```http
DELETE http://localhost:8080/veiculos/1
```

---

# 🧪 Testes

Os testes da API foram realizados utilizando Thunder Client dentro do Visual Studio Code.

---

# 🧠 Conceitos Aplicados

* Programação Orientada a Objetos
* Encapsulamento
* API REST
* Arquitetura em Camadas
* Integração com Banco de Dados
* CRUD

---

# 👨‍💻 Autor

Jonatha Richard de Oliveira Almiro Santos
UniFECAF — Análise e Desenvolvimento de Sistemas

---

# 🔗 GitHub

[https://github.com/JONATHA-RICHARD/sistema-automotivo-springboot](https://github.com/JONATHA-RICHARD/sistema-automotivo-springboot)
