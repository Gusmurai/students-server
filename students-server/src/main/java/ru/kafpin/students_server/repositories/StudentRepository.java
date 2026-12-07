package ru.kafpin.students_server.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.kafpin.students_server.models.Student;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // Поиск по группе или её части (без учёта регистра)
    List<Student> findByDepartmentTitleContainingIgnoreCase(String title);
}