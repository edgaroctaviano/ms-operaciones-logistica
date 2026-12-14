# ms-operaciones-logistica

Proyecto para gestionar las operaciones de logística.

## Ejecución local (base de datos en Docker, aplicación en Spring)

1. Abre una terminal y entra a la raíz del proyecto (la carpeta donde están el `pom.xml` y el `docker-compose.yml`):

   ```bash
   cd ruta/al/proyecto/ms-operaciones-logistica
   ```

2. Levanta únicamente la base de datos PostgreSQL:

   ```bash
   docker compose up -d db
   ```

   Verifica que el contenedor esté en estado `healthy`:

   ```bash
   docker compose ps
   ```

3. Levanta el proyecto en Spring:

   ```bash
   mvn spring-boot:run
   ```

   La aplicación queda disponible en `http://localhost:8080`.

4. Ejecuta las peticiones de prueba. En la carpeta `src/main/resources` del proyecto se encuentra la colección de Postman:

   ```
   src/main/resources/operaciones-logistica.postman_collection.json
   ```

   Para usarla:
   1. Abre Postman y selecciona **Import**.
   2. Elige el archivo `operaciones-logistica.postman_collection.json`.
   3. Ejecuta las peticiones de la colección contra `http://localhost:8080`.

## Contenerizar el proyecto (aplicación y base de datos en Docker)

El proyecto incluye los archivos necesarios para contenerizarlo, ubicados en la raíz:

- `Dockerfile`: construye la imagen de la aplicación en dos etapas (compilación con Maven y ejecución con Java 21).
- `docker-compose.yml`: define dos servicios, `db` (PostgreSQL) y `app` (la aplicación).
- `.dockerignore`: excluye archivos innecesarios del contexto de construcción.

Pasos:

1. Asegúrate de que Docker esté en ejecución y de estar en la raíz del proyecto.

2. Si tienes la aplicación corriendo con `mvn spring-boot:run`, deténela para liberar el puerto `8080`.

3. Construye la imagen y levanta ambos servicios:

   ```bash
   docker compose up --build -d
   ```

   La base de datos se inicia primero y la aplicación espera a que esté lista antes de arrancar.

4. Revisa que los dos contenedores estén en ejecución y consulta los logs de la aplicación:

   ```bash
   docker compose ps
   docker compose logs -f app
   ```

5. La aplicación queda disponible en `http://localhost:8080`. Puedes usar la misma colección de Postman descrita arriba.