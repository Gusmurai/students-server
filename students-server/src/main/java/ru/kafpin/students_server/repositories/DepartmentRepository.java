package ru.kafpin.students_server.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.kafpin.students_server.models.Department;

import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
    Optional<Department> findByTitle(String title);
}