# 🚀 Startup Management Platform

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2.5-brightgreen?logo=spring)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue?logo=postgresql)
![Liquibase](https://img.shields.io/badge/Liquibase-4.24-yellow)
![License](https://img.shields.io/badge/License-MIT-green)
![Status](https://img.shields.io/badge/Status-Active_Development-blue)

> **Diplom ishi** — Startup loyihalarni g'oyadan miqyoslashgacha bo'lgan butun hayot aylanishida boshqaradigan, ekosistemaning barcha ishtirokchilarini (ta'sischilar, investorlar, mentorlar) birlashtiradigan va sun'iy intellekt yordamida oqilona qarorlar qabul qilishga ko'maklashadigan yagona raqamli ekotizim.

---

## 📋 Mundarija

- [Loyiha haqida](#-loyiha-haqida)
- [Asosiy xususiyatlar](#-asosiy-xususiyatlar)
- [Texnologiyalar](#-texnologiyalar)
- [Arxitektura](#-arxitektura)
- [Ishga tushirish](#-ishga-tushirish)
- [API endpoints](#-api-endpoints)
- [Demo akkauntlar](#-demo-akkauntlar)
- [Loyiha strukturasi](#-loyiha-strukturasi)

---

## 🎯 Loyiha haqida

Bu platforma 3 ta asosiy muammoni hal qiladi:

1. **Fragmentatsiya muammosi** — Trello, Notion, AngelList, Telegram, Excel o'rniga **bitta platforma**
2. **Ma'lumot asimmetriyasi** — AI va analitika investor-founder aloqalarini aqlli qiladi
3. **Mahalliy kontekst yo'qligi** — O'zbekiston qonunchiligi, IT Park, akselerator dasturlari integratsiyasi

### Foydalanuvchi rollari

| Rol | Imkoniyatlar |
|---|---|
| **Founder** | Loyiha yaratadi, jamoa yig'adi, funding qidiradi, AI tools'dan foydalanadi |
| **Team Member** | Task bajaradi, kanban'da ishlaydi |
| **Investor** | Loyihalarni kuzatadi, investment taklif qiladi, portfelni boshqaradi |
| **Mentor** | Sessiya o'tkazadi, fikr beradi |
| **Admin** | Moderatsiya, statistika, verifikatsiya |
| **Guest** | Ro'yxatdan o'tmasdan loyihalarni ko'ra oladi |

---

## ⭐ Asosiy xususiyatlar

### Public zone (ro'yxatdan o'tmasdan)
- Landing page va startup katalog
- G'oyalar bozori (Ideas Marketplace)
- Qidiruv va filterlar (soha, bosqich, holat)
- Trending startups va featured loyihalar

### Founder Workspace
- **Startup boshqaruvi**: CRUD, bosqichlar (Idea → MVP → Growth → Scale), holat (In Progress / Ready / Launched / Sold)
- **Kanban Board**: To Do / In Progress / Review / Done / Blocked ustunlar
- **Tasks**: priority, deadline, assignee, tags, subtasks
- **Sprints va Milestones**
- **Team management**: a'zo qo'shish, email taklif, equity boshqaruv
- **Business Model Canvas**: 9 blokli interaktiv tool, versiyalash
- **Fundraising**: Funding rounds (Pre-seed/Seed/Series A), investor takliflarini qabul qilish

### Investor Features
- Loyihalarni filter bilan qidirish (soha, bosqich, lokatsiya)
- Funding round'larga qiziqish bildirish
- Investment offer yuborish (amount + equity + proposed valuation)
- Yuborilgan takliflar ro'yxati

### Umumiy
- **JWT** asosida autentifikatsiya + Refresh token
- **3 tilli interfeys**: O'zbek, Rus, Ingliz (i18n)
- **Uzbekistan context**: IT Park rezidentlik, INN tekshirish
- **Real-time ready**: WebSocket/STOMP konfiguratsiyasi
- **Swagger/OpenAPI 3** hujjatlash
- **Soft delete** va **audit** (created_at, updated_at, created_by)
- **Optimistic locking** (@Version)
- **Role-based access** (hasRole, hasAuthority)
- **Global exception handling** (ApiResponse wrapper)
- **Bildirishnomalar** tizimi

---

## 🛠 Texnologiyalar

### Backend
| Komponent | Texnologiya |
|---|---|
| Framework | Spring Boot 3.2.5 (Java 21) |
| Security | Spring Security + JWT (jjwt 0.12.5) |
| ORM | Spring Data JPA + Hibernate |
| Database | **PostgreSQL 16** (yoki H2 dev uchun) |
| Migration | Liquibase |
| WebSocket | Spring WebSocket + STOMP |
| Mail | Spring Mail + Thymeleaf |
| API Docs | SpringDoc OpenAPI 3 (Swagger UI) |
| Utilities | Lombok, MapStruct |
| Validation | Jakarta Validation |
| Monitoring | Spring Actuator |

### DevOps
- Docker + Docker Compose (PostgreSQL + pgAdmin)
- Maven

---

## 🏗 Arxitektura

### Modular monolith yondashuvi

Har bir biznes domen o'z moduli ichida:

```
src/main/java/com/diploma/startupplatform/
├── config/              # Security, WebSocket, OpenAPI konfiguratsiyalari
├── common/              # BaseEntity, ApiResponse, Exceptions
├── security/            # JWT service, filter
└── modules/
    ├── auth/            # Register, login, refresh token
    ├── user/            # Profil boshqaruvi
    ├── startup/         # Startup CRUD, qidiruv
    ├── task/            # Kanban, sprints, milestones
    ├── team/            # Jamoa a'zolari, takliflar
    ├── idea/            # G'oyalar bozori
    ├── investment/      # Funding rounds, investor takliflari
    ├── notification/    # Bildirishnomalar
    └── canvas/          # Business Model Canvas
```

Har bir module ichida **standart layered arxitektura**:
```
controller/  →  service/  →  repository/  →  entity/
      ↕          ↕
    dto/        enums/
```

### Database (jadvallar)

9 Liquibase migratsiya orqali 14+ jadval yaratiladi:

- `users`, `user_roles`
- `startups`, `startup_tags`
- `tasks`, `task_tags`, `sprints`, `milestones`
- `team_members`, `team_invitations`
- `ideas`, `idea_tags`
- `funding_rounds`, `investment_offers`
- `notifications`
- `business_canvases`

---

## 🚀 Ishga tushirish

### Talablar
- **Java 21+**
- **Maven 3.8+**
- **Docker + Docker Compose** (PostgreSQL uchun)

### 1-usul: Docker + PostgreSQL (tavsiya etiladi)

```bash
# Loyiha papkasiga kirish
cd startup-platform

# PostgreSQL + pgAdmin'ni ishga tushirish
docker-compose up -d

# Ilovani ishga tushirish
mvn spring-boot:run

# Yoki JAR qilib
mvn clean package -DskipTests
java -jar target/startup-platform-1.0.0.jar
```

**Kirish nuqtalari:**
- API: http://localhost:8080/api
- Swagger UI: http://localhost:8080/api/swagger-ui.html
- pgAdmin: http://localhost:5050 (admin@diploma.uz / admin)
- Actuator: http://localhost:8080/api/actuator/health

### 2-usul: H2 (tez test qilish uchun, Docker'siz)

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

H2 console: http://localhost:8080/api/h2-console
- JDBC URL: `jdbc:h2:mem:startup_platform`
- Username: `sa`, Password: (bo'sh)

### 3-usul: IDE'dan (IntelliJ IDEA)

1. Loyihani Maven project sifatida ochish
2. `StartupPlatformApplication.java`'ni Run qilish
3. `application.yml`'dagi profilni tanlash (prod = PostgreSQL, dev = H2)

---

## 📡 API Endpoints

**Base URL**: `http://localhost:8080/api`

### Authentication
```
POST   /auth/register       # Ro'yxatdan o'tish
POST   /auth/login          # Kirish
POST   /auth/refresh        # Token yangilash
```

### Users
```
GET    /users/me            # Joriy foydalanuvchi profili
GET    /users/{id}          # Boshqa foydalanuvchi ma'lumoti
PUT    /users/me            # Profil yangilash
```

### Startups
```
GET    /startups                     # Public katalog (filter: industry, stage, status)
GET    /startups/trending            # Trending startuplar
GET    /startups/search?q=...        # Qidiruv
GET    /startups/{id}                # Tafsilot
GET    /startups/slug/{slug}         # Slug bo'yicha
GET    /startups/my                  # Mening startuplarim (auth)
POST   /startups                     # Yangi yaratish (FOUNDER)
PUT    /startups/{id}                # Yangilash
DELETE /startups/{id}                # O'chirish (soft)
```

### Tasks (Kanban)
```
POST   /tasks                        # Task yaratish
GET    /tasks/{id}                   # Task ma'lumoti
GET    /tasks/board/{startupId}      # KANBAN BOARD (barcha ustunlar bilan)
PUT    /tasks/{id}                   # Yangilash
PATCH  /tasks/{id}/move              # Drag-and-drop (status + position)
DELETE /tasks/{id}                   # O'chirish
```

### Team
```
GET    /team/startup/{startupId}     # Jamoa a'zolari
POST   /team/members                 # A'zo qo'shish
POST   /team/invitations             # Email taklif yuborish
DELETE /team/members/{memberId}      # A'zoni chiqarish
```

### Ideas Marketplace
```
GET    /ideas                        # Public g'oyalar
GET    /ideas/trending               # Trending
GET    /ideas/search?q=...           # Qidiruv
GET    /ideas/{id}                   # Tafsilot
POST   /ideas                        # Yaratish
POST   /ideas/{id}/like              # Layk
POST   /ideas/{id}/claim             # "Olib ishlashni boshlayman"
DELETE /ideas/{id}                   # O'chirish
```

### Investments
```
POST   /investments/rounds                          # Funding round yaratish
GET    /investments/rounds/startup/{startupId}      # Startup raundlari
POST   /investments/offers                          # Investor taklifi (INVESTOR)
GET    /investments/rounds/{roundId}/offers         # Raundga kelgan takliflar
GET    /investments/offers/my                       # Mening takliflarim
PATCH  /investments/offers/{offerId}/respond        # Accept/Reject
```

### Notifications
```
GET    /notifications                # Ro'yxat
GET    /notifications/unread-count   # O'qilmaganlar soni
PATCH  /notifications/{id}/read      # O'qildi
PATCH  /notifications/read-all       # Hammasini o'qildi
```

### Business Canvas
```
GET    /canvases/startup/{startupId}     # Canvas olish
PUT    /canvases/startup/{startupId}     # Yangilash (9 blok)
```

---

## 🔑 Demo akkauntlar

Loyiha ishga tushganda quyidagi test akkauntlar avtomatik yaratiladi:

| Email | Username | Parol | Rol |
|---|---|---|---|
| admin@diploma.uz | admin | `admin123` | ADMIN |
| founder@demo.uz | demo_founder | `admin123` | FOUNDER |
| investor@demo.uz | demo_investor | `admin123` | INVESTOR |

**Demo startuplar:**
- **EduBot AI** (EDTECH, MVP) - O'zbek tilidagi AI-yordamchi o'qituvchi
- **AgroSmart** (AGRITECH, Early Traction) - Aqlli qishloq xo'jaligi

**Demo g'oyalar:**
- Restoranlar uchun zaxira-boshqaruv SaaS (FoodTech)
- Shifokorlar uchun telemeditsina platformasi (HealthTech)

---

## 🧪 Test qilish (cURL misollar)

```bash
# 1. Kirish
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"identifier": "demo_founder", "password": "admin123"}'

# Javobdan accessToken'ni ol, keyingi so'rovlarda ishlat:
TOKEN="<access_token_bu_yerga>"

# 2. O'zim haqimdagi ma'lumot
curl -X GET http://localhost:8080/api/users/me \
  -H "Authorization: Bearer $TOKEN"

# 3. Startup yaratish
curl -X POST http://localhost:8080/api/startups \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test Startup",
    "tagline": "Ajoyib shiori bor",
    "description": "Batafsil tavsif",
    "industry": "FINTECH",
    "stage": "IDEA",
    "location": "Toshkent"
  }'

# 4. Kanban board olish
curl -X GET "http://localhost:8080/api/tasks/board/<startup-id>" \
  -H "Authorization: Bearer $TOKEN"

# 5. Ommaviy katalog (auth kerak emas)
curl -X GET "http://localhost:8080/api/startups?industry=EDTECH&page=0&size=10"
```

---

## 📁 Loyiha strukturasi

```
startup-platform/
├── pom.xml                          # Maven konfiguratsiyasi
├── docker-compose.yml               # PostgreSQL + pgAdmin
├── .gitignore
├── README.md                        # (bu fayl)
│
├── src/main/java/com/diploma/startupplatform/
│   ├── StartupPlatformApplication.java
│   │
│   ├── config/                      # Global konfiguratsiya
│   │   ├── SecurityConfig.java      # Spring Security + CORS + JWT
│   │   ├── WebSocketConfig.java     # STOMP real-time
│   │   └── OpenApiConfig.java       # Swagger
│   │
│   ├── common/                      # Umumiy komponentlar
│   │   ├── entity/BaseEntity.java
│   │   ├── dto/ApiResponse.java
│   │   └── exception/
│   │       ├── BusinessException.java
│   │       └── GlobalExceptionHandler.java
│   │
│   ├── security/                    # JWT autentifikatsiya
│   │   ├── JwtService.java
│   │   └── JwtAuthenticationFilter.java
│   │
│   └── modules/                     # Biznes modullar
│       ├── auth/                    # Register/Login/Refresh
│       ├── user/                    # Profil
│       ├── startup/                 # Loyihalar (5 enum + CRUD + qidiruv)
│       ├── task/                    # Kanban + sprintlar
│       ├── team/                    # Jamoa + takliflar
│       ├── idea/                    # G'oyalar bozori
│       ├── investment/              # Funding + takliflar
│       ├── notification/            # Bildirishnomalar
│       └── canvas/                  # Business Model Canvas
│
├── src/main/resources/
│   ├── application.yml              # Prod profil (PostgreSQL)
│   ├── application-dev.yml          # Dev profil (H2)
│   ├── i18n/                        # Tarjimalar (uz, ru, en)
│   └── db/changelog/                # 9 Liquibase migratsiya
│       ├── db.changelog-master.xml
│       └── changes/
│           ├── 001-users-schema.xml
│           ├── 002-startups-schema.xml
│           ├── 003-tasks-schema.xml
│           ├── 004-teams-schema.xml
│           ├── 005-ideas-schema.xml
│           ├── 006-investments-schema.xml
│           ├── 007-notifications-schema.xml
│           ├── 008-canvas-schema.xml
│           └── 009-seed-data.xml    # Demo ma'lumotlar
│
└── src/test/java/
    └── com/diploma/startupplatform/
```

---

## 🔐 Xavfsizlik

- **Parollar**: BCrypt bilan hash qilinadi
- **JWT**: HS256 imzo, 1 soat access token, 7 kun refresh token
- **CORS**: Konfiguratsiya orqali ruxsat berilgan origin'lar
- **Role-based access**: `@PreAuthorize("hasRole('FOUNDER')")` kabi
- **Ownership checks**: Masalan, faqat founder o'z startupini o'zgartira oladi
- **Soft delete**: Hech qachon to'g'ridan-to'g'ri DELETE qilinmaydi
- **Optimistic locking**: `@Version` maydon orqali

---

## 📊 Diplom ishida ta'kidlash kerak bo'lgan innovatsiyalar

1. **End-to-end Startup Lifecycle** — Idea'dan Exit'gacha yagona platformada
2. **Ideas Marketplace** — Co-founder qidiruv + g'oyalar birjasi
3. **Integrated Cap Table** — Team member equity boshqaruv
4. **Uzbekistan Context** — IT Park rezidentlik, INN, 3 tillilik
5. **Modular Architecture** — Har bir domen alohida modul (microservice'ga oson bo'linadi)
6. **Clean Architecture** — Controller → Service → Repository qat'iy ajratilgan
7. **Production-ready features**: Audit trail, soft delete, optimistic locking, i18n, API versioning

## 🚧 Kelgusida qo'shilishi mumkin

- **AI Project Manager** — deadline predictor, risk alerts (Python FastAPI microservice)
- **AI Pitch Deck Analyzer** — LLM asosida pitch deck baholash
- **AI Matching** — Vector embeddings (pgvector) orqali founder↔investor matching
- **Startup Health Score** — ML model asosida
- **Real-time chat** — WebSocket (STOMP) allaqachon konfiguratsiyalangan
- **File upload** — MinIO/S3 integratsiyasi
- **Payment** — Click, Payme integratsiyasi
- **Frontend** — React + TypeScript + TailwindCSS + shadcn/ui

---

## 👨‍💻 Muallif

**Diplom ishi** — 2025/2026 o'quv yili

---

## 📜 Litsenziya

Apache License 2.0
