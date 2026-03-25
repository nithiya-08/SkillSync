# SkillBridge Backend - Quick Start Guide

## 5-Minute Setup

### Prerequisites
- Java 11+
- MySQL 8.0+
- Maven 3.6+

### Step 1: Setup MySQL Database (2 minutes)
```bash
# Open MySQL and run:
mysql -u root -p < database/schema.sql
```

### Step 2: Configure Backend (1 minute)
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.password=your_mysql_password
```

### Step 3: Build & Run (2 minutes)
```bash
mvn clean install -DskipTests
mvn spring-boot:run
```

The API will be available at: `http://localhost:8080`

## Frontend Connection Check

Add this to your browser console to test connectivity:
```javascript
fetch('http://localhost:8080/api/skills/health')
  .then(res => res.json())
  .then(data => console.log('✓ Backend connected:', data))
  .catch(err => console.error('✗ Backend error:', err));
```

Expected response:
```json
{
  "success": true,
  "message": "Skill Test API is running",
  "data": "OK"
}
```

## Key Endpoints

| Method | Endpoint | Purpose |
|--------|----------|---------|
| GET | `/api/skills/health` | Connection test |
| GET | `/api/skills/test-status/{passportId}` | Get current test status |
| POST | `/api/skills/test/start` | Initialize new test |
| POST | `/api/skills/test/submit` | Submit completed test |
| GET | `/api/skills/test-history/{passportId}` | Get test history |

## Database Credentials
- **Host**: localhost
- **Port**: 3306
- **Database**: skillbridge
- **Username**: root
- **Password**: your_mysql_password (change this)

## Verify Installation

### Test 1: Check API Health
```bash
curl http://localhost:8080/api/skills/health
```

### Test 2: Get Test Status
```bash
curl "http://localhost:8080/api/skills/test-status/SKILL-100?skill=Plumbing"
```

### Test 3: Start a Test
```bash
curl -X POST http://localhost:8080/api/skills/test/start \
  -H "Content-Type: application/json" \
  -d '{"passportId":"SKILL-100","skill":"Plumbing","timestamp":"2024-01-15T10:30:00"}'
```

## Common Issues & Solutions

**Issue**: Connection refused on port 8080
- **Solution**: Ensure port 8080 is available or change `server.port` in application.properties

**Issue**: Database connection error
- **Solution**: Verify MySQL is running and schema.sql was executed

**Issue**: 404 errors on API calls
- **Solution**: Check endpoint URLs match exactly (case-sensitive)

## File Structure Created
```
SkillBridge-Backend/
├── src/main/java/com/skillbridge/
│   ├── SkillBridgeBackendApplication.java
│   ├── controller/SkillTestController.java
│   ├── service/SkillTestService.java
│   ├── repository/SkillTestRepository.java
│   ├── model/SkillTest.java
│   └── dto/{ApiResponse, StartTestRequest, TestStatusResponse}.java
├── src/main/resources/
│   └── application.properties
├── database/
│   └── schema.sql
├── pom.xml
└── README.md
```

## Response Format

All API responses follow this standard format:
```json
{
  "success": true/false,
  "message": "Human-readable message",
  "data": {...},
  "statusCode": 200/400/500
}
```

## What's Next?

1. ✅ Backend running on port 8080
2. ✅ Database created with test tables
3. Next: Connect frontend (`worker-dashboard.html`) to backend
4. The frontend already has JavaScript functions ready:
   - `goToSkillTest()` - Navigate to test page
   - `loadTestStatus()` - Fetch test status from backend
   - `startSkillTest()` - Initialize new test attempt
   - `viewTestHistory()` - View all test attempts

For detailed documentation, see: [README.md](README.md)

---

**Backend Status**: ✓ Ready to Connect
**Last Updated**: January 2024
