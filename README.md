# 🥟 API REST — Baozi Store

API REST desenvolvida em **Java com Spring Boot** para o controle básico de clientes, produtos e pedidos da **Baozi Store**, uma loja especializada em pão chinês. Projeto realizado como atividade prática da disciplina de **Desenvolvimento Web Back-End** (UNINTER).

---

## 📌 Contexto do Projeto

A Baozi Store precisava informatizar o registro de clientes, produtos e pedidos. No cenário de exemplo utilizado nos testes:
- **Cliente:** `AliniRU`
- **Produto:** `Baozi de Carne` — R$ 10,50 por unidade
- **Pedido:** 3 unidades do produto registradas no sistema

---

## 🛠️ Tecnologias Utilizadas

- **Java** & **Spring Boot**
- **Spring Data JPA**
- **Banco de Dados Relacional** (MySQL / DBeaver)
- **Postman** (para testes dos endpoints)
- **Git & GitHub**

---

## 🏗️ Arquitetura do Projeto

O projeto segue o padrão **MVC** do Spring, estruturado em camadas:

```text
src/main/java/...
├── controller/   # Camada responsável por receber e responder requisições HTTP (REST)
├── model/        # Entidades JPA (Cliente, Produto, Pedido)
└── repository/   # Interfaces de acesso a dados com Spring Data JPA
