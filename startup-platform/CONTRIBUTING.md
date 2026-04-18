# Loyihaga hissa qo'shish

## Branch strategiyasi

Bu loyihada **GitFlow** soddalashtirilgan versiyasi ishlatiladi:

- `main` — Production-ready kod. Faqat reliz uchun.
- `develop` — Asosiy ishlab chiqish branchi. Barcha feature'lar shu yerga merge bo'ladi.
- `feature/xxx` — Yangi funksiyalar uchun (masalan `feature/ai-matching`, `feature/file-upload`).
- `bugfix/xxx` — Bug fix'lar uchun.
- `hotfix/xxx` — Production'dagi urgent tuzatishlar.

## Yangi feature qo'shish

```bash
# 1. develop'dan yangi branch yaratish
git checkout develop
git pull
git checkout -b feature/my-new-feature

# 2. Kod yozish, commit qilish
git add .
git commit -m "feat: yangi feature qo'shildi"

# 3. Push qilish
git push origin feature/my-new-feature

# 4. GitHub'da Pull Request yaratish (develop'ga merge uchun)
```

## Commit xabarlari (Conventional Commits)

Format: `<type>: <qisqacha tavsif>`

Turlari:
- `feat:` — Yangi feature
- `fix:` — Bug tuzatildi
- `docs:` — Dokumentatsiya o'zgarishlari
- `style:` — Kod formatlash (logika o'zgarmagan)
- `refactor:` — Refactoring (yangi feature yo'q, bug fix ham yo'q)
- `test:` — Testlar qo'shildi yoki yangilandi
- `chore:` — Build, configuration, dependencies

Misollar:
```
feat: AI pitch deck analyzer moduli qo'shildi
fix: JWT token expiration muammosi tuzatildi
docs: API endpoint'lar README'ga qo'shildi
refactor: StartupService kichkina metodlarga bo'lindi
test: AuthService uchun unit testlar qo'shildi
```

## Sprint rejasi

Bu loyiha 10 sprintga bo'lingan:

- [x] Sprint 0 — Foundation (Auth, User, Startup, Task, Team, Idea, Investment, Canvas, Notification)
- [ ] Sprint 1 — Backend kengaytirish (File upload, Mentor, Search, Admin, Tests)
- [ ] Sprint 2 — Real-time (WebSocket chat, notifications)
- [ ] Sprint 3 — AI Matching (pgvector, embeddings)
- [ ] Sprint 4 — AI Pitch Analyzer
- [ ] Sprint 5 — AI Health Score + RAG Mentor Bot
- [ ] Sprint 6 — Frontend Public Zone
- [ ] Sprint 7 — Frontend Founder Workspace
- [ ] Sprint 8 — Frontend Investor/Mentor
- [ ] Sprint 9 — DevOps, Monitoring, Deploy
- [ ] Sprint 10 — Diplom ilmiy qism
