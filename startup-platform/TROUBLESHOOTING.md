# 🚨 TUZATISH QOLLANMASI: Lombok `TypeTag :: UNKNOWN` xatosi

## Xato qanday ko'rinadi

```
java: java.lang.ExceptionInInitializerError
  com.sun.tools.javac.code.TypeTag :: UNKNOWN
```

Yoki:

```
java: cannot find symbol
  symbol:   method getXxx()
```

## ⚡ Sabab

Lombok'ning eski versiyasi Java 21 bilan mos kelmaydi. IDE cache buzilgan yoki annotation processing o'chirilgan.

---

## 🔧 QADAM 1: Maven dependency'larni yangilash (majburiy)

Terminal'da, loyiha papkasida:

### Windows:
```cmd
mvnw.cmd clean
mvnw.cmd dependency:purge-local-repository
mvnw.cmd clean install -DskipTests
```

### Linux/Mac:
```bash
./mvnw clean
./mvnw dependency:purge-local-repository
./mvnw clean install -DskipTests
```

Bu hamma eski kesh'larni tozalab, dependency'larni qayta yuklab oladi (10-15 daqiqa oladi, birinchi marta).

---

## 🔧 QADAM 2: IntelliJ IDEA'ni to'liq reset qilish

### A) IDE ichida:

1. `File` → `Close Project`
2. **Welcome screen**'da `.idea` papkasini o'chir:
   - Loyiha papkasiga kir (masalan `C:\Users\User\Desktop\startup-platform`)
   - `.idea` papkasini **o'chir** (Delete)
   - `*.iml` fayllarini ham **o'chir**
3. IntelliJ'ga qayta kir: `File` → `Open` → loyiha papkasini tanla
4. **Important:** "Open as Project" emas, balki **`pom.xml` ni tanlab** oching
5. `Open as Project` degan oyna chiqsa — `Trust Project` bos

### B) Annotation Processing yoqish:

1. `File` → `Settings` (Windows) yoki `IntelliJ IDEA` → `Preferences` (Mac)
2. `Build, Execution, Deployment` → `Compiler` → **`Annotation Processors`**
3. **"Enable annotation processing"** — belgila ✅
4. **"Obtain processors from project classpath"** — tanla
5. `Apply` → `OK`

### C) Lombok plugin tekshirish:

1. `File` → `Settings` → `Plugins`
2. **Installed** tab — "Lombok" bor bo'lsa, **versiyasini tekshir**
3. Agar versiya < 2023.3 — **Update** bos
4. IntelliJ'ni **restart** qil

### D) Project SDK:

1. `File` → `Project Structure` (Ctrl+Alt+Shift+S)
2. **Project** → `SDK` — **21** (Temurin yoki OpenJDK 21) tanlangan bo'lishi kerak
3. **Language level** — `21` bo'lishi kerak
4. `Apply` → `OK`

---

## 🔧 QADAM 3: Maven reload

1. Pastki-o'ng burchakda "Load Maven Changes" tugmasi chiqsa — bos
2. Yoki IntelliJ'ning **o'ng paneldagi Maven tool window'ga** kir
3. Yuqoridagi **🔄 Reload All Maven Projects** tugmasini bos
4. **Build loglarini** kutib tur — 1-2 daqiqa

---

## 🔧 QADAM 4: Invalidate Caches (eng muhim qadam)

1. `File` → **`Invalidate Caches...`**
2. Quyidagilarni belgila:
   - ✅ Clear file system cache and Local History
   - ✅ Clear VCS Log caches and indexes
   - ✅ Clear Shared Indexes
3. **`Invalidate and Restart`** bos
4. IntelliJ qayta ochiladi va loyihani **qayta indekslashtiradi** (2-3 daqiqa)

---

## ✅ TEKSHIRISH

IDE qayta ochilgach:

1. **Command line'da sinash:**
   ```bash
   ./mvnw clean compile
   ```
   Agar xato bermasa — hamma narsa yaxshi!

2. **IntelliJ'da sinash:**
   - `Build` → `Rebuild Project` (Ctrl+F9)
   - Agar xato bo'lmasa — **Muvaffaqiyat!**

3. **Ishga tushirish:**
   ```bash
   ./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
   ```

4. **Swagger ochish:**
   http://localhost:8080/api/swagger-ui.html — hamma controllerlarni ko'rasan

---

## 🆘 Hali ham ishlamayaptimi?

Agar yuqoridagi hamma qadamlar yordam bermasa:

1. **IntelliJ versiyangizni tekshiring:** 2023.3 yoki undan yangi bo'lishi kerak
   - `Help` → `About`
   - Agar eski bo'lsa — yangilash tavsiya etiladi

2. **VS Code'da sinab ko'ring** (IntelliJ bilan muammo bo'lsa):
   ```bash
   cd startup-platform
   code .
   ```
   Quyidagi extension'larni o'rnating:
   - Extension Pack for Java
   - Lombok Annotations Support
   - Spring Boot Extension Pack

3. **Command line'da faqat sinash:**
   ```bash
   ./mvnw clean spring-boot:run -Dspring-boot.run.profiles=dev
   ```
   Agar command line'da ishlasa, lekin IDE'da yo'q — bu aniq IDE muammosi.

4. **Claude'ga yuboring quyidagilarni:**
   - `./mvnw clean compile` chiqishining **so'nggi 30 qatori**
   - IntelliJ versiyasi
   - JDK versiyasi (`java --version`)

Men **hamma Lombok annotation'larini olib tashlagan versiyani** tayyorlayman — hech qanday IDE sozlash kerak bo'lmaydi.
