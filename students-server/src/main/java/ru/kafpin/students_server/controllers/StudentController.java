package ru.kafpin.students_server.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.kafpin.students_server.models.Department;
import ru.kafpin.students_server.models.Student;
import ru.kafpin.students_server.models.StudentDTO;
import ru.kafpin.students_server.repositories.DepartmentRepository;
import ru.kafpin.students_server.repositories.StudentRepository;

import java.util.List;

@RestController
@RequestMapping("/v1/students")
public class StudentController {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;

    public StudentController(StudentRepository studentRepository,
                             DepartmentRepository departmentRepository) {
        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
    }

    // GET /v1/students и GET /v1/students?department=...
    @GetMapping
    public List<Student> getAll(@RequestParam(required = false) String department) {
        if (department != null && !department.isBlank()) {
            return studentRepository.findByDepartmentTitleContainingIgnoreCase(department);
        }
        return studentRepository.findAll();
    }

    // GET /v1/students/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id) {
        return studentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /v1/students
    @PostMapping
    public Student create(@RequestBody Student student) {
        if (student.getDepartment() != null && student.getDepartment().getTitle() != null) {
            Department dep = getOrCreateDepartment(student.getDepartment().getTitle());
            student.setDepartment(dep);
        }
        return studentRepository.save(student);
    }

    // POST /v1/students/dto
    @PostMapping("/dto")
    public Student createFromDto(@RequestBody StudentDTO dto) {
        Department dep = getOrCreateDepartment(dto.getDepartment());
        Student student = new Student(dto.getName(), dto.getAge(), dep);
        return studentRepository.save(student);
    }

    // PUT /v1/students/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Long id, @RequestBody Student updated) {
        return studentRepository.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setAge(updated.getAge());
            if (updated.getDepartment() != null && updated.getDepartment().getTitle() != null) {
                Department dep = getOrCreateDepartment(updated.getDepartment().getTitle());
                existing.setDepartment(dep);
            }
            return ResponseEntity.ok(studentRepository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE /v1/students/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!studentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        studentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Если группа с таким названием уже есть берём её, если нет создаём новую
    private Department getOrCreateDepartment(String title) {
        return departmentRepository.findByTitle(title)
                .orElseGet(() -> departmentRepository.save(new Department(title)));
    }
}