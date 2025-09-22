# Pro.Aim Website Setup Guide

This guide will help you set up and run the complete Pro.Aim website with React frontend and Spring Boot backend.

## Prerequisites

Before you begin, ensure you have the following installed:

- **Java 17 or higher** - Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://adoptium.net/)
- **Maven 3.6+** - Download from [Maven](https://maven.apache.org/download.cgi)
- **Node.js 16+** - Download from [Node.js](https://nodejs.org/)
- **MySQL 8.0+** - Download from [MySQL](https://dev.mysql.com/downloads/mysql/)

## Project Structure

```
pro.aim/
├── backend/                 # Spring Boot application
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/proaim/
│   │   │   │   ├── entity/         # JPA entities
│   │   │   │   ├── repository/     # Data repositories
│   │   │   │   ├── service/        # Business logic
│   │   │   │   ├── controller/     # REST controllers
│   │   │   │   ├── security/       # Security configuration
│   │   │   │   └── dto/            # Data transfer objects
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   └── pom.xml
├── frontend/                # React application
│   ├── src/
│   │   ├── components/      # React components
│   │   ├── contexts/        # React contexts
│   │   └── App.tsx
│   ├── public/
│   ├── package.json
│   └── tailwind.config.js
├── docs/                    # Documentation
└── README.md
```

## Backend Setup

### 1. Database Configuration

1. Start MySQL service
2. Create a new database:
   ```sql
   CREATE DATABASE proaim_db;
   CREATE USER 'proaim_user'@'localhost' IDENTIFIED BY 'your_password';
   GRANT ALL PRIVILEGES ON proaim_db.* TO 'proaim_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

3. Update `backend/src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=proaim_user
   spring.datasource.password=your_password
   ```

### 2. Run Spring Boot Application

1. Navigate to backend directory:
   ```bash
   cd backend
   ```

2. Clean and compile:
   ```bash
   mvn clean compile
   ```

3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The backend will be available at `http://localhost:8080`

### 3. Verify Backend

Test the API endpoints:
```bash
# Health check
curl http://localhost:8080/api/test/public

# Register a user
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "email": "admin@proaim.com",
    "password": "admin123",
    "firstName": "Admin",
    "lastName": "User"
  }'

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123"
  }'
```

## Frontend Setup

### 1. Install Dependencies

1. Navigate to frontend directory:
   ```bash
   cd frontend
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

### 2. Run Development Server

```bash
npm start
```

The frontend will be available at `http://localhost:3000`

### 3. Build for Production

```bash
npm run build
```

## Features

### Authentication & Authorization
- User registration and login
- JWT token-based authentication
- Role-based access control (USER, ADMIN, MODERATOR)
- Protected routes

### Dashboard
- Statistics cards (users, revenue, growth)
- Interactive charts using Chart.js
- Recent activity feed
- Responsive design

### User Management
- User profile editing
- Admin user management
- Role assignment
- Search and filtering
- Pagination

### Security Features
- Password encryption with BCrypt
- CORS configuration
- Input validation
- Error handling

## API Endpoints

### Public Endpoints
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User authentication

### Protected Endpoints
- `GET /api/dashboard` - Dashboard data
- `GET /api/users` - Get all users (ADMIN only)
- `GET /api/users/{id}` - Get user by ID
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user (ADMIN only)

## Development

### Backend Development
- The application uses Spring Boot 3.x with Java 17
- JPA/Hibernate for database operations
- Spring Security for authentication and authorization
- JWT for stateless authentication

### Frontend Development
- React 18 with TypeScript
- Tailwind CSS for styling
- React Router for navigation
- Axios for HTTP requests
- Chart.js for data visualization

### Database Schema
The application automatically creates the database schema using Hibernate's `hibernate.ddl-auto=update`.

## Troubleshooting

### Common Issues

1. **Port already in use**
   - Change port in `application.properties`
   - Kill process using the port

2. **Database connection failed**
   - Verify MySQL is running
   - Check credentials in `application.properties`
   - Ensure database exists

3. **CORS errors**
   - Backend CORS is configured to allow all origins
   - Check if backend is running on correct port

4. **JWT token issues**
   - Verify JWT secret in `application.properties`
   - Check token expiration settings

### Logs
- Backend logs are displayed in the console
- Frontend errors are shown in browser console
- Check browser network tab for API calls

## Production Deployment

### Backend
1. Build JAR file: `mvn clean package`
2. Run: `java -jar target/website-backend-0.0.1-SNAPSHOT.jar`

### Frontend
1. Build: `npm run build`
2. Serve static files from a web server (nginx, Apache)
3. Configure reverse proxy to backend API

### Environment Variables
Set these environment variables in production:
- `SPRING_PROFILES_ACTIVE=prod`
- `JWT_SECRET=your_secure_secret`
- `DATABASE_URL=your_production_db_url`

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is licensed under the MIT License.
