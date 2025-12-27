# LiterAlura - Catálogo de Libros y Autores 📚

**LiterAlura** es una herramienta de consola interactiva desarrollada en Java con el framework **Spring Boot**. Su objetivo es facilitar la gestión bibliográfica mediante el consumo de la API pública de [Gutendex](https://gutendex.com/), permitiendo la búsqueda, persistencia y análisis estadístico de libros y autores en una base de datos relacional PostgreSQL.

Este proyecto es el resultado del desafío propuesto por Alura Latam dentro de la formación Oracle Next Education (ONE).

---

## 🚀 Funcionalidades Principales

La aplicación presenta un menú intuitivo con las siguientes opciones:

1.  **Buscar libro por título:** Consulta la API externa, extrae el libro solicitado y lo guarda en la base de datos vinculándolo a su autor.
2.  **Listar libros registrados:** Muestra todos los libros almacenados localmente con su título, autor, idioma y descargas.
3.  **Listar autores registrados:** Lista todos los autores presentes en la base de datos con sus respectivas fechas de nacimiento y fallecimiento.
4.  **Listar autores vivos en determinado año:** Utiliza **Derived Queries** de JPA para filtrar autores que estaban con vida en un año específico.
5.  **Listar libros por idioma:** Permite filtrar la colección por códigos internacionales (ej: `es` para español, `en` para inglés).
6.  **Carga masiva (URL base):** Pobla la base de datos de forma automática con los 32 libros más populares de la API.
7.  **Estadísticas de idiomas:** Emplea **Java Streams** para generar un conteo dinámico de la cantidad de libros registrados según el idioma seleccionado.

---

## 🛠️ Tecnologías Utilizadas

* **Java 17**: Lenguaje de programación base.
* **Spring Boot 3.x**: Gestión de dependencias e inversión de control.
* **Spring Data JPA**: Abstracción para el manejo de la persistencia en PostgreSQL.
* **PostgreSQL**: Sistema de gestión de base de datos relacional.
* **Jackson**: Biblioteca para procesar datos JSON.
* **Maven**: Gestión del ciclo de vida del proyecto.


## ⚙️ Configuración del Proyecto

### 1. Base de Datos
Debes configurar tu instancia de PostgreSQL y actualizar las credenciales en el archivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literAlura_db
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña

# Configuración de JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true



## 2. Estructura de Entidades
El sistema utiliza una relación **Muchos a Uno (`@ManyToOne`)**:

* La tabla `libros` posee una clave foránea `autor_id`.
* Se implementa una restricción de **Unicidad (`UNIQUE`)** en el título de los libros para evitar duplicados.


## 💻 Ejecución del Sistema
Sigue estos pasos para poner en marcha el catálogo:

1.  **Clonar el repositorio:**
    ```bash
    git clone [https://github.com/Monti710/LiterAlura.git](https://github.com/Monti710/LiterAlura.git)
    ```
2.  **Construir el proyecto:**
    ```bash
    mvn clean install
    ```
3.  **Ejecutar la aplicación:**
    ```bash
    mvn spring-boot:run
    ```

---

## 📝 Ejemplo de Consulta
Al ejecutar la búsqueda por título, obtendrás una salida similar a esta:

```text
----- LIBRO -----
Título: Pride and Prejudice
Autor: Austen, Jane (1775 - 1817)
Idioma: en
Número de descargas: 85862
-----------------
