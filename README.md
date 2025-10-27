# Health Appointment Booking System

A full-stack web application for booking health appointments with doctors. Built with Spring Boot backend and Angular frontend.

## 🚀 Features

### Patient Features
- **User Registration & Login** - Secure authentication with JWT tokens
- **Browse Doctors** - View available doctors with their specializations
- **Book Appointments** - Schedule appointments with preferred doctors
- **View Appointments** - Track all your upcoming and past appointments
- **Cancel Appointments** - Cancel scheduled appointments if needed

### Doctor Features
- **Doctor Profile Management** - Update specialization, fees, and availability
- **Schedule Management** - Set available days and time slots
- **View Appointments** - See all patient appointments

### System Features
- **Email Notifications** - Automated confirmation emails
- **SMS Notifications** - SMS alerts using Twilio (optional)
- **Real-time Updates** - Appointment status tracking
- **Responsive Design** - Works on desktop and mobile devices

## 🛠️ Technology Stack

### Backend
- **Spring Boot 3.1.5** - Java framework
- **PostgreSQL** - Database
- **Hibernate/JPA** - ORM
- **Spring Security** - Authentication & Authorization
- **JWT** - Token-based authentication
- **JavaMailSender** - Email notifications
- **Twilio SDK** - SMS notifications

### Frontend
- **Angular 16** - Frontend framework
- **TypeScript** - Programming language
- **RxJS** - Reactive programming
- **Angular Router** - Navigation
- **Angular Forms** - Form handling
- **CSS3** - Styling with gradients and animations

## 📋 Prerequisites

Before running this application, make sure you have:

- **Java 17** or higher
- **Node.js 16** or higher
- **npm** (comes with Node.js)
- **PostgreSQL 12** or higher
- **Maven 3.6** or higher (for backend)
- **Angular CLI** (install with `npm install -g @angular/cli`)

## 🔧 Installation & Setup

### 1. Database Setup

Create a PostgreSQL database:

```sql
CREATE DATABASE health_booking_db;
```

The application will automatically create tables on first run using Hibernate DDL auto-update.

### 2. Backend Setup

Navigate to the backend directory:

```bash
cd backend
```

Update `src/main/resources/application.properties` with your configurations:

```properties
# Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/health_booking_db
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD

# Email Configuration (Gmail example)
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password

# Twilio SMS Configuration (Optional)
twilio.account.sid=your-account-sid
twilio.auth.token=your-auth-token
twilio.phone.number=your-twilio-phone-number
```

Install dependencies and run the backend:

```bash
mvn clean install
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### 3. Frontend Setup

Navigate to the frontend directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Run the Angular development server:

```bash
npm start
# or
ng serve
```

The frontend will start on `http://localhost:4200`

## 📱 Usage

### For Patients

1. **Register** - Create an account by visiting `/register`
   - Enter your details
   - Select "Patient" as role
   - Submit the form

2. **Login** - Access your account at `/login`
   - Use your email and password
   - You'll be redirected to the dashboard

3. **Browse Doctors** - Navigate to "Doctors" section
   - View available doctors
   - See their specializations, fees, and availability

4. **Book Appointment** - Click "Book Appointment" on a doctor's card
   - Select date and time
   - Enter reason for visit
   - Confirm booking

5. **Manage Appointments** - Go to "My Appointments"
   - View all appointments
   - Cancel if needed

### For Doctors

1. **Register** - Create account selecting "Doctor" as role

2. **Update Profile** - Set your:
   - Specialization
   - Qualifications
   - Experience
   - Consultation fee
   - Available days and hours

3. **View Appointments** - Check patient appointments in your dashboard

## 🏗️ Project Structure

```
collage/
├── backend/
│   ├── src/main/java/com/healthbooking/
│   │   ├── model/              # Entity classes
│   │   ├── repository/         # JPA repositories
│   │   ├── service/            # Business logic
│   │   ├── controller/         # REST controllers
│   │   ├── security/           # JWT & security config
│   │   ├── dto/                # Data transfer objects
│   │   └── config/             # Configuration classes
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
│
└── frontend/
    ├── src/app/
    │   ├── components/         # Angular components
    │   ├── services/           # HTTP services
    │   ├── models/             # TypeScript interfaces
    │   └── app.module.ts
    ├── src/styles.css          # Global styles
    ├── package.json
    └── angular.json
```

## 🔐 API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - User login

### Doctors
- `GET /api/doctors/list` - Get all doctors (public)
- `GET /api/doctors/available` - Get available doctors
- `GET /api/doctors/{id}` - Get doctor by ID
- `PUT /api/doctors/{id}` - Update doctor profile

### Appointments
- `POST /api/appointments` - Create appointment
- `GET /api/appointments/patient/{patientId}` - Get patient appointments
- `GET /api/appointments/doctor/{doctorId}` - Get doctor appointments
- `PUT /api/appointments/{id}/status` - Update appointment status
- `DELETE /api/appointments/{id}` - Cancel appointment

## 🎨 Key Features Explained

### JWT Authentication
- Secure token-based authentication
- Tokens stored in localStorage
- Automatic token inclusion in API requests
- Role-based access control

### Email Notifications
The system sends automatic emails for:
- Appointment confirmations
- Status updates
- Cancellations

Configure Gmail SMTP in `application.properties`:
- Enable 2-factor authentication
- Generate an App Password
- Use the App Password in configuration

### SMS Notifications (Optional)
- Integrated with Twilio for SMS
- Sends appointment reminders
- Configurable in `application.properties`

### Responsive Design
- Mobile-first approach
- Gradient backgrounds
- Modern card-based layout
- Smooth animations and transitions

## 🐛 Troubleshooting

### Backend Issues

**Database Connection Error:**
- Check PostgreSQL is running
- Verify database credentials in `application.properties`
- Ensure database `health_booking_db` exists

**Port Already in Use:**
```properties
# Change port in application.properties
server.port=8081
```

### Frontend Issues

**Module Not Found:**
```bash
# Clear node_modules and reinstall
rm -rf node_modules package-lock.json
npm install
```

**CORS Errors:**
- Ensure backend CORS configuration matches frontend URL
- Default: `http://localhost:4200`

## 📧 Email Configuration

### Gmail Setup:
1. Enable 2-Step Verification
2. Generate App Password:
   - Go to Google Account → Security
   - Select "App passwords"
   - Generate password for "Mail"
3. Use generated password in `application.properties`

## 📱 SMS Configuration (Optional)

1. Sign up at [Twilio](https://www.twilio.com/)
2. Get your Account SID and Auth Token
3. Get a Twilio phone number
4. Update `application.properties` with your credentials

## 🚀 Deployment

### Backend Deployment
```bash
# Build JAR file
mvn clean package

# Run JAR
java -jar target/appointment-system-1.0.0.jar
```

### Frontend Deployment
```bash
# Build for production
ng build --configuration production

# Deploy dist folder to hosting service
```

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is created for educational purposes.

## 👥 Support

For issues or questions:
- Create an issue in the repository
- Contact the development team

## 🎓 Learning Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Angular Documentation](https://angular.io/docs)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [JWT Introduction](https://jwt.io/introduction)

---

**Note:** Remember to never commit sensitive information like database passwords, API keys, or JWT secrets to version control. Use environment variables in production.
