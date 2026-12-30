# Java-Based Student Marks Management System

**Manage • Calculate • Evaluate**

A complete engineering college project: a modern blue/yellow Java-themed web app to
register students, enter marks for five subjects, auto-calculate total / percentage /
grade / pass-fail, generate a professional printable marksheet (PDF), and analyse
performance with pie, bar and doughnut charts — backed by a **Java Spring Boot REST
API + MySQL**, built with proper OOP design.

---

## Quick demo (frontend only — works instantly)

1. Open `index.html` in a browser (or serve this folder with any static server,
   e.g. VS Code Live Server).
2. Login with the demo account:
   - **Username:** `admin`
   - **Password:** `admin123`
3. Explore: Dashboard → Students → Add Student → Marks Entry → Result Report → Analytics.
4. 10 sample students are pre-loaded. All data is saved in the browser
   (`localStorage`) in this standalone demo mode, so your changes persist between refreshes.

> **Print / Download PDF:** open *Result Report*, select a student, click
> **Download PDF** or **Print Marksheet**, then choose **“Save as PDF”** in the
> print dialog. Only the marksheet is printed (print CSS).

---

## Full-stack run (Spring Boot + MySQL)

### Prerequisites
- JDK 21, Maven 3.9+, MySQL 8 (or MariaDB)

### 1. Create the database
Either run the script manually, or let Spring Boot create the tables:

```sql
-- in MySQL Workbench / CLI:
source database/schema.sql
```

### 2. Configure credentials
Edit `backend/src/main/resources/application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### 3. Start the backend

```bash
cd backend
mvn spring-boot:run
```

The API starts on **http://localhost:8080**. On first run, `DataLoader` creates the
demo admin (`admin123`) and sample students automatically.

### 4. Connect the frontend
The demo frontend stores data in `localStorage` so it runs anywhere without a server.
To use the real backend, replace the persistence functions with `fetch()` calls to:

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/auth/login` | Admin login |
| GET | `/api/students` | All students |
| GET | `/api/students/search?q=...` | Search by name / USN |
| GET | `/api/students/usn/{usn}` | Marksheet data for one student |
| POST | `/api/students` | Add student |
| PUT | `/api/students/{id}` | Edit student |
| DELETE | `/api/students/{id}` | Delete student |
| POST | `/api/students/{id}/marks` | Enter 5 subject marks |
| GET | `/api/students/stats` | Dashboard totals / average / pass % |

Example:

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'

curl -X POST http://localhost:8080/api/students/1/marks \
  -H "Content-Type: application/json" \
  -d '{"javaMarks":92,"dataStructuresMarks":88,"mathematicsMarks":95,
       "digitalElectronicsMarks":84,"computerNetworksMarks":90}'
# -> {"total":449,"percentage":89.8,"grade":"A","result":"Pass", ...}
```

CORS is already enabled (`CorsConfig`), so the frontend on Live Server port 5500
can call port 8080 directly.

---

## Features checklist

- [x] Admin login page (demo: `admin` / `admin123`)
- [x] Dashboard — total students, average %, pass %, passed, failed, recent students, toppers
- [x] Student CRUD — add / edit / delete (with confirmation), search by name or USN, department & result filters
- [x] Marks entry — 5 subjects × 100, sliders + inputs, validation 0–100, live total/%/grade/status preview
- [x] Grading — 90+ A+, 80+ A, 70+ B, 60+ C, 50+ D, below 50 Fail; minimum 35 per subject to pass
- [x] Professional marksheet — print or save as PDF, PASS/FAIL stamp, signature lines
- [x] Charts — subject pie chart (hover to highlight), student-vs-class bar chart with pass line, pass/fail doughnut
- [x] Export student data as CSV; print/PDF report
- [x] Success / error toast notifications, inline validation errors
- [x] Sample records for demonstration, fully responsive (mobile sidebar menu)

## Subjects (max 100 each, total 500)

Java Programming • Data Structures • Mathematics • Digital Electronics • Computer Networks

## OOP concepts used (Java backend)

| Concept | Where |
|---|---|
| **Abstraction** | `model/Person.java` (abstract class, abstract `getRole()`), `service/GradeCalculator.java` (interface) |
| **Inheritance** | `Student extends Person`, `User extends Person` |
| **Encapsulation** | Private fields + getters/setters; total/percentage derived by methods, never stored |
| **Polymorphism** | `getRole()` overridden in Student/User; `StudentService` uses the `GradeCalculator` interface (implemented by `StandardGradingService`) |

Layers: `controller/` (REST) → `service/` (business rules) → `repository/` (Spring Data JPA) → MySQL.
DTOs with Bean Validation (`@NotBlank`, `@Pattern`, `@Min/@Max`) protect the API, and
`GlobalExceptionHandler` returns clean JSON errors.

## Project structure

```
index.html                          # Complete frontend (HTML/CSS/JS, no CDN needed)
README.md                           # This file
database/schema.sql                 # MySQL database + tables + sample data
docs/VIVA_QUESTIONS.md              # Viva Q&A for the examination
backend/
  pom.xml
  src/main/resources/application.properties
  src/main/java/com/college/marks/
    StudentMarksApplication.java    # Entry point
    model/      Person, Student, User
    service/    GradeCalculator, StandardGradingService, StudentService
    repository/ StudentRepository, UserRepository
    controller/ StudentController, AuthController
    dto/        StudentRequest, MarksRequest, LoginRequest, AuthResponse, StatsResponse
    exception/  ResourceNotFoundException, GlobalExceptionHandler
    config/     CorsConfig, DataLoader (demo admin + sample students)
```

## Customise for your college

In `index.html`, search for `COLLEGE_NAME` (top of the `<script>`):
change it to your institution name — it appears on every marksheet.
Department list is in `DEPARTMENTS` in the same place.

## Viva preparation

See [`docs/VIVA_QUESTIONS.md`](docs/VIVA_QUESTIONS.md) — 15 likely questions with answers
(OOP mapping, grading logic, REST APIs, JPA, limitations & future scope).
