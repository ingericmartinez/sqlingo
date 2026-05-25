# SQLingo Mexico

Aplicacion Android para aprender SQL de forma practica, con datos del mundo real mexicano. Disenada para personas que necesitan SQL en su trabajo — analistas, contadores, emprendedores — sin experiencia previa en programacion.

---

## Que hace la aplicacion

- **Curriculum estructurado en 7 mundos** — desde cero hasta reportes avanzados (subconsultas, CTEs, CASE anidado)
- **Ejercicios de ensamblado de query** — selecciona fichas en orden para armar la consulta, estilo Duolingo
- **Ejercicios de escritura libre** — escribe el query desde cero con validacion inmediata
- **Playground SQL** — editor libre con 8 tablas reales (productos, clientes, ventas, empleados, departamentos, alumnos, materias, calificaciones)
- **Ejemplos reales** — 12 consultas practicas filtradas por categoria (JOIN, Subconsulta, Agregacion, etc.)
- **Reto diario** — pregunta de opcion multiple con recompensa en monedas
- **Gamificacion** — XP, nivel, racha de dias, corazones, trofeos por mundo completado
- **Modo noche / dia / sistema** — seleccionable desde el perfil
- **Onboarding** — el usuario elige su nombre al instalar por primera vez

---

## Tablas incluidas en el Playground

| Tabla | Descripcion |
|---|---|
| `productos` | Catalogo con nombre, categoria, precio, stock |
| `clientes` | Clientes con ciudad y email |
| `ventas` | Transacciones con fecha, cantidad y total |
| `empleados` | Plantilla con salario y departamento |
| `departamentos` | Areas con presupuesto |
| `alumnos` | Estudiantes con edad, grado y promedio |
| `materias` | Materias con profesor asignado |
| `calificaciones` | Calificaciones por alumno y materia |

---

## Arquitectura

```
app/
├── data/
│   ├── local/
│   │   ├── dao/          — Room DAOs
│   │   ├── database/     — SqlingoDatabase + DatabaseCallback (seed)
│   │   ├── entity/       — Entidades Room
│   │   ├── practice/     — PracticeDbHelper (SQLiteOpenHelper para el playground)
│   │   └── relation/     — WorldWithLessons (@Relation)
│   ├── repository/       — Implementaciones de repositorios
│   └── source/           — SqlExamplesDataSource (12 ejemplos estaticos)
├── di/                   — Modulos Hilt (AppModule, DatabaseModule, PreferencesModule)
├── domain/
│   ├── model/            — Modelos de dominio (World, Lesson, Exercise, UserProfile...)
│   ├── repository/       — Interfaces de repositorio
│   └── usecase/          — Casos de uso (GetWorlds, GetExercises, ValidateQuery)
└── presentation/
    ├── navigation/        — NavGraph + Screen sealed class
    └── ui/
        ├── home/          — Pantalla de inicio (racha, reto diario, accesos rapidos)
        ├── lessons/       — Lista de mundos y lecciones
        ├── lesson/        — Detalle de una leccion
        ├── practice/      — Ejercicio activo (FILL_IN y BLOCK_ASSEMBLY)
        ├── playground/    — Editor SQL libre con resultados tabulares
        ├── examples/      — Galeria de 12 consultas reales filtradas por categoria
        ├── engines/       — Comparativa de motores SQL
        ├── profile/       — Perfil, trofeos, selector de tema, premium
        ├── onboarding/    — Pantalla de primer uso
        ├── common/        — ContactSheet (feedback por email)
        └── theme/         — Color, Type, Theme, ThemePreference
```

**Patron:** Clean Architecture + MVVM  
**UI:** Jetpack Compose + Material3  
**DI:** Hilt  
**Base de datos del curso:** Room v2 (`sqlingo.db`)  
**Base de datos del playground:** SQLiteOpenHelper (`sqlingo_practice.db`)  
**Navegacion:** Navigation Compose con bottom bar de 4 tabs  
**Estado:** StateFlow + `collectAsStateWithLifecycle()`

---

## Stack tecnico

| Herramienta | Version |
|---|---|
| Kotlin | 2.0.21 |
| AGP | 8.7.0 |
| Compose BOM | 2024.12.01 |
| Hilt | 2.52 |
| Room | 2.6.1 |
| Navigation Compose | 2.8.4 |
| KSP | 2.0.21-1.0.28 |
| minSdk | 26 (Android 8.0) |
| targetSdk / compileSdk | 35 |

---

## Como correr el proyecto

1. Clona el repositorio:
   ```bash
   git clone https://github.com/tu-usuario/sqlingo.git
   ```
2. Abre en Android Studio Ladybug (2024.2) o superior
3. Deja que Gradle sincronice las dependencias
4. Ejecuta en emulador o dispositivo fisico con Android 8.0+

No se requiere configuracion adicional — la base de datos se crea y se puebla automaticamente al primer arranque.

---

## Flujo de primer uso

```
Instalacion
    └── OnboardingScreen  →  usuario escribe su nombre
            └── NavGraph (Home)
                    ├── Inicio       — racha, reto del dia, accesos rapidos
                    ├── Aprender     — 7 mundos con 38 lecciones
                    ├── Motores      — MySQL / PostgreSQL / SQLite
                    └── Yo           — perfil, trofeos, tema, premium ($130 MXN)
```

---

## Precio y modelo de negocio

La aplicacion se vende a **$130 MXN** (pago unico) en Google Play. No hay suscripcion, no hay compras dentro de la app, no hay anuncios.

---

## Contacto

Feedback y soporte: **eericmartinez@gmail.com**
