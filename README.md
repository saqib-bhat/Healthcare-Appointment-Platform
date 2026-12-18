# 🏥 Healthcare Appointment Platform

A full-stack web application for managing a clinic or hospital: doctors, patients, appointments and medical records, with an admin dashboard. Built with **Spring Boot 3**, **Spring Data JPA**, **Spring Security** and **MySQL**, with a plain HTML/CSS/JavaScript front end.

---

## ✨ Features

- **Authentication** – email and password login with BCrypt-hashed passwords
- **Role-based users** – `ADMIN`, `DOCTOR` and `PATIENT` roles
- **Doctor management** – add and list doctors with their specialization and phone number
- **Patient management** – register and list patients with their age, gender and phone number
- **Appointment booking** – book appointments for future dates only, view them by doctor or patient, and cancel them
- **Medical records** – store a diagnosis and prescription for each patient
- **Admin dashboard** – totals for doctors, patients, appointments (booked and cancelled) and medical records
- **Input validation** – Jakarta Bean Validation on all request DTOs (email format, 10-digit phone numbers, age 1–120, and more)
- **Global exception handling** – consistent JSON error responses
- **Design patterns** – Builder (`User`), Factory (`UserFactory`) and Singleton (`AppointmentStatusManager`)

---

## 🛠️ Tech Stack

| Layer      | Technology                                         |
|------------|----------------------------------------------------|
| Language   | Java 17                                            |
| Framework  | Spring Boot 3.3.0 (Web, Data JPA, Security, Validation, Thymeleaf) |
| Database   | MySQL 8 (Hibernate ORM)                            |
| Frontend   | HTML5, CSS3, Vanilla JavaScript (Fetch API)        |
| Build tool | Maven                                              |
| Utilities  | Lombok, Spring DevTools                            |

---

## 📁 Project Structure

```
src/main/
├── java/com/healthcare/
│   ├── HealthcareAppointmentApplication.java   # Entry point
│   ├── config/          # Security, password encoder, admin seeding
│   ├── controller/      # REST controllers
│   ├── dto/             # Request/response objects with validation
│   ├── entity/          # JPA entities (User, Doctor, Patient, Appointment, MedicalRecord)
│   ├── exception/       # Global exception handler & custom exceptions
│   ├── pattern/
│   │   ├── factory/     # UserFactory
│   │   └── singleton/   # AppointmentStatusManager
│   ├── repository/      # Spring Data JPA repositories
│   ├── service/         # Service interfaces
│   │   └── impl/        # Service implementations
│   └── util/            # Date helpers
└── resources/
    ├── application.properties
    ├── static/          # Frontend pages (index, login, doctors, patients, appointments, medical-records)
    │   └── js/          # Page scripts
    └── templates/       # Thymeleaf templates
```

---

## 🗄️ Data Model

```
User (id, fullName, email, password, role)
 ├── 1:1 ── Doctor  (doctorId, specialization, phoneNumber)
 └── 1:1 ── Patient (patientId, age, gender, phoneNumber)

Doctor  1 ── * Appointment * ── 1 Patient
Appointment (appointmentId, appointmentDateTime, status: BOOKED | CANCELLED | COMPLETED)

Patient 1 ── * MedicalRecord (recordId, diagnosis, prescription, recordDate)
```

Tables are created automatically by Hibernate (`ddl-auto=update`).

---

## 🚀 Getting Started

### Prerequisites

- JDK 17+
- Maven 3.8+
- MySQL 8 running on `localhost:3306`

### 1. Clone the repository

```bash
git clone https://github.com/saqib-bhat/Healthcare-Appointment-Platform.git
cd Healthcare-Appointment-Platform
```

### 2. Configure the database

Edit `src/main/resources/application.properties` and set your own MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/healthcare_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=YOUR_DB_USER
spring.datasource.password=YOUR_DB_PASSWORD
```

The `healthcare_db` database is created automatically if it does not exist.

### 3. Run the application

```bash
mvn spring-boot:run
```

Or build a JAR and run it:

```bash
mvn clean package
java -jar target/healthcare-appointment-system-1.0.0.jar
```

### 4. Open in the browser

```
http://localhost:8080
```

---

## 🔑 Default Credentials

| Role    | Email                  | Password     |
|---------|------------------------|--------------|
| Admin   | `admin@hospital.com`   | `admin123`   |
| Doctor  | *email used when the doctor was created*  | `doctor123`  |
| Patient | *email used when the patient was registered* | `patient123` |

> Doctors and patients get a default password when they are created. Change these before any real use.

---

## 📡 API Reference

Base URL: `http://localhost:8080/api`

### Auth
| Method | Endpoint       | Description         |
|--------|----------------|---------------------|
| POST   | `/auth/login`  | Log in with email and password |

### Doctors
| Method | Endpoint         | Description        |
|--------|------------------|--------------------|
| POST   | `/doctors`       | Add a doctor       |
| GET    | `/doctors`       | List all doctors   |
| GET    | `/doctors/{id}`  | Get a doctor by ID |

### Patients
| Method | Endpoint          | Description          |
|--------|-------------------|----------------------|
| POST   | `/patients`       | Register a patient   |
| GET    | `/patients`       | List all patients    |
| GET    | `/patients/{id}`  | Get a patient by ID  |

### Appointments
| Method | Endpoint                           | Description                     |
|--------|------------------------------------|---------------------------------|
| POST   | `/appointments`                    | Book an appointment             |
| GET    | `/appointments`                    | List all appointments           |
| GET    | `/appointments/{id}`               | Get an appointment by ID        |
| GET    | `/appointments/doctor/{doctorId}`  | Appointments for a doctor       |
| GET    | `/appointments/patient/{patientId}`| Appointments for a patient      |
| PUT    | `/appointments/cancel/{id}`        | Cancel an appointment           |

### Medical Records
| Method | Endpoint                               | Description                  |
|--------|----------------------------------------|------------------------------|
| POST   | `/medical-records`                     | Add a medical record         |
| GET    | `/medical-records`                     | List all records             |
| GET    | `/medical-records/{id}`                | Get a record by ID           |
| GET    | `/medical-records/patient/{patientId}` | Records for a patient        |

### Admin
| Method | Endpoint           | Description           |
|--------|--------------------|-----------------------|
| GET    | `/admin/dashboard` | Dashboard statistics  |

### Example requests

**Login**
```json
POST /api/auth/login
{
  "email": "admin@hospital.com",
  "password": "admin123"
}
```

**Add a doctor**
```json
POST /api/doctors
{
  "fullName": "Dr. Aisha Khan",
  "email": "aisha.khan@hospital.com",
  "specialization": "Cardiology",
  "phoneNumber": "9876543210"
}
```

**Register a patient**
```json
POST /api/patients
{
  "fullName": "Rahul Sharma",
  "email": "rahul@example.com",
  "age": 34,
  "gender": "Male",
  "phoneNumber": "9123456780"
}
```

**Book an appointment**
```json
POST /api/appointments
{
  "doctorId": 1,
  "patientId": 1,
  "appointmentDateTime": "2027-01-15T10:30:00"
}
```

**Add a medical record**
```json
POST /api/medical-records
{
  "patientId": 1,
  "diagnosis": "Seasonal flu",
  "prescription": "Paracetamol 500mg twice daily for 3 days"
}
```

---

## 🖥️ Frontend Pages

| Page                    | Purpose                           |
|-------------------------|-----------------------------------|
| `/login.html`           | User login                        |
| `/index.html`           | Dashboard                         |
| `/doctors.html`         | Manage doctors                    |
| `/patients.html`        | Manage patients                   |
| `/appointments.html`    | Book and cancel appointments      |
| `/medical-records.html` | View and add medical records      |

---

## 🧩 Design Patterns Used

- **Builder** – `User.UserBuilder` builds `User` objects step by step.
- **Factory** – `UserFactory` creates users with the correct role (`ADMIN`, `DOCTOR`, `PATIENT`).
- **Singleton** – `AppointmentStatusManager` is the single source of appointment status values (`BOOKED`, `CANCELLED`, `COMPLETED`).
- **Layered architecture** – Controller → Service → Repository, with DTOs separating the API from the entities.

---

## ⚠️ Known Limitations / Roadmap

- [ ] **Role-based authorization is disabled.** `SecurityConfig` currently allows all requests (`permitAll`). The role rules are written but commented out.
- [ ] **No session or token after login.** Login returns the user's role and email but does not issue a JWT or session.
- [ ] **Admin seeding bug.** In `AdminInitializer`, the check `findByEmail(...).isPresent()` should be `isEmpty()`. As written, the default admin is never created on a fresh database.
- [ ] **No double-booking check.** A doctor can be booked twice for the same time slot.
- [ ] **Database credentials are hard-coded** in `application.properties`. Move them to environment variables.
- [ ] **Default passwords.** Add password change and reset.
- [ ] Add unit and integration tests.
- [ ] Add Swagger / OpenAPI documentation.
- [ ] Add Docker support.

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/my-feature`
3. Commit your changes: `git commit -m "Add my feature"`
4. Push the branch: `git push origin feature/my-feature`
5. Open a Pull Request

---

## 👤 Author

**Saqib Bhat** – [@saqib-bhat](https://github.com/saqib-bhat)

---

## 📄 License

This project does not include a license file yet. Add one (for example MIT) if you want others to use it.
