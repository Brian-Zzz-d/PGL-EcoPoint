# 🌱 EcoPoint — Proyecto Intermodular (PGL · PGV · AED)

Repositorio oficial del proyecto **EcoPoint**. Este único repositorio contiene tanto el cliente móvil como el servidor y la capa de persistencia, organizados por carpetas independientes para facilitar la corrección individual de cada módulo profesional.

---

## 🎯 Guía Rápida de Corrección por Módulo (Rúbrica)

| Asignatura / Módulo | Carpeta a Evaluar | Qué incluye este repositorio para su evaluación |
| :--- | :--- | :--- |
| **PGL** *(Programación Multimedia y Dispositivos Móviles)* | [`front-pgl/`](./front-pgl) | • App nativa Android en **Kotlin** con arquitectura **MVVM**.<br>• Interfaz híbrida: **XML Views** (Login, Registro, Listado/Filtros, Formulario) + **Jetpack Compose** (Detalle).<br>• Consumo asíncrono de API REST mediante **Retrofit + Coroutines**.<br>• Operaciones **CRUD** completas sobre residuos y gestión de sesión. |
| **PGV** *(Programación de Servicios y Procesos)* | [`back-AED-PGV/`](./back-AED-PGV) | • Servidor **API REST** con exposición de endpoints HTTP (`GET`, `POST`, `PUT`, `DELETE`).<br>• Gestión de peticiones y respuestas JSON con códigos de estado HTTP estándar (`200`, `201`, `400`, `404`).<br>• Atención concurrente a múltiples peticiones de clientes y validación de datos en red. |
| **AED** *(Acceso a Datos)* | [`back-AED-PGV/`](./back-AED-PGV) | • Mapeo Objeto-Relacional (**ORM** con JPA/Hibernate) y conexión a base de datos relacional.<br>• Repositorios de acceso a datos, consultas filtradas e integridad referencial.<br>• Implementación de relación **N:M** mediante tabla intermedia.<br>*(Nota: Los manuales de usuario e instalación en PDF se adjuntan en la tarea del Campus de AED).* |

---

## 📂 Estructura del Repositorio

```text
PGL-EcoPoint/
├── front-pgl/          # Módulo PGL: Aplicación Android nativa (Android Studio / Kotlin)
├── back-AED-PGV/       # Módulos PGV y AED: API REST, lógica de negocio y persistencia (IntelliJ IDEA)
└── README.md           # Documentación general y guía de evaluación
```

---

## 📱 Detalle Técnico — Módulo PGL (`front-pgl/`)

Cliente móvil desarrollado en **Android Studio** con **Kotlin** siguiendo el patrón **MVVM** (*Model-View-ViewModel*).

### Arquitectura y Pantallas
* **Capas del proyecto:** `data/model` (DTOs), `data/network` (cliente Retrofit), `data/repository`, `ui` (Activities/Composables), `viewmodel` (LiveData/StateFlow) y `util`.
* **Pantallas en XML Views:** `LoginActivity`, `RegistroActivity`, `MainActivity` (listado con buscador en tiempo real y chips de filtrado por categoría) y `FormResiduoActivity` (alta y edición).
* **Pantallas en Jetpack Compose:** `DetalleResiduoActivity` (vista de detalle con acciones de edición y borrado).

### Flujo CRUD en la App
| Operación | Verbo HTTP | Flujo en la Interfaz |
| :--- | :---: | :--- |
| **Listar / Filtrar** | `GET` | `MainActivity` (Búsqueda por texto y filtro por categoría) |
| **Crear** | `POST` | Botón flotante `+` en `MainActivity` → `FormResiduoActivity` |
| **Editar** | `PUT` | Selección de tarjeta → `DetalleResiduoActivity` → *Editar residuo* |
| **Eliminar** | `DELETE` | Selección de tarjeta → `DetalleResiduoActivity` → *Eliminar residuo* |

### Ejecución (Android)
1. Abrir la carpeta `front-pgl/` en **Android Studio**.
2. Configurar la URL base del servidor en el cliente de red (`http://10.0.2.2:8080/` para emulador Android o la IP local de la máquina en red).
3. Sincronizar Gradle y ejecutar en un emulador o dispositivo físico (API 24+).

---

## ⚙️ Detalle Técnico — Módulos PGV y AED (`back-AED-PGV/`)

Backend desarrollado en **IntelliJ IDEA** que unifica la capa de servicios en red (**PGV**) y la capa de persistencia sobre base de datos relacional (**AED**).

### Separación de Responsabilidades (PGV vs AED)
* **Capa de Servicios en Red (PGV):** Controladores REST (`@RestController`) encargados de recibir peticiones HTTP concurrentes desde la app Android, deserializar los cuerpos JSON, validar parámetros y devolver respuestas estructuradas con su código de estado correspondiente.
* **Capa de Persistencia y Datos (AED):** Entidades `@Entity` mapeadas con JPA/Hibernate, repositorios (`JpaRepository`) para operaciones CRUD y gestión de relaciones entre tablas (incluyendo relación **N:M**).

### Endpoints Expuestos (API REST — PGV)

#### Autenticación y Usuarios
* `POST /api/usuarios/login` — Validación de credenciales e inicio de sesión.
* `POST /api/usuarios/registro` — Alta de nuevos usuarios en la base de datos.

#### Gestión de Residuos (CRUD)
* `GET /api/residuos` — Listado completo de residuos (admite filtrado).
* `GET /api/residuos/{id}` — Consulta de detalle de un residuo por ID.
* `POST /api/residuos` — Inserción de un nuevo residuo.
* `PUT /api/residuos/{id}` — Modificación de un residuo existente.
* `DELETE /api/residuos/{id}` — Borrado de un residuo por ID.

#### Relación N:M (Persistencia AED + Endpoints PGV)
* `GET /api/usuarios/{id}/residuos` — Obtiene los elementos vinculados mediante la tabla intermedia N:M.
* `POST /api/usuarios/{id}/residuos/{residuoId}` — Crea el vínculo en la relación N:M.
* `DELETE /api/usuarios/{id}/residuos/{residuoId}` — Elimina el vínculo de la relación N:M.

### Ejemplo de Cuerpo JSON (`POST` / `PUT`)
```json
{
  "nombre": "Botella de plástico PET",
  "categoria": "Envases",
  "descripcion": "Depositar en el contenedor amarillo tras vaciar el contenido."
}
```

### Ejecución (Backend y Base de Datos)
1. Abrir la carpeta `back-AED-PGV/` en **IntelliJ IDEA**.
2. Configurar las credenciales de conexión a la base de datos en `application.properties` (o `application.yml`).
3. Ejecutar la clase principal de la aplicación para levantar el servidor REST y validar la conexión con la base de datos.

---

## 👤 Autor
* **Brian** — [@Brian-Zzz-d](https://github.com/Brian-Zzz-d)
