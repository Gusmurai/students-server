package ru.kafpin.students_server;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import ru.kafpin.students_server.models.Department;
import ru.kafpin.students_server.models.Student;
import ru.kafpin.students_server.repositories.DepartmentRepository;
import ru.kafpin.students_server.repositories.StudentRepository;

@SpringBootApplication
public class StudentsServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentsServerApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(DepartmentRepository depRepo, StudentRepository studentRepo) {
        return args -> {
            Department d1 = depRepo.save(new Department("ПИн-119"));
            Department d2 = depRepo.save(new Department("ПИн-120"));

            studentRepo.save(new Student("Михаил", 20, d1));
            studentRepo.save(new Student("Андрей", 22, d2));
            studentRepo.save(new Student("Анна", 19, d1));
        };
    }
}