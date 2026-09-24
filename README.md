<div align="center">

  <img src="src/main/resources/static/images/x_fit-logo.png" alt="X-Fit Logo" width="220" />

  # X-Fit — E-commerce Deportivo

  **Plataforma integral de comercio electrónico para indumentaria y calzado deportivo, impulsada por una arquitectura empresarial robusta con Spring Boot 3, Spring Security 6, Thymeleaf y PostgreSQL.**

  <p align="center">
    Desarrollado como proyecto académico de alto rendimiento para la asignatura de <strong>Programación Web (IV Semestre)</strong> en la <strong>Universidad Surcolombiana</strong>, implementando patrones de diseño de software de nivel industrial, control de acceso basado en roles (RBAC) y APIs REST documentadas con OpenAPI 3.
  </p>

  ---

  <!-- Badges Tecnológicos y de Estado -->
  <p align="center">
    <a href="https://www.oracle.com/java/technologies/downloads/#java21"><img src="https://img.shields.io/badge/Java-21_LTS-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21" /></a>
    <a href="https://spring.io/projects/spring-boot"><img src="https://img.shields.io/badge/Spring_Boot-3.5.7-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white" alt="Spring Boot 3.5.7" /></a>
    <a href="https://spring.io/projects/spring-security"><img src="https://img.shields.io/badge/Spring_Security-6.x-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white" alt="Spring Security 6" /></a>
    <a href="https://www.postgresql.org/"><img src="https://img.shields.io/badge/PostgreSQL-14%2B-4169E1?style=for-the-badge&logo=postgresql&logoColor=white" alt="PostgreSQL" /></a>
    <a href="https://www.thymeleaf.org/"><img src="https://img.shields.io/badge/Thymeleaf-3.x-005F0F?style=for-the-badge&logo=thymeleaf&logoColor=white" alt="Thymeleaf" /></a>
    <a href="https://getbootstrap.com/"><img src="https://img.shields.io/badge/Bootstrap-5.3-7952B3?style=for-the-badge&logo=bootstrap&logoColor=white" alt="Bootstrap 5.3" /></a>
    <a href="https://swagger.io/specification/"><img src="https://img.shields.io/badge/OpenAPI_3-Swagger_UI-85EA2D?style=for-the-badge&logo=swagger&logoColor=black" alt="Swagger OpenAPI 3" /></a>
  </p>

  <p align="center">
    <img src="https://img.shields.io/badge/Version-1.0.0-blue?style=flat-square" alt="Version 1.0.0" />
    <img src="https://img.shields.io/badge/Project_Status-Production_Ready-success?style=flat-square" alt="Status" />
    <img src="https://img.shields.io/badge/Build-Maven-C71A36?style=flat-square&logo=apache-maven&logoColor=white" alt="Maven" />
    <a href="LICENSE"><img src="https://img.shields.io/badge/License-MIT-yellow?style=flat-square" alt="Licencia MIT" /></a>
    <img src="https://img.shields.io/badge/PRs-Welcome-brightgreen?style=flat-square" alt="PRs Welcome" />
  </p>

</div>

---

## 📑 Tabla de Contenidos

- [Descripción General](#-descripción-general)
- [Características Principales](#-características-principales)
- [Arquitectura del Sistema](#-arquitectura-del-sistema)
  - [Diagrama de Arquitectura de Capas](#diagrama-de-arquitectura-de-capas)
  - [Modelo de Dominio y Entidad-Relación](#modelo-de-dominio-y-entidad-relación)
- [Stack Tecnológico](#-stack-tecnológico)
- [Demostración Visual](#-demostración-visual)
- [Requisitos Previos](#-requisitos-previos)
- [Instalación y Puesta en Marcha](#-instalación-y-puesta-en-marcha)
  - [1. Clonar el Repositorio](#1-clonar-el-repositorio)
  - [2. Configurar la Base de Datos PostgreSQL](#2-configurar-la-base-de-datos-postgresql)
  - [3. Configurar Variables de Entorno](#3-configurar-variables-de-entorno)
  - [4. Ejecución en Modo Desarrollo](#4-ejecución-en-modo-desarrollo)
  - [5. Compilación para Producción](#5-compilación-para-producción)
- [Flujo de Autenticación y Primer Administrador](#-flujo-de-autenticación-y-primer-administrador)
- [Documentación de la API REST (Swagger / OpenAPI)](#-documentación-de-la-api-rest-swagger--openapi)
- [Variables de Entorno](#-variables-de-entorno)
- [Estructura del Proyecto](#-estructura-del-proyecto)
- [Contexto Académico](#-contexto-académico)
- [Licencia](#-licencia)
- [Autor y Contacto](#-autor-y-contacto)

---

## 📌 Descripción General

**X-Fit** es una solución e-commerce completa orientada a la comercialización de ropa deportiva, calzado y accesorios. La aplicación resuelve la complejidad de la gestión de productos multi-talla, control de stock dinámico en tiempo real, sesión de carrito de compras y persistencia transaccional de órdenes, todo respaldado por los principios de la arquitectura en capas empresarial de Spring Framework.

El proyecto demuestra la integración fluida entre:
1. **Frontend Server-Side Rendering (SSR)** mediante Thymeleaf optimizado con Bootstrap 5 y dialectos de Spring Security para renderizado condicional según privilegios de usuario.
2. **Backend MVC y RESTful API** desacoplado con servicios transaccionales, mapeo DTO-Entidad y validaciones de unicidad.
3. **Persistencia relacional escalable** gestionada mediante Spring Data JPA e Hibernate con PostgreSQL.

---

## ✨ Características Principales

### 🛍️ Experiencia del Cliente (Storefront)
- **Catálogo de Productos Segmentado:** Exploración intuitiva de prendas por categorías principales (`Hombre`, `Mujer`, `Accesorios`) y subcategorías estructuradas (`SUPERIOR`, `INFERIOR`, `CALZADO`).
- **Filtro de Disponibilidad en Tiempo Real:** La vitrina de productos solo expone aquellos artículos que poseen stock activo mayor a cero en al menos una talla (`listarVistaProductos()`).
- **Control Multi-Talla e Inventario Granular:** Manejo independiente de tallas (`S`, `M`, `L`, `XL`, calzado numérico) con seguimiento unitario de stock por variante.
- **Carrito de Compras en Sesión:**
  - Inserción y actualización sin colisiones (control para evitar duplicación del mismo producto y talla).
  - Cálculo de precisión monetaria utilizando `BigDecimal` para subtotales e importe general.
  - Eliminación granular de ítems y recalculación instantánea.
- **Checkout y Resumen de Orden:** Validación del pedido previo a la compra, captura de fecha/hora de auditoría (`@PrePersist`) y formalización transaccional en la base de datos.
- **Historial de Pedidos:** Módulo de compras previas (`/usuario/compras`) con consulta detallada de cada ítem, precio unitario histórico y talla adquirida.

### ⚙️ Panel de Control y Administración (Backoffice)
- **CRUD Completo de Inventario:** Creación, edición, consulta y eliminación de artículos comerciales de forma visual.
- **Gestión Multimedia de Imágenes:** Subida de imágenes locales mediante `MultipartFile` con generación de identificadores únicos no colisionables (`UUID`), almacenamiento desacoplado en el filesystem y mapeo a través de `ResourceHandlerRegistry`.
- **Auditoría Global de Compras:** Visualización centralizada de todos los pedidos cursados en el sistema por cualquier cliente (`/admin/pedidos`).

### 🔐 Seguridad y Resiliencia Empresarial
- **Control de Acceso Basado en Roles (RBAC):** Separación estricta entre visitantes anónimos, usuarios autenticados (`ROLE_USER`) y administradores (`ROLE_ADMIN`).
- **Bootstrap de Administrador Automático:** El primer usuario registrado en una base de datos limpia adquiere automáticamente privilegios de `ROLE_ADMIN`, mientras que los subsecuentes se registran con `ROLE_USER`.
- **Cifrado de Contraseñas:** Algoritmo seguro de hashing mediante `BCryptPasswordEncoder`.
- **Manejo Centralizado de Excepciones:** Intercepción global de errores con `@ControllerAdvice`, protección contra `NullPointerException` y vistas HTTP personalizadas para estados `403 Forbidden`, `404 Not Found` y `500 Internal Server Error`.

---

## 🏛 Arquitectura del Sistema

El proyecto sigue una arquitectura en capas **MVC (Model-View-Controller)** complementada con controladores RESTful, garantizando alta cohesión y bajo acoplamiento:

### Diagrama de Arquitectura de Capas

```mermaid
flowchart TD
    subgraph Cliente["Capa de Presentación / Cliente"]
        Browser["Navegador Web (Desktop / Mobile)"]
        UI["Thymeleaf Templates + Bootstrap 5 + JS"]
        Swagger["Swagger UI / OpenAPI 3.0 (/swagger-ui.html)"]
    end

    subgraph Seguridad["Capa Perimetral de Seguridad"]
        FilterChain["Spring Security 6 (SecurityFilterChain)"]
        AuthFilter["DaoAuthenticationProvider + BCrypt"]
    end

    subgraph Controladores["Capa de Controladores (Spring Web MVC)"]
        PubCtrl["PublicController\n(/, /public/**, /login, /registro)"]
        CartCtrl["CarritoController\n(/usuario/carrito, /usuario/pedido)"]
        AdminCtrl["AdminController\n(/admin/**)"]
        RestCtrl["ProductoRestController\n(/api/admin/productos)"]
        ErrCtrl["GlobalExceptionHandler & CustomErrorController"]
    end

    subgraph Negocio["Capa de Lógica de Negocio (Services)"]
        ProdServ["ProductoServicio / Impl\n(Validaciones, Stock, Filtros)"]
        UserServ["UsuarioServicio / Impl\n(UserDetailsService, RBAC)"]
        OrderServ["PedidoServicio / Impl\n(Transacciones de Compra)"]
        ImgServ["ImageService / LocalImageServices\n(Almacenamiento UUID en disco)"]
    end

    subgraph Persistencia["Capa de Persistencia y Datos"]
        Repos["Spring Data JPA Repositories\n(Hibernate ORM)"]
        Postgres[(Base de Datos PostgreSQL)]
        DiskStore[("Filesystem Local (/uploads/images/)")]
    end

    Browser --> FilterChain
    Swagger --> FilterChain
    FilterChain --> AuthFilter
    AuthFilter --> Controladores

    UI -.-> PubCtrl
    UI -.-> CartCtrl
    UI -.-> AdminCtrl
    Swagger -.-> RestCtrl

    PubCtrl --> ProdServ
    PubCtrl --> UserServ
    CartCtrl --> ProdServ
    CartCtrl --> OrderServ
    CartCtrl --> UserServ
    AdminCtrl --> ProdServ
    AdminCtrl --> OrderServ
    AdminCtrl --> ImgServ
    RestCtrl --> ProdServ

    ProdServ --> Repos
    UserServ --> Repos
    OrderServ --> Repos
    ImgServ --> DiskStore
    Repos --> Postgres
```

### Modelo de Dominio y Entidad-Relación

```mermaid
erDiagram
    USUARIOS ||--o{ USUARIOS_ROLES : "posee"
    ROLES ||--o{ USUARIOS_ROLES : "asignado a"
    USUARIOS ||--o{ PEDIDOS : "realiza"
    CATEGORIAS ||--o{ SUBCATEGORIAS : "contiene"
    SUBCATEGORIAS ||--o{ PRODUCTOS : "clasifica"
    PRODUCTOS ||--o{ TALLA_STOCK : "dispone en"
    PEDIDOS ||--o{ PEDIDO_DETALLES : "incluye"
    PRODUCTOS ||--o{ PEDIDO_DETALLES : "referencia"

    USUARIOS {
        bigint id PK
        varchar user_nombre
        varchar user_primer_apellido
        varchar user_segundo_apellido
        varchar user_email UK
        varchar user_telefono
        varchar user_contrasena
        varchar user_direccion
    }

    ROLES {
        bigint id PK
        varchar nombre UK
    }

    CATEGORIAS {
        bigint id PK
        varchar nombre
    }

    SUBCATEGORIAS {
        bigint id PK
        varchar nombre
        bigint categoria_id FK
    }

    PRODUCTOS {
        bigint id PK
        varchar nombre
        text descripcion
        numeric price
        varchar imageUrl
        boolean visible
        bigint subcategoria_id FK
    }

    TALLA_STOCK {
        bigint id PK
        varchar talla
        integer stock
        bigint producto_id FK
    }

    PEDIDOS {
        bigint id PK
        bigint usuario_id FK
        numeric total
        timestamp fechaCreacion
        timestamp fechaActualizacion
    }

    PEDIDO_DETALLES {
        bigint id PK
        bigint pedido_id FK
        bigint producto_id FK
        bigint talla
        numeric precioUnitario
        integer cantidad
        numeric subtotal
    }
```

---

## 🛠 Stack Tecnológico

| Capa / Módulo | Tecnología / Framework | Versión | Rol en el Proyecto |
| :--- | :--- | :--- | :--- |
| **Lenguaje de Programación** | Java | `21 (LTS)` | Lenguaje núcleo del backend compilado con sintaxis moderna y virtual threads. |
| **Framework Principal** | Spring Boot | `3.5.7` | Inversión de Control (IoC), Inyección de Dependencias, Autoconfiguración y Servidor Embebido Tomcat. |
| **Capa Web** | Spring Web MVC | `3.5.7` | Ruteo de peticiones HTTP, despacho de vistas y endpoints RESTful. |
| **Seguridad Perimetral** | Spring Security | `6.x` | Autenticación basada en DAO, control de sesiones, protección CSRF y autorización RBAC. |
| **Motor de Plantillas** | Thymeleaf | `3.x` | Renderizado dinámico del lado del servidor (SSR) con integración para Spring Security Dialect. |
| **Persistencia & ORM** | Spring Data JPA / Hibernate | `3.5.7` | Mapeo objeto-relacional (ORM), repositorios declarativos y transacciones atómicas. |
| **Motor de Base de Datos** | PostgreSQL | `14+` | Sistema de gestión de bases de datos relacional transaccional y robusto. |
| **Documentación de API** | Springdoc OpenAPI / Swagger UI | `2.8.13` | Especificación interactiva OpenAPI 3 para testing directo de endpoints REST. |
| **Framework Frontend** | Bootstrap | `5.3.8` | Componentes visuales responsivos, sistema de rejilla (Grid) y Bootstrap Icons 1.13.1. |
| **Estilos & Tipografía** | CSS3 + Google Fonts | — | Estilos personalizados (`index.css`, `hombres.css`, `admin.css`) con fuentes *Bebas Neue* y *Montserrat*. |
| **Interactividad Frontend** | Vanilla JavaScript | ES6+ | Manejo asíncrono de alertas, confirmaciones de eliminación y manipulación del DOM. |
| **Utilidades de Código** | Project Lombok | `1.18.x` | Reducción de código boilerplate (`@Data`, `@NoArgsConstructor`, `@AllArgsConstructor`). |
| **Gestor de Construcción** | Apache Maven | `3.9+` | Gestión de dependencias del ciclo de vida de compilación, test y packaging. |

---

## 📸 Demostración Visual

### Vitrina de Catálogo y Experiencia de Usuario
La interfaz principal permite visualizar las prendas destacadas con stock garantizado, filtrar por categorías y agregar productos al carrito con selección dinámica de talla.

```
+-----------------------------------------------------------------------------------+
|  [Logo X-Fit]     Inicio   Hombre   Mujer   Accesorios   Admin   [Carrito] [Perfil] |
+-----------------------------------------------------------------------------------+
|                                                                                   |
|    ¡EQUÍPATE CON LO MEJOR! - COLECCIÓN DEPORTIVA 2026                             |
|                                                                                   |
|    [ Tarjeta Producto ]        [ Tarjeta Producto ]        [ Tarjeta Producto ]   |
|    - Camiseta Compresión       - Jogger Entrenamiento      - Zapatillas Running   |
|    - Precio: $85,000 COP       - Precio: $120,000 COP      - Precio: $240,000 COP |
|    - Tallas: [ S ][ M ][ L ]   - Tallas: [ M ][ L ][ XL ]  - Tallas: [ 40 ][ 42 ] |
|    - [ Añadir al Carrito ]     - [ Añadir al Carrito ]     - [ Añadir al Carrito ]|
|                                                                                   |
+-----------------------------------------------------------------------------------+
```

### Panel de Administración y Backoffice
El usuario con rol `ROLE_ADMIN` accede a un panel exclusivo para gestionar el inventario, asociar tallas con cantidades específicas y cargar imágenes al servidor:

```
+-----------------------------------------------------------------------------------+
|  PANEL DE ADMINISTRACIÓN - GESTIÓN DE PRODUCTOS Y PEDIDOS                         |
+-----------------------------------------------------------------------------------+
|  [+ Crear Nuevo Producto]                                                         |
|  - Nombre: Short Deportivo Pro                                                    |
|  - Subcategoría: [ Hombre > INFERIOR  v ]                                         |
|  - Precio: 65000.00                                                               |
|  - Imagen: [ Seleccionar archivo... ] (Guarda como UUID.jpg)                      |
|  - Tallas y Stock:                                                                |
|      * Talla S: [ 10 ] unidades                                                   |
|      * Talla M: [ 25 ] unidades                                                   |
|  [ Guardar Producto ]                                                             |
+-----------------------------------------------------------------------------------+
```

---

## 📋 Requisitos Previos

Asegúrate de contar con los siguientes componentes instalados en tu sistema local:

- **Java Development Kit (JDK):** Versión `21` o superior ([OpenJDK](https://adoptium.net/) o [Oracle JDK](https://www.oracle.com/java/technologies/downloads/#java21)).
  ```bash
  java -version
  ```
- **PostgreSQL Database Server:** Versión `14.x`, `15.x` o `16.x` en ejecución activa.
  ```bash
  psql --version
  ```
- **Apache Maven:** Versión `3.9+` (Opcional, el repositorio incluye el wrapper ejecutable `./mvnw` y `mvnw.cmd`).
- **Git:** Versión `2.x+`.

---

## 🚀 Instalación y Puesta en Marcha

### 1. Clonar el Repositorio

Abre una terminal y clona el código fuente en tu máquina local:

```bash
git clone https://github.com/MiguelMD06/Proyecto-Final---PW-Miguel-Medina-Diaz.git
cd Proyecto-Final---PW-Miguel-Medina-Diaz
```

### 2. Configurar la Base de Datos PostgreSQL

Inicia sesión en tu servidor PostgreSQL y crea una base de datos denominada `xfit`:

```sql
-- Desde psql o pgAdmin:
CREATE DATABASE xfit WITH OWNER = postgres ENCODING = 'UTF8';
```

> **Nota:** Hibernate (`ddl-auto=update`) creará automáticamente todas las tablas relacionales (`usuarios`, `roles`, `categorias`, `subcategorias`, `productos`, `tallaStock`, `pedidos`, `pedido_detalles`) en el primer arranque de la aplicación.

### 3. Configurar Variables de Entorno

El proyecto incluye un archivo de referencia `.env.example`. Puedes definir las variables de entorno en tu sistema operativo, en tu IDE favorito (IntelliJ IDEA, Eclipse, VS Code) o exportarlas directamente en tu terminal:

```bash
# En sistemas Unix / macOS:
export SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/xfit?useSSL=false&serverTimezone=UTC"
export SPRING_DATASOURCE_USERNAME="postgres"
export SPRING_DATASOURCE_PASSWORD="tu_password_de_postgres"
export APP_UPLOAD_DIR="uploads/images"

# En Windows (PowerShell):
$env:SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/xfit?useSSL=false&serverTimezone=UTC"
$env:SPRING_DATASOURCE_USERNAME="postgres"
$env:SPRING_DATASOURCE_PASSWORD="tu_password_de_postgres"
$env:APP_UPLOAD_DIR="uploads/images"
```

Alternativamente, puedes ajustar directamente las propiedades en [src/main/resources/application.properties](src/main/resources/application.properties) si prefieres un entorno local cerrado.

### 4. Ejecución en Modo Desarrollo

Ejecuta el proyecto utilizando el Maven Wrapper incluido:

**En Linux / macOS:**
```bash
./mvnw clean spring-boot:run
```

**En Windows:**
```powershell
.\mvnw.cmd clean spring-boot:run
```

Una vez desplegado el servidor Tomcat, la aplicación estará disponible en:
👉 **`http://localhost:8080`**

### 5. Compilación para Producción

Para generar el archivo ejecutable (`.jar`) empaquetado para despliegue:

```bash
./mvnw clean package -DskipTests
```

El artefacto resultante se ubicará en la carpeta `target/`:
```bash
java -jar target/XFitTiendaDeportiva-1.0.jar
```

---

## 🔑 Flujo de Autenticación y Primer Administrador

El sistema implementa una lógica inteligente de auto-aprovisionamiento para simplificar la inicialización del proyecto:

1. **Aprovisionamiento Inicial:** Cuando la base de datos se encuentra vacía, **el primer usuario que complete el formulario de registro (`/registro`) obtendrá automáticamente el rol `ROLE_ADMIN`**.
2. **Usuarios Estándar:** Todos los usuarios registrados posteriormente recibirán el rol `ROLE_USER`.
3. **Acceso al Panel de Control:** 
   - Dirígete a `http://localhost:8080/login`
   - Ingresa con las credenciales del usuario administrador creado.
   - En la barra de navegación aparecerá visible el enlace **Admin** (`/admin/productos`), permitiéndote gestionar el catálogo.

---

## 📖 Documentación de la API REST (Swagger / OpenAPI)

El sistema expone endpoints REST para la administración e integración programática del inventario bajo el prefijo `/api/admin/productos`.

La documentación interactiva cumple con el estándar **OpenAPI 3.0** y está disponible en:

| Recurso | URL | Acceso |
| :--- | :--- | :--- |
| **Swagger UI (Consola Interactiva)** | [`http://localhost:8080/swagger-ui.html`](http://localhost:8080/swagger-ui.html) | Requiere sesión con rol `ROLE_ADMIN` |
| **OpenAPI Specification (JSON)** | [`http://localhost:8080/v3/api-docs`](http://localhost:8080/v3/api-docs) | Requiere sesión con rol `ROLE_ADMIN` |

### Endpoints REST Disponibles

| Método HTTP | Endpoint | Descripción | Código de Respuesta |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/admin/productos` | Lista la totalidad de productos registrados en base de datos. | `200 OK` |
| `GET` | `/api/admin/productos/{id}` | Obtiene el detalle de un producto específico mediante su ID. | `200 OK` / `404 Not Found` |
| `POST` | `/api/admin/productos` | Da de alta un nuevo producto a través de su DTO. | `201 Created` / `400 Bad Request` |
| `PUT` | `/api/admin/productos` | Actualiza la información y tallas de un producto existente. | `200 OK` / `400 Bad Request` |
| `DELETE` | `/api/admin/productos/{id}` | Elimina un producto del catálogo por su ID. | `200 OK` |

---

## ⚙️ Variables de Entorno

La siguiente tabla resume las variables de configuración admitidas por la aplicación:

| Variable de Entorno | Propiedad Spring Boot Equivalente | Valor por Defecto | Descripción |
| :--- | :--- | :--- | :--- |
| `SERVER_PORT` | `server.port` | `8080` | Puerto TCP donde se levanta el servidor web Tomcat. |
| `SPRING_DATASOURCE_URL` | `spring.datasource.url` | `jdbc:postgresql://localhost:5432/xfit...` | Cadena JDBC de conexión a PostgreSQL. |
| `SPRING_DATASOURCE_USERNAME` | `spring.datasource.username` | `postgres` | Usuario con permisos en la base de datos. |
| `SPRING_DATASOURCE_PASSWORD` | `spring.datasource.password` | `postgres` | Contraseña de autenticación de PostgreSQL. |
| `SPRING_JPA_HIBERNATE_DDL_AUTO` | `spring.jpa.hibernate.ddl-auto` | `update` | Estrategia de sincronización de esquemas Hibernate (`update`, `validate`, `none`). |
| `APP_UPLOAD_DIR` | `app.upload.dir` | `uploads/images` | Ruta relativa o absoluta del filesystem para almacenar imágenes subidas. |

---

## 📂 Estructura del Proyecto

```text
XFitTiendaDeportiva/
├── .mvn/wrapper/                  # Archivos de configuración de Maven Wrapper
├── uploads/images/                # Directorio del filesystem donde se persisten las imágenes
├── src/
│   ├── main/
│   │   ├── java/co/edu/local/xfit/
│   │   │   ├── config/            # Configuraciones: Spring Security, Swagger/OpenAPI, WebMvc
│   │   │   ├── controller/        # Controladores MVC: PublicController, AdminController, CarritoController
│   │   │   ├── dto/               # Objetos de Transferencia de Datos (DTOs)
│   │   │   ├── model/             # Entidades JPA: Usuario, Rol, Producto, Pedido, TallaStock, etc.
│   │   │   ├── repository/        # Repositorios Spring Data JPA
│   │   │   ├── restcontroller/    # Endpoints RESTful para gestión de productos
│   │   │   ├── services/          # Interfaces de lógica de negocio
│   │   │   ├── servicesimpl/      # Implementaciones de servicios y lógica transaccional
│   │   │   └── XFitTiendaDeportivaApplication.java  # Clase principal Spring Boot
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/           # Hojas de estilo CSS personalizadas
│   │       │   ├── images/        # Logotipos e imágenes estáticas del sitio
│   │       │   └── js/            # Scripts JavaScript vanilla (validaciones y avisos)
│   │       ├── templates/         # Plantillas HTML5 con Thymeleaf (vistas públicas y admin)
│   │       │   └── error/         # Vistas de error personalizadas (403, 404, 500)
│   │       └── application.properties # Archivo de propiedades centralizado
│   └── test/                      # Pruebas unitarias y de integración
├── .env.example                   # Plantilla de variables de entorno seguras
├── .gitignore                     # Reglas de exclusión de Git profesionales
├── mvnw / mvnw.cmd                # Scripts de ejecución de Maven Wrapper
├── pom.xml                        # Descriptor del proyecto Maven y árbol de dependencias
└── README.md                      # Documentación técnica integral
```

---

## 🎓 Contexto Académico

Este proyecto fue ideado, diseñado y construido como trabajo integrador final para la asignatura de **Programación Web** correspondiente al **IV Semestre** del programa de Ingeniería de la **Universidad Surcolombiana (USCO)**.

### Objetivos y Competencias Demostradas:
- Implementación rigurosa del patrón arquitectónico **Modelo-Vista-Controlador (MVC)**.
- Dominio del ciclo de vida de peticiones HTTP, manejo de sesiones de usuario y persistencia temporal.
- Seguridad en aplicaciones web modernas mediante **Spring Security 6**, incorporando autenticación por base de datos, encriptación BCrypt y autorización basada en roles (RBAC).
- Gestión de relaciones complejas en bases de datos relacionales (`OneToMany`, `ManyToOne`, `ManyToMany`) con **JPA/Hibernate** y control de integridad referencial.
- Desarrollo y documentación de **APIs RESTful** bajo los estándares de la industria (OpenAPI 3 / Swagger).
- Buenas prácticas de código limpio (Clean Code), encapsulamiento, uso de DTOs y manejo resiliente de errores.

---

## 📄 Licencia

Este proyecto está bajo la Licencia **MIT**. Consulta el archivo [LICENSE](LICENSE) para más detalles.

---

## 👤 Autor y Contacto

**Miguel Medina Diaz**
- **GitHub:** [@MiguelMD06](https://github.com/MiguelMD06)
- **Repositorio:** [Proyecto-Final---PW-Miguel-Medina-Diaz](https://github.com/MiguelMD06/Proyecto-Final---PW-Miguel-Medina-Diaz)
- **Institución:** Universidad Surcolombiana (USCO)
