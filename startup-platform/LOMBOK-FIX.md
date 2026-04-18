# 🔬 Lombok `TypeTag :: UNKNOWN` xatosini to'liq hal qilish

## 🎯 Muammo haqida

`java: java.lang.ExceptionInInitializerError com.sun.tools.javac.code.TypeTag :: UNKNOWN`

Bu xato **IntelliJ IDEA'ning ichki compiler'ida** chiqadi va Lombok Java 21 bilan mos emasligidan darak beradi. **99% hollarda bu IntelliJ muammosi, kod muammosi emas.**

---

## 📋 DIAGNOSTIKA — Avval bilish kerak

### 1-qadam: Command line'da kompilyatsiya sinash

IntelliJ ning ichki compiler'idan chetlab o'tish uchun:

**Windows CMD ochirg va yozirg:**
```cmd
cd C:\Users\User\Desktop\startup-platform
mvnw.cmd clean compile
```

**Mumkin natijalar:**

✅ **BUILD SUCCESS** chiqsa — **Kod yaxshi! Muammo faqat IntelliJ'da.**
→ 2-BO'LIMGA o'ting (IntelliJ sozlash)

❌ **BUILD FAILURE** chiqsa — Kodda muammo bor.
→ **Xato matnini menga yuboring**, tuzataman.

### 2-qadam: Java versiyasini tekshirish

```cmd
java --version
```

Natija **21.x.x** bo'lishi kerak. Agar 17, 11, 8 bo'lsa — Java 21'ni o'rnating.

```cmd
mvnw.cmd --version
```

Bu yerda ham `Java version: 21.x.x` ko'rsatilishi kerak.

---

## 🔧 YECHIM — IntelliJ IDEA'ni to'g'ri sozlash

### A-BO'LIM: Project SDK ni to'g'rilash (eng muhim!)

1. IntelliJ'ni ochirg
2. **File** → **Project Structure** (yoki `Ctrl+Alt+Shift+S`)
3. Chap panelda **Project** ni tanlang
4. **SDK:** — bu yerda **"21"** tanlangan bo'lishi kerak
   - Agar yo'q bo'lsa: `Add SDK` → `Download JDK` → **Version: 21, Vendor: Temurin (Eclipse)** → Download
   - Yuklagandan keyin tanlang
5. **Language level:** — **"21 - Pattern matching for switch"**
6. **Apply** → **OK**

**Modules ni ham tekshiring:**
1. Chap panelda **Modules** ni tanlang
2. **Sources** tab'ida **Language level:** `21` bo'lishi kerak
3. **Apply** → **OK**

### B-BO'LIM: Lombok plugin yangilash

1. **File** → **Settings** (yoki `Ctrl+Alt+S`)
2. **Plugins** bo'limiga kiring
3. **Installed** tab'ida "Lombok" ni toping
4. **Disable** → IntelliJ'ni **restart** qiling
5. Qayta ochgandan so'ng yana kirib, **Enable** → **restart**

Agar plugin yo'q bo'lsa:
1. **Marketplace** tab'ida "Lombok" ni qidiring
2. **Install** → **Restart**

### C-BO'LIM: Annotation Processing YOQISH

Bu **eng muhim qadam** — ko'pincha shu sababli xato chiqadi.

1. **File** → **Settings** (yoki `Ctrl+Alt+S`)
2. **Build, Execution, Deployment** → **Compiler** → **Annotation Processors**
3. ✅ **"Enable annotation processing"** — belgilang
4. **"Obtain processors from project classpath"** — tanlang
5. **"Store generated sources relative to:"** — `Module content root`
6. **Apply** → **OK**

### D-BO'LIM: Build tool sifatida Maven ni ishlatish

IntelliJ'ning ichki compiler'i o'rniga Maven'ni ishlatamiz:

1. **File** → **Settings**
2. **Build, Execution, Deployment** → **Build Tools** → **Maven** → **Runner**
3. **Delegate IDE build/run actions to Maven** — ✅ belgilang
4. **Apply** → **OK**

Bu sozlama **eng ishonchli yechim** — IntelliJ ichki compiler o'rniga Maven ishlaydi va `TypeTag :: UNKNOWN` xatosi bo'lmaydi.

### E-BO'LIM: Cache tozalash va qayta ochish

1. **File** → **Invalidate Caches...**
2. Quyidagilarni belgilang:
   - ✅ Clear file system cache and Local History
   - ✅ Clear VCS Log caches and indexes
   - ✅ Clear downloaded shared indexes
3. **Invalidate and Restart** bosing

IntelliJ qayta ochiladi va 2-3 daqiqa loyihani indeksliyaydi. Sabr qilirg.

### F-BO'LIM: Maven reload

1. O'ng paneldagi **Maven** tool window ni oching (yoki `View` → `Tool Windows` → `Maven`)
2. Yuqoridagi **🔄 Reload All Maven Projects** tugmasini bosirg
3. Pastda progress ko'rinadi — tugashini kutirg

---

## ✅ TEKSHIRISH

Hammasi to'g'ri sozlangandan so'ng:

1. **Build** → **Rebuild Project** (`Ctrl+F9`)
2. Agar xato yo'q bo'lsa — **Muvaffaqiyat!**
3. `UpdateUserRequest.java` ni ochirg:
   - `request.` deb yozganda IntelliJ `getFirstName()`, `setFirstName()` va hokazolarni ko'rsatishi kerak

4. Loyihani ishga tushiring:
   ```cmd
   mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=dev
   ```

5. Brauzerda oching: http://localhost:8080/api/swagger-ui.html

---

## 🚨 Agar baribir ishlamasa

### Radikal variant 1: Yangi IntelliJ versiyasi

`Help` → `About` — versiyani tekshiring:
- **IntelliJ IDEA 2023.3+** kerak Java 21 uchun
- Agar eski versiya bo'lsa — yangilang

### Radikal variant 2: VS Code'ga o'tish

IntelliJ'da baribir ishlamasa, VS Code professional alternativa:

```cmd
cd C:\Users\User\Desktop\startup-platform
code .
```

Quyidagi extension'larni o'rnatirg:
1. **Extension Pack for Java** (Microsoft)
2. **Lombok Annotations Support** (Gabriel Basilio)
3. **Spring Boot Extension Pack** (VMware)

VS Code da Lombok **tashqi compiler** (javac) ishlatadi va `TypeTag` xatosi bo'lmaydi.

### Radikal variant 3: IntelliJ ni to'liq qayta o'rnatish

1. IntelliJ IDEA ni **to'liq olib tashlash** (uninstaller orqali)
2. Ushbu papkalarni ham **o'chirish**:
   - `C:\Users\User\AppData\Local\JetBrains`
   - `C:\Users\User\AppData\Roaming\JetBrains`
   - `C:\Users\User\.IntelliJIdea*` (bor bo'lsa)
3. **Yangi versiyasini yuklab olish**: https://www.jetbrains.com/idea/download/
4. **Community Edition** bepul va to'liq ishlaydi

---

## 📞 Muammo davom etsa

Menga yuborirg:

1. **`mvnw.cmd clean compile`** natijasi (oxirgi 30 qator)
2. **IntelliJ versiyasi** (Help → About)
3. **Java versiyasi** (`java --version`)
4. **Qaysi bo'lim'da to'xtadingiz?**

Men aniq muammoni topaman va yechamiz.
