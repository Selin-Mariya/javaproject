# Job Posting Platform

A full-stack web application for job posting and job searching, built with React frontend and Spring Boot backend.

## 🛠 Tech Stack

**Backend:**
- Java 17
- Spring Boot 3.2.0
- Spring Security with JWT
- Spring Data JPA
- MySQL Database

**Frontend:**
- React 18
- React Router
- Axios for API calls
- Tailwind CSS for styling

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher
- Node.js 16 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

### Backend Setup

1. **Database Setup:**
   ```sql
   CREATE DATABASE job_platform;
   ```

2. **Update Database Configuration:**
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Run the Backend:**
   ```bash
   mvn spring-boot:run
   ```
   The backend will start on `http://localhost:8080`

### Frontend Setup

1. **Navigate to frontend directory:**
   ```bash
   cd frontend
   ```

2. **Install dependencies:**
   ```bash
   npm install
   ```

3. **Start the development server:**
   ```bash
   npm start
   ```
   The frontend will start on `http://localhost:3000`

## 📋 Features

### For Employers:
- Register and login as an employer
- Post new job listings with title, description, pay, location, and category
- View and manage all posted jobs
- See which jobs have been taken by employees

### For Employees:
- Register and login as an employee
- Browse all available job postings
- View detailed job information
- Take/apply for jobs
- View assigned jobs in dashboard

### General Features:
- JWT-based authentication
- Responsive design with Tailwind CSS
- RESTful API with proper error handling
- CORS enabled for frontend-backend communication

## 🔧 API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login user

### Jobs
- `GET /api/jobs` - Get all open jobs
- `GET /api/jobs/{id}` - Get job by ID
- `POST /api/jobs` - Create new job (employer only)
- `PUT /api/jobs/{id}/assign` - Assign job to employee
- `GET /api/jobs/user/{userId}` - Get user's jobs

## 🗄️ Database Schema

### Users Table
- `id` (Primary Key)
- `name` (VARCHAR)
- `email` (VARCHAR, Unique)
- `password` (VARCHAR, Encrypted)
- `role` (ENUM: EMPLOYER, EMPLOYEE)

### Jobs Table
- `id` (Primary Key)
- `title` (VARCHAR)
- `description` (TEXT)
- `pay` (DECIMAL)
- `location` (VARCHAR)
- `category` (VARCHAR, Optional)
- `status` (ENUM: OPEN, TAKEN, COMPLETED)
- `employer_id` (Foreign Key)
- `employee_id` (Foreign Key, Optional)
- `created_at` (TIMESTAMP)
- `updated_at` (TIMESTAMP)

### Applications Table
- `id` (Primary Key)
- `job_id` (Foreign Key)
- `employee_id` (Foreign Key)
- `status` (ENUM: PENDING, ACCEPTED, REJECTED)
- `applied_at` (TIMESTAMP)

## 🔐 Security Features

- JWT token-based authentication
- Password encryption using BCrypt
- CORS configuration for cross-origin requests
- Role-based access control
- Input validation on both frontend and backend

## 🎨 UI/UX Features

- Modern, responsive design
- Clean and intuitive interface
- Loading states and error handling
- Mobile-friendly layout
- Professional color scheme

## 📱 Pages

1. **Home** - Landing page with features overview
2. **Jobs** - Browse all available jobs
3. **Job Details** - View detailed job information and apply
4. **Login** - User authentication
5. **Register** - User registration with role selection
6. **Dashboard** - User-specific dashboard (different for employers/employees)

## 🚀 Deployment

### Backend Deployment
1. Build the JAR file: `mvn clean package`
2. Run: `java -jar target/job-posting-platform-0.0.1-SNAPSHOT.jar`

### Frontend Deployment
1. Build for production: `npm run build`
2. Deploy the `build` folder to your web server

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License.

## 🆘 Support

If you encounter any issues or have questions, please create an issue in the repository.
