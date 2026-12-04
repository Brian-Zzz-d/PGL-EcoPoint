# 🌱 EcoPoint — Plataforma de Gestión y Reciclaje de Residuos

Repositorio oficial del proyecto **EcoPoint**, dividido en dos módulos independientes dentro de la misma arquitectura: la aplicación móvil nativa para Android (**PGL**) y el servidor REST API (**PGV**).

---

## 📂 Estructura del Repositorio

```text
PGL-EcoPoint/
├── front-pgl/          # Aplicación Android nativa (Kotlin, MVVM, XML Views + Jetpack Compose)
├── back-pgv/           # API REST Backend (Endpoints CRUD, validaciones y relación N:M)
└── README.md           # Documentación general del proyecto
```

---

## 📱 Módulo 1: Aplicación Móvil (`front-pgl`)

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

## ⚙️ Módulo 2: Backend API REST (`back-pgv`)

Servidor encargado de la lógica de negocio, persistencia de datos, validaciones y gestión de relaciones **N:M** entre entidades.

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

#### Relación N:M (Puntos de Reciclaje / Categorías / Favoritos)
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

### Puesta en marcha (Backend)
1. Abrir la carpeta `back-pgv/` desde **IntelliJ IDEA**.
2. Verificar las credenciales de conexión a la base de datos en el archivo de configuración (`application.properties` / `application.yml`).
3. Ejecutar la clase principal de la aplicación.

---

## 👤 Autor
* **Brian** — [@Brian-Zzz-d](https://github.com/Brian-Zzz-d)
