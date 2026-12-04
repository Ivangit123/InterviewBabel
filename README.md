# API REST - Gestión de Empleados (`InterviewBabel`)

## Tecnologías Utilizadas
* **Java 17** 
* **Spring Boot 3.x** 
* **MySQL 8.0** 
* **Lombok**
* **SpringDoc OpenAPI (Swagger UI)**
* **Maven**


## 1. Instalación y Configuración de Base de Datos

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/Ivangit123/InterviewBabel.git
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

## 2. Ejecución del Proyecto

Puedes iniciar la aplicación desde la terminal con Maven:

```bash
mvn clean spring-boot:run
```
O compilando el `.jar` y ejecutándolo:
```bash
mvn clean package -DskipTests
java -jar target/InterviewBabel-0.0.1-SNAPSHOT.jar
```

Una vez iniciada, la aplicación estará disponible en: `http://localhost:8080/api/v1`

---

## 3. Documentación y Monitoreo

* **Swagger UI (Documentación interactiva):**  
  `http://localhost:8080/api/v1/swagger-ui/index.html`
* **Spring Boot Actuator (Health Check):**  
  `http://localhost:8080/api/v1/actuator/health`

---

## 4. Endpoints Principales y Pruebas

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| `GET` | `/api/v1/employees` | Obtiene todos los empleados |
| `GET` | `/api/v1/employees/{id}` | Obtiene un empleado por ID |
| `GET` | `/api/v1/employees/search?name={nombre}` | Busca empleados por coincidencia parcial de nombre |
| `POST` | `/api/v1/employees` | Registra uno o varios empleados (lista JSON) |
| `PUT` | `/api/v1/employees/{id}` | Actualiza los datos de un empleado existente |
| `DELETE` | `/api/v1/employees/{id}` | Elimina un empleado por ID |


## 5. Logs y Trazabilidad
* Los logs se escriben en consola y en el archivo `logs/interview-babel.log`.
