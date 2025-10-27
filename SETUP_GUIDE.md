# Quick Setup Guide

## Step-by-Step Instructions for Running the Application

### Step 1: Install Prerequisites

#### Java Development Kit (JDK) 17+
- Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://adoptium.net/)
- Verify installation: `java -version`

#### Node.js 16+ and npm
- Download from [nodejs.org](https://nodejs.org/)
- Verify installation: `node -v` and `npm -v`

#### PostgreSQL 12+
- Download from [postgresql.org](https://www.postgresql.org/download/)
- Verify installation: `psql --version`

#### Maven
- Download from [maven.apache.org](https://maven.apache.org/download.cgi)
- Verify installation: `mvn -v`

#### Angular CLI
```bash
npm install -g @angular/cli
ng version
```

### Step 2: Database Setup

1. **Start PostgreSQL Service**
   - Windows: Use Services app or pgAdmin
   - Mac: `brew services start postgresql`
   - Linux: `sudo systemctl start postgresql`

2. **Create Database**
   ```bash
   # Login to PostgreSQL
   psql -U postgres

   # Create database
   CREATE DATABASE health_booking_db;

   # Exit
   \q
   ```

### Step 3: Configure Backend

1. **Navigate to backend directory**
   ```bash
   cd backend
   ```

2. **Edit Configuration File**
   - Open `src/main/resources/application.properties`
   - Update these settings:

   ```properties
   # Database Settings (REQUIRED)
   spring.datasource.url=jdbc:postgresql://localhost:5432/health_booking_db
   spring.datasource.username=postgres
   spring.datasource.password=YOUR_DB_PASSWORD

   # Email Settings (OPTIONAL - for notifications)
   spring.mail.username=your-email@gmail.com
   spring.mail.password=your-app-password

   # SMS Settings (OPTIONAL - leave default if not using)
   twilio.account.sid=your-account-sid
   twilio.auth.token=your-auth-token
   twilio.phone.number=your-twilio-phone-number
   ```

3. **Install and Run Backend**
   ```bash
   # Install dependencies
   mvn clean install

   # Run application
   mvn spring-boot:run
   ```

   You should see: `Started AppointmentSystemApplication in X seconds`
   Backend is now running on: `http://localhost:8080`

### Step 4: Configure and Run Frontend

1. **Open a NEW terminal** (keep backend running)

2. **Navigate to frontend directory**
   ```bash
   cd frontend
   ```

3. **Install Dependencies**
   ```bash
   npm install
   ```

4. **Run Frontend**
   ```bash
   npm start
   # or
   ng serve
   ```

   Frontend is now running on: `http://localhost:4200`

### Step 5: Access the Application

1. **Open your browser** and go to: `http://localhost:4200`

2. **Register a new account**
   - Click "Register here"
   - Fill in the form
   - Select role: Patient or Doctor
   - Submit

3. **Login**
   - Use your registered email and password
   - Click Login

4. **Explore Features**
   - **As Patient**: Browse doctors, book appointments
   - **As Doctor**: Update profile, view appointments

## Common Issues and Solutions

### Issue: Backend won't start - Port 8080 already in use
**Solution:**
```properties
# Change port in application.properties
server.port=8081
```
Then update frontend API URL in services.

### Issue: Database connection error
**Solution:**
1. Check PostgreSQL is running
2. Verify database exists: `psql -U postgres -l`
3. Check username/password in application.properties

### Issue: Frontend can't connect to backend (CORS error)
**Solution:**
- Ensure backend is running on port 8080
- Check SecurityConfig.java has correct CORS origins
- Default is http://localhost:4200

### Issue: npm install fails
**Solution:**
```bash
# Clear cache and retry
npm cache clean --force
rm -rf node_modules package-lock.json
npm install
```

### Issue: Module not found errors in Angular
**Solution:**
```bash
# Reinstall Angular dependencies
cd frontend
npm install
```

## Testing the Application

### Test User Credentials (After Registration)
Create test accounts:
- **Patient**: patient@test.com / Password123
- **Doctor**: doctor@test.com / Password123

### Test Workflow
1. Register as Doctor
2. Login as Doctor
3. Update doctor profile with specialization
4. Logout
5. Register as Patient
6. Login as Patient
7. Browse doctors
8. Book an appointment
9. View appointments

## Optional: Email Setup (Gmail)

To enable email notifications:

1. **Enable 2-Step Verification** in your Google Account

2. **Generate App Password**
   - Go to: https://myaccount.google.com/security
   - Click "2-Step Verification"
   - Scroll to "App passwords"
   - Select "Mail" and generate
   - Copy the 16-character password

3. **Update application.properties**
   ```properties
   spring.mail.username=your-email@gmail.com
   spring.mail.password=xxxx-xxxx-xxxx-xxxx  # App password
   ```

## Development Tips

### Hot Reload
- **Backend**: Spring Boot DevTools enabled (auto-restart on file changes)
- **Frontend**: Angular CLI watches files automatically

### View Logs
- **Backend**: Console output from `mvn spring-boot:run`
- **Frontend**: Browser console (F12 → Console tab)

### Database Management
- Use **pgAdmin** for GUI
- Or use **psql** command line
- Or use **DBeaver** / **DataGrip**

### API Testing
Use tools like:
- **Postman**: Import REST endpoints
- **curl**: Command-line testing
- **Browser DevTools**: Network tab

## Next Steps

1. **Customize the UI**: Modify CSS files in `frontend/src/app/components/`
2. **Add Features**: Extend models, services, and components
3. **Deploy**: Follow deployment guide in main README
4. **Secure**: Use environment variables for production

---

**Need Help?**
- Check the main README.md for detailed documentation
- Review error messages in console
- Ensure all prerequisites are installed
- Verify all services are running
