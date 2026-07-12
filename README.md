<div align="center">

# 🎓 College ERP Management System

A full-stack, role-based College ERP built with **React**, **Spring Boot 3**, and **MySQL** —
designed with production-grade architecture: JWT auth, layered backend, Dockerized deployment.

[![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3-brightgreen?logo=spring&logoColor=white)](https://spring.io/projects/spring-boot)
[![React](https://img.shields.io/badge/React-18-61DAFB?logo=react&logoColor=black)](https://react.dev/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?logo=mysql&logoColor=white)](https://www.mysql.com/)
[![Docker](https://img.shields.io/badge/Docker-Ready-2496ED?logo=docker&logoColor=white)](https://www.docker.com/)
[![JWT](https://img.shields.io/badge/Auth-JWT-black?logo=jsonwebtokens)](https://jwt.io/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

[Features](#-features) • [Screenshots](#-screenshots) • [Tech Stack](#-tech-stack) • [Quick Start](#-quick-start) • [API Docs](#-api-overview) • [Roadmap](#-roadmap)

</div>

---

## 📌 About

This project implements the **core loop of a College ERP system** — Authentication, Admin
management, Student and Faculty modules — with a clean, layered architecture that mirrors how
production systems are actually built: `Entity → Repository → Service → Controller` on the
backend, and reusable components + protected routing on the frontend.

It's built as **Phase 1** of a larger ERP spec, with Attendance, Exams, Fees, and other modules
planned on top of the same architecture (see [Roadmap](#-roadmap)).

---

## ✨ Features

### 🔐 Authentication & Security
- JWT-based authentication with access + refresh tokens
- BCrypt password hashing
- Role-based authorization (`SUPER_ADMIN`, `ADMIN`, `STUDENT`, `FACULTY`) enforced at the API layer
- Auto token refresh on expiry
- Global exception handling with consistent API response shape

### 👨‍💼 Admin Module
- Full CRUD on Students and Faculty
- Department management
- Live dashboard with student/faculty counts

### 🎓 Student Module
- Self-service profile view (roll number, branch, semester, department, contact)

### 👨‍🏫 Faculty Module
- Self-service profile view (employee ID, designation, qualification, department)

### 🛠️ Engineering
- Swagger / OpenAPI docs out of the box
- Docker & Docker Compose — one command spins up MySQL + backend + frontend
- Responsive UI (mobile / tablet / desktop)
- Input validation, CORS configuration, secure headers

---

## 📸 Screenshots

> Run the project locally and drop your screenshots into `docs/screenshots/` — see
> [`docs/screenshots/README.md`](docs/screenshots/README.md) for exact filenames and instructions.

| Login | Admin Dashboard |
|---|---|
| ![Login](docs/screenshots/login.png) | ![Admin Dashboard](docs/screenshots/admin-dashboard.png) |

| Student Management | Swagger API Docs |
|---|---|
| ![Students](docs/screenshots/admin-students.png) | ![Swagger](docs/screenshots/swagger.png) |

---

## 🏗️ Architecture

```mermaid
flowchart LR
    subgraph Client["React Frontend (Vite + Tailwind)"]
        A[Login / Register] --> B[Protected Routes]
        B --> C[Admin Dashboard]
        B --> D[Student Dashboard]
        B --> E[Faculty Dashboard]
    end

    subgraph API["Spring Boot Backend"]
        F[JWT Auth Filter] --> G[Controllers]
        G --> H[Services]
        H --> I[Repositories]
    end

    subgraph DB["MySQL 8"]
        J[(users)]
        K[(students)]
        L[(faculty)]
        M[(departments)]
    end

    Client -- REST + JWT --> API
    I --> DB
```

---

## 🧰 Tech Stack

| Layer | Technology |
|---|---|
| Frontend | React 18, Vite, Tailwind CSS, React Router, Axios, React Hook Form, React Toastify |
| Backend | Java 21, Spring Boot 3, Spring Security, Spring Data JPA (Hibernate) |
| Database | MySQL 8 |
| Auth | JWT (access + refresh tokens), BCrypt |
| Docs | Swagger / OpenAPI 3 |
| DevOps | Docker, Docker Compose |

---

## 📂 Project Structure

```
college-erp/
├── backend/                 # Spring Boot 3 REST API
│   └── src/main/java/com/erp/college/
│       ├── entity/           # JPA entities
│       ├── repository/       # Spring Data repositories
│       ├── dto/                # Request/response DTOs
│       ├── security/           # JWT filter, util, user details
│       ├── service/              # Business logic
│       ├── controller/            # REST controllers
│       ├── config/                 # Security, Swagger, data seeder
│       └── exception/               # Global exception handling
├── frontend/                # React + Vite + Tailwind
│   └── src/
│       ├── api/               # Axios instance + endpoint calls
│       ├── context/             # Auth context
│       ├── routes/                # Protected route wrapper
│       ├── components/              # Sidebar, Navbar, Table, Card
│       └── pages/                     # Login, Register, role dashboards
├── docs/screenshots/        # UI screenshots for this README
├── docker-compose.yml
└── README.md
```

---

## 🚀 Quick Start

### Option A — Docker (recommended)
```bash
git clone https://github.com/<your-username>/<your-repo>.git
cd college-erp
docker compose up --build
```
- Frontend → `http://localhost:3000`
- Backend → `http://localhost:8080`
- Swagger → `http://localhost:8080/swagger-ui.html`

### Option B — Run locally
See [full setup instructions](#-detailed-local-setup) below.

**Default login (auto-seeded on first run):**
```
Email:    admin@college-erp.com
Password: Admin@123
```

---

## 🧪 Detailed Local Setup

<details>
<summary>Click to expand — Backend</summary>

```bash
cd backend
export DB_USERNAME=root
export DB_PASSWORD=your_password
export JWT_SECRET=any-long-random-string-at-least-32-characters
mvn spring-boot:run
```
</details>

<details>
<summary>Click to expand — Frontend</summary>

```bash
cd frontend
npm install
cp .env.example .env
npm run dev
```
</details>

---

## 📡 API Overview

All responses follow this shape:
```json
{
  "success": true,
  "message": "...",
  "data": {},
  "timestamp": "..."
}
```

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/login` | Public |
| POST | `/api/auth/refresh` | Public |
| GET/POST/PUT/DELETE | `/api/admin/students` | ADMIN, SUPER_ADMIN |
| GET/POST/PUT/DELETE | `/api/admin/faculty` | ADMIN, SUPER_ADMIN |
| GET/POST | `/api/admin/departments` | ADMIN, SUPER_ADMIN |
| GET | `/api/students/me` | STUDENT |
| GET | `/api/faculty/me` | FACULTY |

Full interactive docs live at `/swagger-ui.html` once the backend is running.

---

## 🗺️ Roadmap

- [x] JWT Authentication + Role-based Authorization
- [x] Admin: Student & Faculty CRUD
- [x] Student & Faculty self-service dashboards
- [x] Docker deployment
- [ ] Attendance module (daily/monthly tracking, percentage reports)
- [ ] Exams & Results (marks entry, CGPA calculation)
- [ ] Fee Management (structure, payments, receipts)
- [ ] Library, Hostel, Transport, Placement modules
- [ ] Notice board & notifications
- [ ] PDF/Excel report exports

---

## 🔒 Security Notes

- Passwords hashed with BCrypt
- Access tokens expire in 15 minutes, refresh tokens in 7 days (configurable via env vars)
- Role-based authorization enforced via Spring Security (`hasAnyRole`)
- CORS restricted to `localhost:*` by default — update for your production domain in `SecurityConfig.java`
- Never commit real secrets — override `JWT_SECRET` and DB credentials via environment variables in production

---

## 🤝 Contributing

Contributions are welcome. Please open an issue first to discuss what you'd like to change.

```bash
git checkout -b feature/your-feature
git commit -m "Add: your feature"
git push origin feature/your-feature
```

---

## 📄 License

This project is licensed under the MIT License — see [LICENSE](LICENSE) for details.

---

<div align="center">

Built as a learning / portfolio project demonstrating full-stack architecture with Java, Spring Boot, React, and MySQL.

</div>
