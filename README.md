# Práctica - Implementación de Módulos de Noticias, Videos de YouTube y Revistas Institucionales con Supabase SDK (UTEQ)

**Materia:** Aplicaciones Móviles<br>
**Estudiante:** Niurca Scarleth Bone Arroyo<br>
**Fecha:** 24/11/2026<br>
**Institución:** Universidad Técnica Estatal de Quevedo

---
## Descripción

Esta aplicación móvil nativa para Android desarrollada en Kotlin amplía las funcionalidades institucionales de la **Universidad Técnica Estatal de Quevedo (UTEQ)** incorporando tres nuevos módulos interactivos:

1. **Noticias Institucionales:** Mapeo y despliegue de los últimos 10 titulares, categorías y portadas informativas.
2. **Videos de Resúmenes Semanales:** Visualización de los últimos 10 videos de YouTube con acceso directo a la plataforma.
3. **Revistas Mensuales UTEQ:** Consulta de las últimas 10 ediciones de la revista institucional en formato horizontal, formateando los meses al español y abriendo los documentos PDF oficiales.

Asimismo, conserva de manera funcional el módulo original de consulta de estudiantes y materias filtradas por semestre mediante `Exposed Dropdown Menu` y `ListView` con *Skeleton Loading* (Shimmer).

---
## Capturas de Evidencia de la Interfaz

### 1. Módulo de Noticias Institucionales
![Evidencia del Módulo de Noticias UTEQ](app/src/main/res/drawable/evidencia_noticias.png)

### 2. Módulo de Resúmenes Semanales (Videos de YouTube)
![Evidencia del Módulo de Videos UTEQ](app/src/main/res/drawable/evidencia_videos.png)

### 3. Módulo de Revista Institucional Mensual
![Evidencia del Módulo de Revistas UTEQ](app/src/main/res/drawable/evidencia_revistas.png)

### 4. Módulo Anterior de Alumnos y Selectores en Cascada
![Captura de pantalla de la interfaz de alumnos](app/src/main/res/drawable/evidencia_practica5.png)

---
## Características Principales

* **Módulo de Noticias (`NoticiasActivity`):**
  * Pantalla inicial de inicio de la aplicación.
  * Consulta asíncrona a la tabla `noticias` en Supabase ordenada por `fecha_publicacion` de manera descendente (límite de 10 registros).
  * Despliegue de categoría con distintivo visual, titular en negrita, portada con **Glide**, fecha de publicación y enlace original desplegable con `Intent.ACTION_VIEW`.

* **Módulo de Videos de YouTube (`VideosYoutubeActivity`):**
  * Consulta asíncrona a la tabla `videos_youtube` ordenada por `fecha_publicacion` descendente (límite de 10 registros).
  * Portada con superposición de botón de reproducción oficial de YouTube y enlace externo para abrir el video en la app nativa o navegador.

* **Módulo de Revistas Institucionales (`RevistasActivity`):**
  * Consulta asíncrona a la tabla `revistas` ordenada por `anio` descendente y `mes` descendente (límite de 10 registros).
  * **Distribución Horizontal Requerida:** Lado izquierdo reservado para la portada vertical sin deformación; lado derecho para el título, año, nombre del mes en español (v.g. *Junio 2025*, *Mayo 2025*, *Abril 2025*) y enlace directo a la vista del archivo PDF.

* **Barra de Navegación Institucional:**
  * Navegación fluida por pestañas (*Noticias*, *Videos*, *Revistas*, *Más*) integrada en la parte superior de cada interfaz con resaltado de la pestaña activa.
  * Pestaña **"Más"** para acceder a la funcionalidad original de consulta de Alumnos por Semestre y Materia (`MainActivity`).

* **Carga de Imágenes con Glide:**
  * Uso de Glide para la inserción eficiente e imágenes de reemplazo (*placeholders*) en caso de fallas de red.

---
## Detalles Técnicos y Dependencias

* **Lenguaje y Plataforma:**
  * **Kotlin:** Lenguaje principal de desarrollo.
  * **Android SDK:** Configurado con `compileSdk 37` y `minSdk 37`.
* **Librerías Incorporadas:**
  * **Supabase Postgrest Kotlin (`io.github.jan-tennert.supabase`):** Cliente para la interacción con la base de datos remota Supabase.
  * **Glide (`com.github.bumptech.glide:glide:4.16.0`):** Carga y procesamiento asíncrono de imágenes de portada desde la web.
  * **Material Design 3 (`com.google.android.material:material`):** Componentes modernos de interfaz de usuario.
  * **Facebook Shimmer (`com.facebook.shimmer:shimmer`):** Generación de animaciones Skeleton para las transiciones de carga.
  * **Kotlinx Serialization & Ktor Client:** Deserialización automática de respuestas JSON a modelos de datos Kotlin.
* **Componentes de Código:**
  * **Actividades:** `NoticiasActivity.kt` (Inicio), `VideosYoutubeActivity.kt`, `RevistasActivity.kt`, `MainActivity.kt`.
  * **Modelos:** `Noticia.kt`, `VideoYoutube.kt`, `Revista.kt`, `Alumno.kt`, `Materia.kt`.
  * **Adaptadores:** `NoticiasAdapter.kt`, `VideosYoutubeAdapter.kt`, `RevistasAdapter.kt`, `AlumnoAdapter.kt`.
  * **Utilidades:** `NoticiasUtils.kt`, `VideosYoutubeUtils.kt`, `RevistasUtils.kt`, `SupabaseManager.kt`, `SupabaseErrorHandler.kt`.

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
            │               ├── NoticiasActivity.kt
            │               ├── VideosYoutubeActivity.kt
            │               ├── RevistasActivity.kt
            │               ├── MainActivity.kt
            │               ├── AlumnoAdapter.kt
            │               ├── adapters/
            │               │   ├── NoticiasAdapter.kt
            │               │   ├── VideosYoutubeAdapter.kt
            │               │   └── RevistasAdapter.kt
            │               ├── data/
            │               │   └── SupabaseManager.kt
            │               ├── models/
            │               │   ├── Noticia.kt
            │               │   ├── VideoYoutube.kt
            │               │   ├── Revista.kt
            │               │   ├── Alumno.kt
            │               │   └── Materia.kt
            │               └── utils/
            │                   ├── NoticiasUtils.kt
            │                   ├── VideosYoutubeUtils.kt
            │                   ├── RevistasUtils.kt
            │                   └── SupabaseErrorHandler.kt
            └── res/
                ├── drawable/
                │   ├── evidencia_noticias.png
                │   ├── evidencia_videos.png
                │   ├── evidencia_revistas.png
                │   ├── evidencia_revista.png
                │   ├── evidencia_practica5.png
                │   ├── evidencia_practica4.png
                │   ├── bg_header_green.xml
                │   ├── bg_logo_container.xml
                │   ├── bg_noticia_card.xml
                │   ├── bg_categoria_badge.xml
                │   ├── bg_tab_indicator.xml
                │   ├── bg_image_placeholder.xml
                │   ├── ic_uteq_noticias.xml
                │   ├── ic_uteq_youtube.xml
                │   ├── ic_uteq_revistas.xml
                │   ├── ic_uteq_calendario.xml
                │   ├── ic_uteq_enlace_externo.xml
                │   ├── ic_uteq_pdf.xml
                │   ├── ic_uteq_reproducir.xml
                │   └── uteq.webp
                ├── layout/
                │   ├── activity_noticias.xml
                │   ├── item_noticia.xml
                │   ├── activity_videos_youtube.xml
                │   ├── item_video_youtube.xml
                │   ├── activity_revistas.xml
                │   ├── item_revista.xml
                │   ├── activity_main.xml
                │   ├── item_alumno.xml
                │   └── item_skeleton_alumno.xml
                └── values/
                    ├── colors.xml
                    ├── dimens.xml
                    ├── strings.xml
                    └── themes.xml
```
