# MusicBox-API 🎵

Backend de un clon "lite" de Spotify construido con Java, Spring Boot y Arquitectura Hexagonal. Este proyecto sirve como la API REST para gestionar canciones y listas de reproducción.

## 🚀 Tech Stack

* **Java 17**
* **Spring Boot 3+**
* **Spring Data JPA:** Para la persistencia de datos.
* **H2 Database:** Base de datos en memoria para desarrollo rápido.
* **Maven:** Gestor de dependencias.
* **Arquitectura Hexagonal:** (Puertos y Adaptadores) para un diseño desacoplado y mantenible.

---

## 🏗️ Estructura del Proyecto

Este proyecto sigue un diseño de Arquitectura Hexagonal para aislar la lógica de negocio de la tecnología.

* **`/domain`**: El núcleo del negocio. Contiene los modelos puros (`Song`, `Playlist`) y los "puertos" (interfaces) que definen los casos de uso (`in`) y los repositorios (`out`). No tiene dependencias de Spring.
* **`/application`**: El "cerebro". Contiene los servicios que implementan los casos de uso (puertos de entrada) y orquestan la lógica.
* **`/infrastructure`**: Los "enchufes" al mundo real. Contiene los adaptadores que implementan los puertos de salida (ej. Adaptadores JPA para la base de datos) y los adaptadores de entrada (ej. los Controladores de la API REST).

---

## 🛠️ Cómo Ejecutar

1.  Clona este repositorio.
2.  Ábrelo en tu IDE (como VS Code con el pack de Java).
3.  Ejecuta el método `main` en `MusicboxApiApplication.java`.
4.  La aplicación estará corriendo en `http://localhost:8080`.

---

## 📡 Endpoints Disponibles

### Canciones (Songs)

* **`GET /api/songs`**
    * Obtiene el catálogo completo de canciones.
    * *Poblado inicialmente por `data.sql`.*

### Listas de Reproducción (Playlists)

* **`GET /api/playlists`**
    * Obtiene una lista de todas las playlists creadas.

* **`POST /api/playlists`**
    * Crea una nueva lista de reproducción.
    * **Body (JSON):**
        ```json
        {
          "name": "Mi Lista de Rock"
        }
        ```

* **`POST /api/playlists/{playlistId}/songs/{songId}`**
    * Añade una canción existente a una playlist existente.
    * Usa los IDs de la playlist y la canción en la URL.

## 🗓️ Siguientes Pasos

* [X] Conectar este backend a un frontend en **React** (Proyecto: `musicbox-ui`).
* [X] Implementar el endpoint para ver el contenido de una playlist (`GET /api/playlists`).
* [X] Implementar el endpoint para añadir canciones a una playlist (`POST /api/playlists/{playlistId}/songs/{songId}`).