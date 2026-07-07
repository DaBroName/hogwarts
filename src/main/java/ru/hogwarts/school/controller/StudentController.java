package ru.hogwarts.school.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.service.StudentService;

import java.util.Collection;

@RestController
@RequestMapping("student") // Доступен по адресу http://localhost:8080/student
public class StudentController {
    private final StudentService studentService;

    // Внедряем зависимость через конструктор
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // GET по ID
    @GetMapping("{id}")
    @ResponseStatus(HttpStatus.FOUND)
    public Student getStudentInfo(@PathVariable Long id) {
        return studentService.findStudent(id);
    }

    // Эндпоинт для получения факультета студента
    @GetMapping("{id}/faculty")
    @ResponseStatus(HttpStatus.OK)
    public Faculty getFacultyByStudent(@PathVariable Long id) {
        return studentService.getFacultyByStudentId(id);
    }

    // GET
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Collection<Student> getAllStudents(@RequestParam(required = false) Integer age,
                                              @RequestParam(required = false) Integer min,
                                              @RequestParam(required = false) Integer max) {
        if (min != null && max != null) {
            return studentService.findByAgeBetween(min, max);
        }

        if (age != null) {
            return studentService.findByAge(age);
        }
        return studentService.getAllStudents();
    }

    // POST
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    // PUT
    @PutMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Student editStudent(@RequestBody Student student) {
        return studentService.editStudent(student);
    }

    // DELETE
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

}
