# Práctica 5 - UI, Exposed Dropdown Menu y ListView con Supabase (Tema 6)

**Materia:** Aplicaciones Móviles<br>
**Estudiante:** Niurca Scarleth Bone Arroyo<br>
**Fecha:** 24/11/2026<br>
**Institución:** Universidad Técnica Estatal de Quevedo

---
## Descripción

Esta aplicación móvil para Android desarrollada en Kotlin implementa menús desplegables avanzados (`Exposed Dropdown Menu` con Material 3) para la selección de **Semestre** y **Materia**, realizando consultas asíncronas filtradas a una base de datos remota en Supabase. Asimismo, muestra el listado de estudiantes mediante un `ListView` nativo utilizando un adaptador personalizado (`AlumnoAdapter`) y un efecto de carga *Skeleton Loading* (Shimmer).

---
## Captura de Pantalla de la Interfaz (Dropdowns y Lista de Alumnos)

![Captura de pantalla de la interfaz](app/src/main/res/drawable/evidencia_practica5.png)

---
## Características

La aplicación incluye las siguientes características y elementos de interfaz implementados:

* **Selectores en Cascada (Exposed Dropdown Menus):** Permiten seleccionar el semestre/nivel (cargado desde recursos locales `strings.xml`) para consultar y poblar dinámicamente las materias desde la tabla `materias` en Supabase.
* **Consulta asíncrona de datos:** Obtiene los registros filtrados de materias y el listado general de la tabla `alumnos` mediante corrutinas de Kotlin.
* **ListView con Adaptador Personalizado:** Despliega los estudiantes utilizando `AlumnoAdapter` y una vista de fila optimizada (`item_alumno.xml`).
* **Pantalla de carga Skeleton Loading:** Muestra una animación Shimmer con contenedores de prueba (*placeholders*) mientras los datos se reciben de la red.
* **Control de errores:** Despliega diálogos informativos de alerta (`MaterialAlertDialogBuilder`) en caso de fallos de red o excepciones.
* **Interfaz adaptativa y moderna:** Diseño basado en Material 3 con menús desplegables flotantes y soporte *Edge-to-Edge*.

---
## Detalles Técnicos

La implementación técnica del proyecto se compone de los siguientes elementos principales:

* **Lenguaje y Plataforma:**
  * **Kotlin:** Lenguaje principal de desarrollo.
  * **Android SDK:** Configurado con `compileSdk 37` y `minSdk 37`.
* **Arquitectura y Componentes:**
  * **`MainActivity.kt`:** Actividad principal que gestiona la vista, inicializa los Exposed Dropdown Menus de Semestre y Materia, y administra el llenado del `ListView` de alumnos.
  * **`SupabaseManager.kt`:** Objeto singleton que inicializa el cliente de Supabase con el módulo `Postgrest`.
  * **`Alumno.kt` y `Materia.kt`:** Clases de datos serializables (`@Serializable`) que mapean las tablas remotas de Supabase.
  * **`AlumnoAdapter.kt`:** Adaptador personalizado (`ArrayAdapter<Alumno>`) para renderizar cada elemento en el `ListView`.
  * **`SupabaseErrorHandler.kt`:** Utilidad encargada de capturar excepciones de red y mostrar alertas descriptivas.
* **Librerías y Dependencias:**
  * **Supabase Postgrest Kotlin (`io.github.jan-tennert.supabase`):** Cliente para la comunicación con la base de datos Supabase.
  * **Material Design 3 (`com.google.android.material:material`):** Componentes UI modernos como `TextInputLayout` y `AutoCompleteTextView`.
  * **Facebook Shimmer (`com.facebook.shimmer:shimmer`):** Generación de animaciones para el componente Skeleton.
  * **Kotlinx Serialization & Ktor Client:** Deserialización de JSON y motor HTTP subyacente.
* **Diseño y Recursos Visuales:**
  * **`activity_main.xml`:** Layout principal estructurado con `ConstraintLayout`, `TextInputLayout` (ExposedDropdownMenu), `ListView` y `ShimmerFrameLayout`.
  * **`item_alumno.xml`:** Vista parcial para las filas del listado de alumnos.
  * **`item_skeleton_alumno.xml`:** Vista parcial para el efecto de carga esquelética.
* **Configuración de Seguridad:**
  * **`local.properties`:** Almacena de forma privada las credenciales `SUPABASE_URL` y `SUPABASE_KEY`.

---
## Estructura del Proyecto

```text
Practica1711/
├── .gitignore
├── README.md
├── build.gradle.kts
├── local.properties.example
├── settings.gradle.kts
└── app/
    ├── build.gradle.kts
    └── src/
        └── main/
            ├── AndroidManifest.xml
            ├── java/
            │   └── com/
            │       └── example/
            │           └── practica1711/
            │               ├── MainActivity.kt
            │               ├── AlumnoAdapter.kt
            │               ├── data/
            │               │   └── SupabaseManager.kt
            │               ├── models/
            │               │   ├── Alumno.kt
            │               │   └── Materia.kt
            │               └── utils/
            │                   └── SupabaseErrorHandler.kt
            └── res/
                ├── drawable/
                │   ├── evidencia_practica5.png
                │   ├── evidencia_practica4.png
                │   ├── bg_skeleton_card.xml
                │   ├── bg_skeleton_placeholder.xml
                │   └── uteq.webp
                ├── layout/
                │   ├── activity_main.xml
                │   ├── item_alumno.xml
                │   └── item_skeleton_alumno.xml
                └── values/
                    ├── colors.xml
                    ├── strings.xml
                    └── themes.xml
```
