# 🛠 ISHGA TUSHIRISH QO'LLANMASI (Setup Guide)

Bu qo'llanma loyihani **noldan** ishga tushirish uchun. Hech narsa tushunmasangiz ham, qadamlarni bosib ketsangiz ishga tushadi.

---

## 📋 TALABLAR (Requirements)

### Majburiy
- **Java 21** yoki undan yuqori versiya
- **Maven 3.8+** (yoki `./mvnw` wrapper — keyin tushuntiraman)
- **Git** (loyihani klonlash uchun, agar ZIP ishlatmasangiz)

### Tavsiya etiladi
- **Docker Desktop** (PostgreSQL uchun — eng oson yo'l)
- **IntelliJ IDEA Community** (IDE sifatida, bepul)
- **Postman** yoki **Insomnia** (API test qilish uchun)

---

## 🔧 1-QADAM: Java 21 o'rnatish

### Windows'da
1. https://adoptium.net/ ga kir
2. **Temurin 21 LTS** ni tanla
3. `.msi` faylni yuklab ol va ishga tushir
4. Installation oxirida **"Set JAVA_HOME"** va **"Add to PATH"** checkboxlarini belgila
5. Tekshirish: Command Prompt oching va yozing:
   ```cmd
   java --version
   ```
   Agar `openjdk 21.x.x` chiqsa — zo'r!

### macOS'da
```bash
# Homebrew bilan
brew install openjdk@21

# Java HOME sozlash
echo 'export JAVA_HOME=$(/usr/libexec/java_home -v 21)' >> ~/.zshrc
source ~/.zshrc
java --version
```

### Linux (Ubuntu/Debian)
```bash
sudo apt update
sudo apt install openjdk-21-jdk
java --version
```

---

## 🔧 2-QADAM: Maven o'rnatish (ixtiyoriy)

Aslida Maven o'rnatish **shart emas** — loyihada `mvnw` wrapper bor.

Lekin agar o'rnatmoqchi bo'lsangiz:

### Windows
1. https://maven.apache.org/download.cgi dan `apache-maven-3.9.x-bin.zip` yuklab ol
2. `C:\Program Files\Maven` ga extract qil
3. Environment Variables ga `MAVEN_HOME=C:\Program Files\Maven` qo'sh
4. `PATH` ga `%MAVEN_HOME%\bin` qo'sh
5. Tekshirish: `mvn --version`

### macOS
```bash
brew install maven
mvn --version
```

### Linux
```bash
sudo apt install maven
mvn --version
```

---

## 🔧 3-QADAM: Docker o'rnatish

PostgreSQL'ni Docker bilan ishga tushirish eng oson yo'l.

### Windows / macOS
1. https://www.docker.com/products/docker-desktop/ ga kir
2. Docker Desktop'ni yuklab ol va o'rnat
3. Ishga tushir
4. Tekshirish: Terminal'da `docker --version`

### Linux
```bash
# Ubuntu
curl -fsSL https://get.docker.com | sh
sudo usermod -aG docker $USER
# Logout va login qil
docker --version
```

---

## 🚀 4-QADAM: Loyihani ishga tushirish

### A. ZIP'dan
```bash
# 1. ZIP'ni chiqarib ol
unzip startup-platform.zip
cd startup-platform

# 2. mvnw'ga execute ruxsat ber (Linux/Mac)
chmod +x mvnw
```

### B. PostgreSQL ni ishga tushir (Docker orqali)
```bash
# Loyiha papkasida bo'lgan holda
docker-compose up -d

# Tekshirish: container'lar ishlayaptimi?
docker ps
# 2 ta container ko'rinishi kerak: startup-platform-db, startup-platform-pgadmin
```

### C. Backend'ni ishga tushirish
**Variant 1 — Maven wrapper bilan (tavsiya):**
```bash
# Linux/Mac
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

**Variant 2 — O'rnatilgan Maven bilan:**
```bash
mvn spring-boot:run
```

**Variant 3 — H2 bilan (Docker'siz, tezkor test):**
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### D. Tekshirish
Brauzerda ochirg:
- **Swagger UI:** http://localhost:8080/api/swagger-ui.html
- **API Health:** http://localhost:8080/api/actuator/health
- **pgAdmin:** http://localhost:5050 (admin@diploma.uz / admin)

Agar hammasi ochilsa — **loyiha ishga tushdi!** 🎉

---

## 🧪 5-QADAM: Birinchi API chaqiruvi

### Swagger UI orqali (eng oson)
1. http://localhost:8080/api/swagger-ui.html ga kiring
2. **Autentifikatsiya** bo'limini toping
3. **POST /auth/login** ni oching
4. "Try it out" bosing
5. JSON kiriting:
   ```json
   {
     "identifier": "demo_founder",
     "password": "admin123"
   }
   ```
6. **Execute** bosing
7. Javobdan `accessToken` ni nusxalang
8. Sahifaning yuqorisidagi **🔒 Authorize** tugmasini bosing
9. `Bearer <nusxalangan_token>` kiriting (masalan: `Bearer eyJhbGc...`)
10. Endi boshqa endpointlarni sinashingiz mumkin!

### cURL orqali
```bash
# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"identifier": "demo_founder", "password": "admin123"}'

# Javobdan accessToken ni nusxalang, keyin:
TOKEN="<bu_yerga_paste_qil>"

# Profil ma'lumoti
curl http://localhost:8080/api/users/me \
  -H "Authorization: Bearer $TOKEN"

# Public katalog (auth kerak emas)
curl http://localhost:8080/api/startups
```

---

## ❌ MUMKIN BO'LGAN XATOLAR VA YECHIMLAR

### Xato 1: "Port 8080 already in use"
**Yechim:**
```bash
# Linux/Mac
lsof -ti:8080 | xargs kill -9

# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```
Yoki `application.yml` da `server.port` ni o'zgartiring.

### Xato 2: "Connection refused on port 5432"
**Sabab:** PostgreSQL ishga tushmagan.
**Yechim:**
```bash
docker-compose down
docker-compose up -d
# 10 soniya kuting
docker ps
```

### Xato 3: "Failed to configure a DataSource"
**Sabab:** DB'ga ulanib bo'lmayapti.
**Yechim:** `application.yml`dagi `datasource.url`, `username`, `password` to'g'riligini tekshiring.

Yoki `dev` profilda ishga tushiring (H2 bilan, DB kerak emas):
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### Xato 4: "Liquibase validation failed"
**Sabab:** DB'da eski migratsiyalar bor.
**Yechim:**
```bash
docker-compose down -v  # volume ham o'chiradi
docker-compose up -d
./mvnw spring-boot:run
```

### Xato 5: Maven yuklash uzoq davom etadi
**Sabab:** Birinchi marta dependency'larni internetdan yuklayapti (100-200MB).
**Yechim:** Sabr qiling, 5-10 daqiqa olishi mumkin. Keyingi safar tez bo'ladi.

### Xato 6: "JAVA_HOME not set"
**Windows yechim:**
```cmd
setx JAVA_HOME "C:\Program Files\Eclipse Adoptium\jdk-21"
# Terminalni qayta oching
```

**Linux/Mac yechim:**
```bash
echo 'export JAVA_HOME=$(java -XshowSettings:properties -version 2>&1 | grep "java.home" | awk -F "=" "{print \$2}" | tr -d " ")' >> ~/.bashrc
source ~/.bashrc
```

---

## 🐛 XATOLIKNI LOG QILISH

Agar ishga tushirolmasangiz, menga quyidagi ma'lumotni yuboring:

```bash
# 1. Tizim ma'lumoti
java --version
mvn --version
docker --version

# 2. Docker container holatlari
docker ps -a

# 3. Backend log (to'liq yoki oxirgi 50 qator)
./mvnw spring-boot:run 2>&1 | tail -50
```

Shu 3 narsani menga yuboring — birga tuzatamiz.

---

## ✅ MUVAFFAQIYAT MEZONLARI

Agar quyidagi hammasini qila olsangiz — Sprint 0 tugagan deb hisoblang:

- [ ] Swagger UI ochiladi (http://localhost:8080/api/swagger-ui.html)
- [ ] `POST /auth/login` ishlaydi (demo_founder / admin123)
- [ ] `GET /users/me` token bilan ishlaydi
- [ ] `GET /startups` demo startuplarni qaytaradi
- [ ] `GET /ideas` demo g'oyalarni qaytaradi
- [ ] Actuator `/health` — `UP` qaytaradi
- [ ] pgAdmin'ga kirib, `startup_platform` DB'sida jadvallarni ko'ra olasiz

Shu qadamlardan o'tdingizmi? Ajoyib, Sprint 1'ga tayyormiz!

---

## 📚 KEYINGI QADAMLAR

Sprint 0 yakunlangach, men Sprint 1'ni boshlayman:
- File upload moduli (logo, pitch deck, avatar)
- Mentor moduli (sessiyalar, kalendar)
- Search moduli (tezkor qidiruv)
- Admin panel (moderation)
- Activity Log
- Unit va Integration testlar

Keyin Sprint 2: Real-time chat (WebSocket)
Keyin Sprint 3: AI Matching (bu eng muhim innovatsion qism!)

Yaxshi yo'l!
