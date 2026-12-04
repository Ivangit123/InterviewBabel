# API REST - Gestión de Empleados (`InterviewBabel`)

Servicio RESTful desarrollado con **Spring Boot** para la administración de empleados (CRUD, búsqueda por nombre, registro de headers en logs y monitoreo con Actuator).

## Tecnologías Utilizadas
* **Java 17**
* **Spring Boot 3.x**
* **MySQL 8.0**
* **Docker**
* **Lombok**
* **SpringDoc OpenAPI (Swagger UI)**
* **Maven**

---

## 1. Instalación y Configuración de Base de Datos

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/Ivangit123/InterviewBabel.git
   cd InterviewBabel
   ```

2. **Levantar MySQL en Docker:**
   Ejecuta el siguiente comando para crear el contenedor y la base de datos `db_interview`:
   ```bash
   docker run --name mysql-interview \
     -e MYSQL_ROOT_PASSWORD=sasa \
     -e MYSQL_DATABASE=db_interview \
     -p 3306:3306 \
     -d mysql:8.0
   ```

---

## 2. Ejecución Local (Maven)

Puedes iniciar la aplicación desde la terminal con Maven:
```bash
mvn clean spring-boot:run
```

O compilando el `.jar` y ejecutándolo:
```bash
mvn clean package -DskipTests
java -jar target/InterviewBabel-0.0.1-SNAPSHOT.jar
```

La aplicación estará disponible en: `http://localhost:8080/api/v1`

---

## 3. Ejecución con Docker (Opcional)

Si deseas ejecutar tanto la base de datos como el microservicio dentro de contenedores conectados por una red interna:

1. **Crear la red de Docker:**
   ```bash
   docker network create babel-net
   ```

2. **Conectar o levantar MySQL dentro de la red:**
   * Si **ya creaste** el contenedor `mysql-interview` en el paso 1:
     ```bash
     docker network connect babel-net mysql-interview
     ```
   * Si lo vas a crear desde cero:
     ```bash
     docker run --name mysql-interview \
       --network babel-net \
       -e MYSQL_ROOT_PASSWORD=sasa \
       -e MYSQL_DATABASE=db_interview \
       -p 3306:3306 \
       -d mysql:8.0
     ```

3. **Compilar el `.jar` y construir la imagen del microservicio:**
   ```bash
   mvn clean package -DskipTests
   docker build -t interview-babel:1.0 .
   ```

4. **Ejecutar el contenedor de la API:**
   ```bash
   docker run -d --name api-interview \
     --network babel-net \
     -p 8080:8080 \
     -e SPRING_DATASOURCE_URL=jdbc:mysql://mysql-interview:3306/db_interview \
     interview-babel:1.0
   ```

---

## 4. Documentación y Monitoreo

* **Swagger UI (Documentación interactiva):**  
  `http://localhost:8080/api/v1/swagger-ui/index.html`
* **Spring Boot Actuator (Health Check):**  
  `http://localhost:8080/api/v1/actuator/health`

---

## 5. Endpoints Principales

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| `GET` | `/api/v1/employees` | Obtiene todos los empleados |
| `GET` | `/api/v1/employees/{id}` | Obtiene un empleado por ID |
| `GET` | `/api/v1/employees/search?name={nombre}` | Busca empleados por coincidencia parcial de nombre |
| `POST` | `/api/v1/employees` | Registra uno o varios empleados (lista JSON) |
| `PUT` | `/api/v1/employees/{id}` | Actualiza los datos de un empleado existente |
| `DELETE` | `/api/v1/employees/{id}` | Elimina un empleado por ID |

---

## 6. Logs y Trazabilidad
* Los logs se escriben en consola y en el archivo `logs/interview-babel.log`.

