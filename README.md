<p align="center">
  <img src="https://capsule-render.vercel.app/api?type=waving&color=0:2d6a4f,50:52b788,100:b7e4c7&height=160&section=header&text=Finansee&fontSize=50&fontColor=ffffff&animation=fadeIn&fontAlignY=38&desc=See%20where%20your%20money%20goes%20%F0%9F%92%B8&descAlignY=60&descSize=16" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-Swing%20client-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Spring%20Boot-REST%20API-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" />
  <img src="https://img.shields.io/badge/SQL%20Server-database-CC2927?style=for-the-badge&logo=microsoftsqlserver&logoColor=white" />
</p>

## 💸 What is Finansee?

A personal finance app that helps you **track spending, save toward goals, and understand your habits**. A Java Swing desktop client talks to a Spring Boot REST API backed by SQL Server.

## ✨ Features

| | Screen | What you can do |
|:-:|---|---|
| 🏠 | **Dashboard** | See your balance and a summary of the current period |
| 🧾 | **Transactions** | Add income and expenses by category and browse your history |
| 🎯 | **Savings goals** | Create goals and add contributions over time |
| 📊 | **Analysis** | Charts of spending per category and period (JFreeChart) |
| 📰 | **Articles** | Short financial tips inside the app |

## 🏗️ Architecture

```mermaid
flowchart LR
    C[🖥️ Swing client<br/>MVC: views + controllers] -- HTTP / JSON --> S[🌱 Spring Boot API<br/>controllers → repositories]
    S -- JPA --> D[(🗄️ SQL Server<br/>FinanseeDB)]
```

Tables: users, accounts, categories, transactions, savings_goals, notifications, notif_settings, articles.

## 🚀 Run it locally

1. Create a SQL Server database called `FinanseeDB`. The schema and seed data load from `server/src/main/resources/schema.sql` and `data.sql` on startup.
2. Set your database credentials as environment variables:

   ```bash
   DB_USERNAME=your_sql_user
   DB_PASSWORD=your_sql_password
   ```

3. Start the API (port 8080), then run the Swing client (`MainFrame`).

## 👥 Team

A team project built with [ligarta](https://github.com/dindawijayanto/finansee-aps/graphs/contributors). 💚
