# Viva Questions & Answers — Student Marks Management System

**Q1. What is the project about?**
A complete system to register students, enter marks for 5 subjects, auto-calculate
total (out of 500), percentage, grade and pass/fail, and generate a printable
marksheet with graphical analysis. Frontend: HTML/CSS/JS. Backend: Java Spring Boot
REST APIs. Database: MySQL via Spring Data JPA.

**Q2. Where is OOP used in this project?**
- *Abstraction* — `Person` is an abstract class; `GradeCalculator` is an interface.
- *Inheritance* — `Student` and `User` extend `Person` and reuse name/email + `validate()`.
- *Encapsulation* — all fields are private; access only via getters/setters; total/percentage are derived by methods, never stored.
- *Polymorphism* — `getRole()` is overridden in Student/User; `StudentService` depends on the `GradeCalculator` interface, satisfied by `StandardGradingService`.

**Q3. How is the grade calculated?**
Percentage = total/500×100. 90+ → A+, 80+ → A, 70+ → B, 60+ → C, 50+ → D, below 50 → Fail.
That logic lives in exactly one place: `StandardGradingService.calculateGrade()`.

**Q4. When is a student declared Fail?**
If any subject is below 35 marks, OR the overall percentage is below 50.
Implemented in `StandardGradingService.isPassed()`.

**Q5. How do you prevent marks above 100?**
Three layers: (1) frontend input validation + sliders capped at 100, (2) `@Min(0) @Max(100)`
on `MarksRequest` DTO with `@Valid`, (3) a `CHECK` constraint in MySQL.

**Q6. How are frontend and backend connected?**
REST API. The frontend calls `GET/POST/PUT/DELETE /api/students`,
`POST /api/students/{id}/marks`, `GET /api/students/stats`, `POST /api/auth/login`.
JSON is exchanged; CORS is enabled in `CorsConfig` so Live Server (port 5500)
can call the backend (port 8080).

**Q7. Why Spring Boot?**
It auto-configures the server, dependency injection and JPA. We only write
Controller → Service → Repository; Spring generates the database code.

**Q8. What does JPA/Hibernate do here?**
It maps the `Student` class to the `students` table (ORM). `StudentRepository`
extends `JpaRepository`, so `save/findAll/findById/delete` need no manual SQL.
`findByNameContainingIgnoreCaseOrUsnContainingIgnoreCase` powers the search box.

**Q9. How is delete made safe?**
A confirmation modal appears before deletion, and the API returns 404
(`ResourceNotFoundException`) if the id does not exist.

**Q10. How is the PDF marksheet generated?**
The marksheet is styled HTML with print CSS (`@media print` shows only the
marksheet). `window.print()` opens the dialog where the user chooses
"Save as PDF". No server-side PDF library is needed.

**Q11. How do the charts work?**
Canvas API (drawPie, drawBarChart, drawDoughnut). Pie = each subject's share of
the student's total; bar = student vs class average per subject with a dashed
"pass minimum 35" line; doughnut = class pass/fail percentage.

**Q12. How is data exported?**
CSV is built in JavaScript and downloaded as a Blob. In the Spring Boot version,
iterate `studentRepository.findAll()` and write rows the same way.

**Q13. What is a DTO and why use it?**
Data Transfer Object — it carries only form data, validates it with annotations,
and keeps the database entity separate from the API contract.

**Q14. What are the limitations / future scope?**
JWT + Spring Security for real authentication, BCrypt password hashing, role-based
access for teachers vs admin, semester-wise history table, emailing marksheets,
and charts rendered server-side for large datasets.

**Q15. How do you run the whole project?**
1. Run `database/schema.sql` in MySQL (optional — Spring can auto-create tables).
2. Set MySQL username/password in `application.properties`.
3. `cd backend && mvn spring-boot:run` (backend on :8080).
4. Open `index.html` with Live Server or any static server.
5. Login: `admin` / `admin123`.
