# Pro.Aim Website

A modern, responsive website built with React frontend and Spring Boot backend.

## Features

- 🎨 Modern, responsive UI design
- 🔐 User authentication and authorization
- 📊 Dashboard with data visualization
- 🚀 RESTful API endpoints
- 🗄️ Database integration
- 📱 Mobile-first responsive design

## Project Structure

```
pro.aim/
├── frontend/          # React frontend application
├── backend/           # Spring Boot backend application
├── docs/             # Documentation
└── README.md         # This file
```

## Quick Start

### Prerequisites

- Node.js (v16 or higher)
- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+

### Backend Setup

1. Navigate to the backend directory:
   ```bash
   cd backend
   ```

2. Configure database in `src/main/resources/application.properties`

3. Run the Spring Boot application:
   ```bash
   mvn spring-boot:run
   ```

The backend will be available at `http://localhost:8080`

### Frontend Setup

1. Navigate to the frontend directory:
   ```bash
   cd frontend
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Start the development server:
   ```bash
   npm start
   ```

The frontend will be available at `http://localhost:3000`

## API Endpoints

- `POST /api/auth/login` - User login
- `POST /api/auth/register` - User registration
- `GET /api/dashboard` - Dashboard data
- `GET /api/users` - Get all users
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

## Technologies Used

### Frontend
- React 18
- TypeScript
- Tailwind CSS
- React Router
- Axios
- Chart.js

### Backend
- Spring Boot 3.x
- Spring Security
- Spring Data JPA
- MySQL
- JWT Authentication
- Maven

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License.
