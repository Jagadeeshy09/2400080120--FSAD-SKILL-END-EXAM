# Demo Backend - Spring Boot + Hibernate + MySQL

## Project Structure

```
demo/
├── pom.xml
└── src/
    └── main/
        ├── java/com/example/demo/
        │   ├── DemoApplication.java          ← Main entry point
        │   ├── controller/
        │   │   └── RecordController.java     ← REST API endpoints
        │   ├── model/
        │   │   └── Record.java               ← Entity (id, name, status, date)
        │   ├── repository/
        │   │   └── RecordRepository.java     ← DB access layer
        │   └── service/
        │       └── RecordService.java        ← Business logic
        └── resources/
            ├── application.properties        ← DB config
            └── init.sql                      ← MySQL setup script
```

---

## Setup Steps

### 1. Setup MySQL Database
Open MySQL Workbench or terminal and run:
```sql
CREATE DATABASE demo_db;
```

### 2. Configure Database Credentials
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=your_password_here
```

### 3. Run the Project
```bash
mvn spring-boot:run
```
OR open in IntelliJ IDEA and click the Run button.

---

## API Endpoints

| Method | URL                          | Description         |
|--------|------------------------------|---------------------|
| GET    | /api/records                 | Get all records     |
| GET    | /api/records/{id}            | Get record by ID    |
| POST   | /api/records                 | Create new record   |
| PUT    | /api/records/{id}            | Update a record     |
| DELETE | /api/records/{id}            | Delete a record     |

---

## Example POST Request Body

```json
{
  "name": "John Doe",
  "status": "Active",
  "date": "2024-05-15"
}
```

Test using Postman or any REST client at: `http://localhost:8080/api/records`
