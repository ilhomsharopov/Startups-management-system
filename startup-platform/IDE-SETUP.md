# 🛠 IDE SOZLASH QO'LLANMASI

Bu qo'llanma **IntelliJ IDEA** va **VS Code**'da loyihani xatosiz ochish uchun.

---

## ⚠️ MUHIM: Lombok muammosi

Agar quyidagi xatolar chiqsa:
```
java: cannot find symbol
  symbol:   method getXxx()
  location: variable request of type XxxRequest
```

Bu **Lombok annotation processor IDE'da yoqilmaganligini** bildiradi. Lombok getter/setter'larni kompilyatsiya paytida avtomatik yaratadi, lekin IDE uni "ko'rmasa" — shu xato chiqadi.

**Yechim 3 qadamdan iborat** (pastda).

---

## 🧩 INTELLIJ IDEA uchun sozlash

### 1-qadam: Lombok plugin o'rnatish

1. `File` → `Settings` (Windows/Linux) yoki `IntelliJ IDEA` → `Preferences` (Mac)
2. `Plugins` bo'limiga kir
3. **Marketplace** tab'ida "Lombok" deb qidir
4. **Lombok** plugin'ini **Install** qil
5. IntelliJ'ni **qayta ishga tushir** (restart)

> ℹ️ IntelliJ 2020.3+ versiyalarida Lombok plugin **built-in** (o'rnatilgan) — lekin yoqilgan bo'lishi kerak.

### 2-qadam: Annotation Processing yoqish

1. `File` → `Settings` → `Build, Execution, Deployment` → `Compiler` → `Annotation Processors`
2. **Enable annotation processing** checkboxini belgila ✅
3. `Apply` → `OK`

### 3-qadam: Gradle/Maven ni reimport qil

1. Pastki o'ng burchakda "Load Maven Changes" tugmasi chiqsa — bos
2. Yoki `View` → `Tool Windows` → `Maven` → **Reload** tugmasini bos (🔄 ikonka)

### 4-qadam: Loyihani qayta ochish

1. `File` → `Invalidate Caches` → **Invalidate and Restart**
2. IntelliJ qayta ochiladi
3. `File` → `Build Project` (Ctrl+F9 / Cmd+F9)

✅ Endi Lombok ishlashi kerak!

---

## 💻 VS CODE uchun sozlash

### 1-qadam: Extensions o'rnatish

VS Code Extensions bo'limida quyidagilarni o'rnat:

1. **Extension Pack for Java** (Microsoft tomonidan) — kerakli hamma narsa
2. **Lombok Annotations Support for VS Code** (GabrielBB tomonidan)
3. **Spring Boot Extension Pack** (VMware tomonidan)

### 2-qadam: Java Runtime tekshirish

`Ctrl+Shift+P` → `Java: Configure Java Runtime` → **JDK 21** tanlanganini tekshir.

### 3-qadam: Loyihani qayta ochish

`Ctrl+Shift+P` → `Java: Clean Java Language Server Workspace` → `Restart and delete`

✅ Endi ishlashi kerak.

---

## 🔄 Agar baribir ishlamasa

### Chora 1: Maven'ni command line'dan ishga tushir

IDE'dan **mustaqil** test qilish uchun:

```bash
# Linux/Mac
./mvnw clean compile

# Windows
mvnw.cmd clean compile
```

Agar **command line'da ishlasa, lekin IDE'da yo'q** — muammo IDE'da. Yuqoridagi qadamlarni qaytadan qil.

Agar **command line'da ham xato bersa** — menga log'ni yubor, birga tuzatamiz.

### Chora 2: Lombok plugin versiyasini tekshir

IntelliJ `Help` → `About` — IntelliJ versiyasi 2023.2+ bo'lishi kerak.

Eski IntelliJ (2020 va undan pastroq) bilan muammo bo'lishi mumkin. Yangilashni tavsiya qilaman.

### Chora 3: `.idea` papkani o'chirish

```bash
# Loyiha papkasida
rm -rf .idea
```

Keyin IntelliJ'da loyihani **qayta oching** (File → Open).

### Chora 4: Target papkani tozalash

```bash
./mvnw clean
```

---

## ✅ Tekshirish

Quyidagi test kodni sinab ko'r — agar xato bermasa, Lombok ishlayapti:

1. `UpdateUserRequest.java` ochirg
2. `@Data` annotation'ini ko'r
3. `request.` deb yoz — IntelliJ autocomplete `getFirstName()`, `setFirstName()` va boshqalarni ko'rsatishi kerak

Agar ko'rsatsa — ✅ Muvaffaqiyat!

---

## 🤔 Nega Lombok kerak?

Lombok boilerplate kodni kamaytiradi. `@Data` annotation'i:
- `getFirstName()`, `setFirstName()` va boshqa barcha getter/setter'lar
- `equals()`, `hashCode()`
- `toString()`

avtomatik yaratadi. Bo'lmasa har bir field uchun 10-15 qator yozishga to'g'ri keladi.

Lekin agar Lombok bilan muammo davom etsa — uni **o'chirishga** ham tayyorman. Shu holda men sizga barcha DTO'larni qo'l bilan yozilgan versiyasini tayyorlab beraman (50+ fayl). Lekin avval yuqoridagi qadamlarni sinab ko'r!
