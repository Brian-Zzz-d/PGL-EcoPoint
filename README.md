# 🌱 EcoPoint — Plataforma de Gestión y Reciclaje de Residuos

Repositorio oficial del proyecto intermodular **EcoPoint**, estructurado en dos módulos independientes que integran los contenidos de **PGL** (Cliente Móvil), **PGV** (Servicios REST) y **AED** (Persistencia y Acceso a Datos).

---

## 📂 Estructura del Repositorio

```text
PGL-EcoPoint/
├── front-pgl/          # Aplicación Android nativa (PGL: Kotlin, MVVM, XML Views + Jetpack Compose)
├── back-pgv/           # Backend API REST y Persistencia (PGV: Endpoints HTTP | AED: JPA/ORM, BBDD y relación N:M)
└── README.md           # Documentación general del proyecto
```

---

## 📱 Módulo 1: Aplicación Móvil (`front-pgl` — PGL)

Cliente móvil desarrollado en **Android Studio** con **Kotlin** siguiendo el patrón arquitectónico **MVVM** (*Model-View-ViewModel*).

### Características Técnicas
* **Arquitectura:** Separación por capas (`data/model`, `data/network`, `data/repository`, `ui`, `viewmodel`, `util`).
* **Interfaces Híbridas:**
  * **XML Views:** `LoginActivity`, `RegistroActivity`, `MainActivity` (listado y buscador con chips de filtrado) y `FormResiduoActivity` (creación y edición).
  * **Jetpack Compose:** `DetalleResiduoActivity` (vista de detalle con acciones de edición y borrado).
* **Consumo de API:** Comunicación asíncrona mediante Retrofit/Coroutines conectada a los endpoints de `back-pgv`.

### Flujo CRUD en la App
| Operación | Método HTTP | Pantalla / Acción |
| :--- | :---: | :--- |
| **Listar / Filtrar** | `GET` | `MainActivity` (Búsqueda por texto y chips por categoría) |
| **Crear** | `POST` | Botón flotante `+` en `MainActivity` → `FormResiduoActivity` |
| **Editar** | `PUT` | Selección de tarjeta → `DetalleResiduoActivity` → *Editar residuo* |
| **Eliminar** | `DELETE` | Selección de tarjeta → `DetalleResiduoActivity` → *Eliminar residuo* |

### Puesta en marcha (Android)
1. Abrir la carpeta `front-pgl/` desde **Android Studio**.
2. Configurar la URL base del servidor en el cliente de red (`10.0.2.2` para emulador Android o la IP local de la máquina en red).
3. Sincronizar Gradle y ejecutar en un emulador o dispositivo físico (API 24+).

---

## ⚙️ Módulo 2: Backend API REST y Persistencia (`back-pgv` — PGV & AED)

Servidor encargado tanto de la exposición de servicios en red (**PGV**) como de la gestión de base de datos, mapeo objeto-relacional y lógica de persistencia (**AED**).

### Arquitectura por Módulos
* **Capa de Servicios y Comunicación (PGV):** Controladores REST (`@RestController`), gestión de peticiones/respuestas HTTP (`GET`, `POST`, `PUT`, `DELETE`), códigos de estado y validación de entrada.
* **Capa de Acceso a Datos (AED):** Entidades mapeadas mediante ORM (JPA/Hibernate), repositorios de consulta, conexión a la base de datos relacional y gestión de integridad referencial incluyendo relación **N:M**.

### Endpoints Principales

#### Autenticación y Usuarios
* `POST /api/usuarios/login` — Inicio de sesión y validación de credenciales.
* `POST /api/usuarios/registro` — Registro de nuevos usuarios.

#### Gestión de Residuos (CRUD)
* `GET /api/residuos` — Obtiene el listado completo de residuos (admite filtros por nombre o categoría).
* `GET /api/residuos/{id}` — Obtiene el detalle de un residuo específico.
* `POST /api/residuos` — Crea un nuevo registro de residuo.
* `PUT /api/residuos/{id}` — Actualiza los datos de un residuo existente.
* `DELETE /api/residuos/{id}` — Elimina un residuo por su identificador.

#### Relación N:M (Persistencia AED / Endpoints PGV)
* `GET /api/usuarios/{id}/residuos` — Consulta los elementos asociados mediante la tabla intermedia N:M.
* `POST /api/usuarios/{id}/residuos/{residuoId}` — Asocia ambas entidades en la relación N:M.
* `DELETE /api/usuarios/{id}/residuos/{residuoId}` — Elimina la asociación N:M.

### Ejemplo de Payload JSON (`POST` / `PUT`)
```json
{
  "nombre": "Botella de plástico PET",
  "categoria": "Envases",
  "descripcion": "Depositar en el contenedor amarillo tras vaciar el contenido."
}
```

### Puesta en marcha (Backend y Base de Datos)
1. Abrir la carpeta `back-pgv/` desde **IntelliJ IDEA**.
2. Verificar las credenciales y URL de conexión a la base de datos en el archivo de configuración (`application.properties` / `application.yml`).
3. Ejecutar la clase principal de la aplicación para levantar el servidor y generar/validar el esquema de datos.

---

## 👤 Autor
* **Brian** — [@Brian-Zzz-d](https://github.com/Brian-Zzz-d)
