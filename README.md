# Auth API

Spring Security ve JWT kullanarak yazılmış, öğrenme amaçlı bir kimlik doğrulama REST API'si.

## Teknolojiler

- Java 17
- Spring Boot 3.5
- Spring Security 6
- JWT (jjwt 0.11.5)
- PostgreSQL
- Lombok
- Jakarta Validation

## Proje Yapısı

```
src/
└── main/java/com/furkangunes/authapi/
    ├── config/          → SecurityConfig (filtre zinciri, şifreleme)
    ├── controller/      → AuthController, AdminController, UserController
    ├── dto/             → RegisterRequest, LoginRequest, AuthResponse
    ├── entity/          → User, Role
    ├── exception/       → GlobalExceptionHandler
    ├── repository/      → UserRepository
    ├── security/        → JwtFilter, JwtService
    └── service/         → AuthService, CustomUserDetailsService
```

## Kurulum

### Gereksinimler

- Java 17+
- PostgreSQL

### 1. Veritabanını oluştur

```sql
CREATE DATABASE authdb;
```

### 2. `application.properties` dosyasını düzenle

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/authdb
spring.datasource.username=postgres
spring.datasource.password=your_password
```

### 3. `JWT_SECRET` ortam değişkenini set et

**Windows (PowerShell):**
```powershell
$env:JWT_SECRET="cok-guclu-ve-uzun-bir-secret-key-buraya"
```

**Linux / macOS:**
```bash
export JWT_SECRET="cok-guclu-ve-uzun-bir-secret-key-buraya"
```

> ⚠️ Secret key en az **32 karakter** olmalıdır.

### 4. Uygulamayı başlat

```bash
./mvnw spring-boot:run
```

## API Endpointleri

### Kimlik Doğrulama

| Method | URL | Açıklama | Auth |
|--------|-----|----------|------|
| POST | `/auth/register` | Yeni kullanıcı kaydı | Yok |
| POST | `/auth/login` | Giriş yap, JWT token al | Yok |

### Korumalı Endpointler

| Method | URL | Açıklama | Gerekli Rol |
|--------|-----|----------|-------------|
| GET | `/user/profile` | Kullanıcı profili | USER |
| GET | `/admin/dashboard` | Admin paneli | ADMIN |

## Kullanım (Postman)

**1. Kayıt:**
```json
POST /auth/register
{
    "username": "furkan",
    "email": "furkan@mail.com",
    "password": "123456"
}
```

**2. Giriş:**
```json
POST /auth/login
{
    "email": "furkan@mail.com",
    "password": "123456"
}
// Response: { "token": "eyJ..." }
```

**3. Korumalı endpoint:**
```
GET /user/profile
Authorization: Bearer eyJ...
```

## Güvenlik Akışı

```
İstek → JwtFilter → token doğrula → kullanıcı yükle → SecurityConfig kuralları → Controller
```

- Token yoksa veya geçersizse → `401 Unauthorized`
- Rol yetersizse → `403 Forbidden`
- Token süresi: **1 saat**
