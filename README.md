# 💰 Financial Planner

Aplikasi backend untuk pencatatan keuangan pribadi (income & expense) berbasis Spring Boot.  
Dirancang untuk membantu pengguna dalam memonitor pemasukan, pengeluaran, serta melihat ringkasan keuangan berdasarkan periode tertentu.

---

## 🚀 Features

- 🔐 Authentication menggunakan JWT
- 🧾 Pencatatan transaksi (income & expense)
- 📄 List transaksi dengan filter (tanggal & tipe transaksi)
- 📊 Summary laporan keuangan (berdasarkan range tanggal)
- 🗄️ Database versioning menggunakan Flyway

---

## 🛠️ Tech Stack

- Java 21
- Spring Boot
- Spring Security (JWT)
- Spring Data JPA (Hibernate)
- PostgreSQL
- Flyway

---

## 🧠 Overview

Aplikasi ini dibangun dengan pendekatan **layered architecture**:

- **Controller** → handle HTTP request/response
- **Service** → business logic
- **Repository** → akses database menggunakan JPA

Setiap user hanya dapat mengakses data transaksi miliknya sendiri melalui mekanisme authentication berbasis JWT.

---

## 📊 Use Case

- Mencatat pengeluaran harian (expense)
- Mencatat pemasukan (income)
- Melihat histori transaksi dengan filter tertentu
- Melihat total pemasukan & pengeluaran dalam periode tertentu

