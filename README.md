# AppWebCV — Gestor de Currículum Vitae

Aplicación web monolítica desarrollada en **Spring Boot** bajo arquitectura **MVC con Thymeleaf** para la gestión, edición y exportación a PDF del currículum vitae de un alumno.

---

## Tecnologías utilizadas

- **Backend:** Java 25, Spring Boot 4.2.0, Spring Web MVC, Spring Data JPA (Hibernate)
- **Seguridad:** `spring-security-crypto` (`BCryptPasswordEncoder`) y gestión de sesión HTTP
- **Base de datos:** PostgreSQL (`altair_cv`)
- **Frontend:** Thymeleaf, HTML5 semántico y CSS3 (accesibilidad WCAG 2.1 AA y `@media print`)
- **Gestión de dependencias:** Maven

---

## Arquitectura del proyecto

El proyecto sigue una arquitectura **monolítica por capas** dentro del paquete base `edu.altair.AppWebCV`:

- **Entidades (`entities`):** modelo relacional JPA correspondiente a `Alumno`, `Experiencia`, `Formacion` y `Aptitud`.
- **Repositorios (`repositories`):** interfaces de Spring Data JPA (`AlumnoRepository`, `ExperienciaRepository`, `FormacionRepository`, `AptitudRepository`) para el acceso a PostgreSQL.
- **Servicios (`services`):** lógica de negocio agrupada por funcionalidad (`LoginService`, `PerfilService`, `ExperienciaService`, `FormacionService`, `AptitudService`) y `CurriculumService` como coordinador para componer la vista completa de revisión mediante DTOs.
- **Controladores (`controllers`):** gestión de rutas, peticiones HTTP y control de sesión por cada vista.
- **Vistas (`templates`) y estáticos (`static/css/styles.css`):** plantillas Thymeleaf con HTML5 semántico (`<header>`, `<nav>`, `<main>`, `<section>`, `<article>`, `<time>`), foco de teclado visible (`:focus-visible`) y contraste adaptado a WCAG 2.1 AA.

---

## Funcionalidades principales

- **Autenticación segura (`/login`):** inicio de sesión contra usuarios precargados en base de datos. Las contraseñas se almacenan cifradas mediante hash **BCrypt** y se verifican en `LoginService` con `BCryptPasswordEncoder.matches()`.
- **Gestión de Perfil (`/perfil`):** consulta y actualización de datos personales, descripción, contacto y enlace a portfolio.
- **Gestión de Experiencia (`/experiencia`):** alta y listado de experiencia laboral.
- **Gestión de Formación (`/formacion`):** alta y listado de formación académica.
- **Gestión de Aptitudes (`/aptitud`):** alta y listado de aptitudes y niveles.
- **Revisión y descarga en PDF (`/revision`):** vista consolidada del currículum completo con botón de impresión (`window.print()`) y hoja de estilos `@media print` que oculta la navegación y los controles, ajusta el formato a folio limpio y evita cortes de bloque (`break-inside: avoid`).

---

## Requisitos y puesta en marcha

### 1. Base de datos (PostgreSQL)
1. Crear la base de datos `altair_cv` en PostgreSQL.
2. Configurar las credenciales de conexión en `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/altair_cv
   spring.datasource.username=[TU_USUARIO_POSTGRES]
   spring.datasource.password=[TU_PASSWORD_POSTGRES]

### !!! Credenciales de Inicio de Sesión !!!
Las credenciales de inicio de sesión son :
Contraseña: tu_contraseña
Email: emailprueba@emailprueba.es