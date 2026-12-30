package com.college.marks.config;

import com.college.marks.model.Student;
import com.college.marks.model.User;
import com.college.marks.repository.StudentRepository;
import com.college.marks.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Runs once at startup. If the database is empty it inserts the demo
 * admin user (admin / admin123) and sample students, so the project
 * can be demonstrated immediately after `mvn spring-boot:run`.
 */
@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initData(StudentRepository studentRepo, UserRepository userRepo) {
        return args -> {
            if (userRepo.count() == 0) {
                userRepo.save(new User("Administrator", "admin@college.edu", "admin", "admin123"));
                System.out.println(">> Demo admin created: admin / admin123");
            }
            if (studentRepo.count() == 0) {
                studentRepo.save(withMarks(new Student("Aarav Sharma", "aarav@college.edu", "1MS22CS001",
                        "Computer Science & Engg.", 5, "9812345678"), 92, 88, 95, 84, 90));
                studentRepo.save(withMarks(new Student("Priya Nair", "priya@college.edu", "1MS22CS002",
                        "Computer Science & Engg.", 5, "9812345679"), 78, 82, 74, 80, 76));
                studentRepo.save(withMarks(new Student("Sneha Reddy", "sneha@college.edu", "1MS22IS011",
                        "Information Science & Engg.", 5, "9812345680"), 74, 70, 68, 72, 32));
                studentRepo.save(withMarks(new Student("Rohan Shetty", "rohan@college.edu", "1MS22IS012",
                        "Information Science & Engg.", 5, "9812345681"), 45, 38, 52, 61, 49));
                studentRepo.save(new Student("Meera Joshi", "meera@college.edu", "1MS22CS005",
                        "Computer Science & Engg.", 5, "9812345682")); // marks not entered yet
                System.out.println(">> Sample students inserted");
            }
        };
    }

    private Student withMarks(Student s, int java, int ds, int math, int de, int cn) {
        s.setJavaMarks(java);
        s.setDataStructuresMarks(ds);
        s.setMathematicsMarks(math);
        s.setDigitalElectronicsMarks(de);
        s.setComputerNetworksMarks(cn);
        return s;
    }
}
