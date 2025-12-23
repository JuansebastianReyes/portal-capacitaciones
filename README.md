# Portal de Capacitaciones

Aplicación fullstack para gestionar cursos, progreso de usuarios y autenticación simple con token en memoria.

## Tabla de Contenidos
- [Inicio Rápido](#inicio-rápido)
- [Variables de Entorno (Compose)](#variables-de-entorno-compose)
- [Estructura](#estructura)
- [Arquitectura Frontend (Mermaid)](#arquitectura-frontend-mermaid)
- [Arquitectura Backend (Mermaid)](#arquitectura-backend-mermaid)
- [Flujo de Autenticación (Mermaid)](#flujo-de-autenticación-mermaid)
- [Ejemplos de Uso (curl)](#ejemplos-de-uso-curl)
- [Pages y Rutas (Frontend)](#pages-y-rutas-frontend)
- [Interceptor y Manejo de Errores](#interceptor-y-manejo-de-errores)
- [Edge Cases Cubiertos](#edge-cases-cubiertos)
- [Desarrollo Local](#desarrollo-local)
- [Referencias de Código](#referencias-de-código)

## Inicio Rápido
- Requisitos:
  - `Docker` y `Docker Compose`
  - Puertos libres: `5432`, `8080`, `4300`
- Levantar todo:
  - `docker compose up -d --build`
- Acceso:
  - Frontend: `http://localhost:4300/`
  - Backend: `http://localhost:8080/`
  - DB (Postgres): `localhost:5432` (`portal_db`, `portal_user`, `portal_pass`)
- Usuarios demo:
  - `admin / admin123` (ADMIN)
  - `user / user123` (USER)

## Variables de Entorno (Compose)
- `POSTGRES_DB`, `POSTGRES_USER`, `POSTGRES_PASSWORD`, `POSTGRES_PORT`
- `APP_CORS_ALLOWED_ORIGINS`: `http://localhost:4300`

## Estructura
- Frontend Angular (SPA) sirviéndose por Nginx (`portal-capacitaciones/Dockerfile`)
- Backend Spring Boot (`portalCapacitaciones/Dockerfile`) con JPA + Postgres
- Compose orquesta `postgres`, `app`, `frontend`

## Arquitectura Frontend (Mermaid)
```mermaid
graph TD
    U[Usuario] --> SPA[Angular SPA]
    subgraph Frontend
      SPA --> Router[Router y Rutas]
      Router --> Login[LoginPage Reactive Forms]
      Router --> Courses[CoursesPage]
      Router --> Admin[AdminPage Reactive Forms]
      SPA --> Api[ApiService]
      SPA --> Store[AuthStore]
      SPA --> Interceptor[AuthInterceptor]
      SPA --> UI[Componentes UI]
      UI --> Input[Input Text Select]
      UI --> Button[Botón]
    end
```

## Arquitectura Backend (Mermaid)
```mermaid
graph TD
    Client[Cliente] --> API[Spring Boot API]
    subgraph Backend
      API --> AuthCtrl[AuthController]
      API --> CourseCtrl[CourseController]
      API --> ProgressCtrl[ProgressController]
      API --> Exception[GlobalExceptionHandler]
      AuthCtrl --> AuthSvc[AuthService]
      CourseCtrl --> CourseSvc[CourseService]
      ProgressCtrl --> ProgressSvc[ProgressService]
      AuthSvc --> UserRepo[UserRepository]
      CourseSvc --> CourseRepo[CourseRepository]
      ProgressSvc --> ProgressRepo[UserProgressRepository]
    end
    API --> DB[(Postgres)]
```

## Flujo de Autenticación (Mermaid)
```mermaid
sequenceDiagram
  participant U as Usuario
  participant FE as Frontend (LoginPage)
  participant API as ApiService
  participant BE as Backend (/api/auth)

  U->>FE: Completa username/password
  FE->>API: login(username,password)
  API->>BE: POST /api/auth/login
  BE-->>API: AuthResponse { token, id, username, role }
  API-->>FE: AuthResponse
  FE->>FE: AuthStore.setAuth(resp)
  FE->>API: currentUser()
  API->>BE: GET /api/auth/current-user (Bearer token)
  BE-->>API: AuthResponse (user info)
  API-->>FE: AuthResponse
  FE->>FE: navigate('/dashboard')
  Note over FE,BE: AuthInterceptor añade Authorization y redirige en 401
```

## Ejemplos de Uso
### Usando curl (Linux/Mac)
Login y obtención de token:
```bash
curl -s -X POST \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}' \
  http://localhost:8080/api/auth/login
# Copia el valor de "token" de la respuesta y asigna:
TOKEN=<PEGAR_TOKEN_AQUI>
```

Listar cursos:
```bash
curl -s -H "Authorization: Bearer $TOKEN" \
  http://localhost:8080/api/courses
```

Crear curso (ADMIN):
```bash
curl -s -X POST \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Intro a APIs",
    "module": "APIs e Integraciones",
    "description": "REST",
    "badgeUrl": "https://example.com/badge.png"
  }' \
  http://localhost:8080/api/courses
```

Progreso de usuario:
```bash
# Listar progreso
curl -s -H "Authorization: Bearer $TOKEN" \
  http://localhost:8080/api/progress

# Marcar curso como STARTED
curl -s -X POST -H "Authorization: Bearer $TOKEN" \
  http://localhost:8080/api/progress/1/start

# Marcar curso como COMPLETED
curl -s -X POST -H "Authorization: Bearer $TOKEN" \
  http://localhost:8080/api/progress/1/complete
```

### Usando PowerShell (Windows)
Login y obtención de token:
```powershell
$body = @{ username = 'admin'; password = 'admin123' } | ConvertTo-Json
$resp = Invoke-RestMethod -Uri http://localhost:8080/api/auth/login -Method Post -ContentType 'application/json' -Body $body
$TOKEN = $resp.token
```

Listar cursos:
```powershell
Invoke-RestMethod -Uri http://localhost:8080/api/courses -Headers @{ Authorization = "Bearer $TOKEN" }
```

Crear curso (ADMIN):
```powershell
$payload = @{
  title = 'Intro a APIs'
  module = 'APIs e Integraciones'
  description = 'REST'
  badgeUrl = 'https://example.com/badge.png'
} | ConvertTo-Json
Invoke-RestMethod -Uri http://localhost:8080/api/courses -Method Post -ContentType 'application/json' -Body $payload -Headers @{ Authorization = "Bearer $TOKEN" }
```

Progreso de usuario:
```powershell
# Listar progreso
Invoke-RestMethod -Uri http://localhost:8080/api/progress -Headers @{ Authorization = "Bearer $TOKEN" }
# STARTED
Invoke-RestMethod -Uri http://localhost:8080/api/progress/1/start -Method Post -Headers @{ Authorization = "Bearer $TOKEN" }
# COMPLETED
Invoke-RestMethod -Uri http://localhost:8080/api/progress/1/complete -Method Post -Headers @{ Authorization = "Bearer $TOKEN" }
```

## Pages y Rutas (Frontend)
- `Login` (`src/app/pages/login.ts`) formulario reactivo con validaciones
- `Dashboard` (contenedor)
- `Courses` (`src/app/pages/courses/courses.ts`) lista y estado del curso
- `Admin` (`src/app/pages/admin/admin.ts`) creación/edición con React Forms
- Guards:
  - `authGuard` protege rutas autenticadas
  - `roleGuard` protege rutas por rol (`ADMIN`)

## Interceptor y Manejo de Errores
- Interceptor de Auth: añade `Authorization: Bearer <token>` y, ante `401`, limpia sesión y lleva a `/auth`
  - `portal-capacitaciones/src/app/core/interceptors/auth.interceptor.ts:1-16`
- Backend mapea errores:
  - `GlobalExceptionHandler` para `404`, `400`, `401`, `403`, `500`
  - `portalCapacitaciones/src/main/java/com/portalCapacitaciones/infrastructure/rest/GlobalExceptionHandler.java:20-49`

## Edge Cases Cubiertos
- Token ausente o inválido:
  - Front: redirección automática al login en `401`
  - Back: `UnauthorizedException` y parsing `Bearer` (`AuthController.parseToken`)
- Usuario sin permisos:
  - Back: `ForbiddenException` al requerir `ADMIN`
  - Front: `roleGuard` evita acceso a rutas administrativas
- Validación de formularios:
  - Login: `required`, `minlength`, `maxlength` con mensajes específicos
  - Admin: `title` requerido; `module` requerido; límites de longitud para `description` y `badgeUrl`
- Errores de API:
  - `400` por payload inválido (Jackson/Validation), mensaje amigable
  - `404` en recursos inexistentes
  - `500` genérico con log en servidor
- SPA routing:
  - Nginx `try_files` garantiza rutas del `Router` sin `404` directos

## Desarrollo Local
- Frontend:
  - `cd portal-capacitaciones`
  - `bun run start` o `npm start`
- Backend:
  - `cd portalCapacitaciones`
  - `mvn -q -DskipTests package` y ejecutar el JAR

## Referencias de Código
- Interceptor: `portal-capacitaciones/src/app/core/interceptors/auth.interceptor.ts:1-16`
- ApiService: `portal-capacitaciones/src/app/core/services/api.service.ts:21-61`
- AuthController: `portalCapacitaciones/src/main/java/com/portalCapacitaciones/infrastructure/rest/AuthController.java:25-37`
- GlobalExceptionHandler: `portalCapacitaciones/src/main/java/com/portalCapacitaciones/infrastructure/rest/GlobalExceptionHandler.java:20-49`
- Login (Reactive Forms): `portal-capacitaciones/src/app/pages/login.ts:15-38`, `portal-capacitaciones/src/app/pages/login.html:6-31`
- Admin (Reactive Forms): `portal-capacitaciones/src/app/pages/admin/admin.ts:12-22,23-31,35-44`, `portal-capacitaciones/src/app/pages/admin/admin.html:1-31`
