# SkillBridge Backend - Spring Boot API

## Overview
SkillBridge Backend is a Spring Boot REST API that manages skill assessment testing, scoring, and worker qualification tracking integrated with a MySQL database.

## Project Structure
```
SkillBridge-Backend/
├── src/
│   ├── main/
│   │   ├── java/com/skillbridge/
│   │   │   ├── SkillBridgeBackendApplication.java  (Main entry point)
│   │   │   ├── controller/
│   │   │   │   └── SkillTestController.java         (REST endpoints)
│   │   │   ├── service/
│   │   │   │   └── SkillTestService.java            (Business logic)
│   │   │   ├── repository/
│   │   │   │   └── SkillTestRepository.java         (Database access)
│   │   │   ├── model/
│   │   │   │   └── SkillTest.java                   (Entity model)
│   │   │   └── dto/
│   │   │       ├── ApiResponse.java                 (Generic response wrapper)
│   │   │       ├── StartTestRequest.java            (Request DTO)
│   │   │       └── TestStatusResponse.java          (Response DTO)
│   │   └── resources/
│   │       └── application.properties               (Configuration)
│   └── test/                                        (Tests)
├── database/
│   └── schema.sql                                   (Database schema)
├── pom.xml                                          (Maven dependencies)
└── README.md                                        (This file)
```

## Prerequisites
- **Java JDK**: 11 or higher
- **MySQL**: 8.0 or higher
- **Maven**: 3.6 or higher
- **Spring Boot**: 2.7.14

## Installation & Setup

### Step 1: Clone/Download the Project
```bash
cd SkillBridge-Backend
```

### Step 2: Configure MySQL Database

1. **Create Database and Tables**
   ```bash
   mysql -u root -p < database/schema.sql
   ```
   
   Or manually in MySQL Workbench:
   - Execute the SQL commands from `database/schema.sql`
   - The database `skillbridge` will be created with all necessary tables

2. **Update Database Credentials** in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/skillbridge?useSSL=false&serverTimezone=UTC
   spring.datasource.username=root
   spring.datasource.password=your_mysql_password  # Change this to your MySQL password
   ```

### Step 3: Build the Project
```bash
mvn clean install
# or to skip tests:
mvn clean install -DskipTests
```

### Step 4: Run the Application
```bash
# Option 1: Using Maven
mvn spring-boot:run

# Option 2: Using JAR file
java -jar target/skillbridge-backend-1.0.0.jar
```

The application will start on `http://localhost:8080`

## API Endpoints

### 1. Get Test Status
- **Endpoint**: `GET /api/skills/test-status/{passportId}`
- **Query Parameters**:
  - `skill` (optional): Skill name, default: "Other"
- **Response**:
  ```json
  {
    "success": true,
    "message": "Test status retrieved successfully",
    "data": {
      "status": "Not Started",
      "lastAttempt": "Never",
      "score": "0/100",
      "attemptsRemaining": "3",
      "badgeLevel": "N/A",
      "canTakeTest": true
    }
  }
  ```

### 2. Start Test
- **Endpoint**: `POST /api/skills/test/start`
- **Request Body**:
  ```json
  {
    "passportId": "SKILL-100",
    "skill": "Plumbing",
    "timestamp": "2024-01-15T10:30:00"
  }
  ```
- **Response**:
  ```json
  {
    "success": true,
    "message": "Test started successfully",
    "data": {
      "id": 1,
      "passportId": "SKILL-100",
      "skill": "Plumbing",
      "status": "IN_PROGRESS",
      "startTime": "2024-01-15T10:31:00",
      "attemptsUsed": 1
    }
  }
  ```

### 3. Submit Test Results
- **Endpoint**: `POST /api/skills/test/submit`
- **Query Parameters**:
  - `passportId`: Worker's passport ID
  - `skill`: Skill being tested
  - `score`: Score achieved (out of totalQuestions)
  - `totalQuestions`: Total number of questions in test
- **Response**:
  ```json
  {
    "success": true,
    "message": "Test submitted successfully",
    "data": {
      "id": 1,
      "status": "PASSED",
      "score": 85,
      "badgeLevel": "INTERMEDIATE",
      "endTime": "2024-01-15T10:45:00"
    }
  }
  ```

### 4. Get Test History
- **Endpoint**: `GET /api/skills/test-history/{passportId}`
- **Response**:
  ```json
  {
    "success": true,
    "message": "Test history retrieved successfully",
    "data": [
      {
        "id": 1,
        "passportId": "SKILL-100",
        "skill": "Plumbing",
        "status": "PASSED",
        "score": 85,
        "badgeLevel": "INTERMEDIATE",
        "createdAt": "2024-01-15T10:30:00"
      }
    ]
  }
  ```

### 5. Health Check
- **Endpoint**: `GET /api/skills/health`
- **Response**:
  ```json
  {
    "success": true,
    "message": "Skill Test API is running",
    "data": "OK"
  }
  ```

## Database Tables

### skill_tests
Stores all skill test records with status, scores, and badge assignments.

**Columns:**
- `id`: Primary key
- `passport_id`: Worker's passport ID
- `skill`: Skill being tested
- `status`: NOT_STARTED, IN_PROGRESS, COMPLETED, PASSED, FAILED
- `score`: Score obtained
- `pass_score`: Passing score (default: 60)
- `badge_level`: BEGINNER, INTERMEDIATE, EXPERT
- `attempts_used`: Number of attempts made
- `max_attempts`: Maximum allowed attempts (default: 3)
- `start_time`, `end_time`: Test timing
- `created_at`, `updated_at`: Timestamps

### test_questions
Sample questions for skill assessments.

### test_answers
Stores detailed answers and time tracking per question.

### worker_badges
Tracks earned badges and certifications.

### test_statistics
Aggregated statistics for workers.

## Configuration Options

Edit `src/main/resources/application.properties`:

```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/skillbridge
spring.datasource.username=root
spring.datasource.password=password

# JPA
spring.jpa.hibernate.ddl-auto=update  # auto, create, create-drop, validate

# Test Configuration
app.test.max-attempts=3
app.test.pass-score=60
app.test.duration-minutes=30

# Logging
logging.level.root=INFO
logging.level.com.skillbridge=DEBUG
```

## Badge Scoring System

| Score Range | Badge Level |
|------------|-------------|
| 0-59%     | BEGINNER    |
| 60-84%    | INTERMEDIATE|
| 85-100%   | EXPERT      |

## CORS Configuration

The API allows requests from:
- `http://localhost:3000` (Development frontend)
- `http://localhost:5500` (Live Server)
- File protocol for local testing

## Error Handling

All endpoints return consistent error responses:
```json
{
  "success": false,
  "message": "Error description",
  "data": null,
  "statusCode": 400
}
```

**Common Error Codes:**
- `400` Bad Request (invalid parameters)
- `404` Not Found (resource doesn't exist)
- `500` Internal Server Error (database/server issues)

## Environment Variables (Optional)

Create a `.env` file in the project root:
```
DB_URL=jdbc:mysql://localhost:3306/skillbridge
DB_USERNAME=root
DB_PASSWORD=your_password
SERVER_PORT=8080
```

Update `application.properties` to use environment variables:
```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
server.port=${SERVER_PORT:8080}
```

## Testing the API

### Using cURL
```bash
# Get test status
curl -X GET "http://localhost:8080/api/skills/test-status/SKILL-100?skill=Plumbing"

# Start a test
curl -X POST "http://localhost:8080/api/skills/test/start" \
  -H "Content-Type: application/json" \
  -d '{
    "passportId": "SKILL-100",
    "skill": "Plumbing",
    "timestamp": "2024-01-15T10:30:00"
  }'

# Submit test results
curl -X POST "http://localhost:8080/api/skills/test/submit?passportId=SKILL-100&skill=Plumbing&score=85&totalQuestions=100"

# Check health
curl -X GET "http://localhost:8080/api/skills/health"
```

### Using Postman
1. Import the API endpoints into Postman
2. Set base URL: `http://localhost:8080`
3. Test each endpoint with provided sample requests

## Frontend Integration

The frontend (worker-dashboard.html) connects via:
```javascript
fetch('http://localhost:8080/api/skills/test-status/' + passportId)
  .then(response => response.json())
  .then(data => {
    // Handle response
  })
```

Ensure CORS headers are properly configured and window.location points to the correct backend URL.

## Troubleshooting

### MySQL Connection Error
```
Solution: Verify MySQL is running and credentials in application.properties are correct
mysql -u root -p
SHOW DATABASES;
USE skillbridge;
SHOW TABLES;
```

### Port 8080 Already in Use
```
# Find and kill process on port 8080
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Or change port in application.properties:
server.port=8081
```

### Maven Build Fails
```bash
# Clear cache and rebuild
mvn clean install -U
# or
mvn clean install -DskipTests
```

### Database Tables Not Created
```bash
# Manually run schema
mysql -u root -p skillbridge < database/schema.sql
```

## Development Notes

- **API Version**: 1.0.0
- **Framework**: Spring Boot 2.7.14
- **Java Version**: 11
- **Database**: MySQL 8.0
- **Package Manager**: Maven

## Future Enhancements

- [ ] JWT authentication and authorization
- [ ] Advanced test question bank management
- [ ] Real-time test progress tracking
- [ ] Analytics dashboard
- [ ] Email notifications for test results
- [ ] Mobile app API integration
- [ ] Test scheduling system
- [ ] Automatic badge certification

## Support

For issues or questions:
1. Check the troubleshooting section
2. Review Spring Boot logs: `logs/` directory
3. Check MySQL logs for database errors

## License

SkillBridge Backend is part of the SkillBridge project.

---

**Last Updated**: January 2024
**Backend Version**: 1.0.0
