package ru.hogwarts.school.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.service.FacultyService;

import java.util.Collection;

@RestController
@RequestMapping("faculty") // Доступен по адресу http://localhost:8080/faculty
public class FacultyController {
    private final FacultyService facultyService;

    // Внедряем зависимость через конструктор
    public FacultyController(FacultyService facultyService) {
        this.facultyService = facultyService;
    }

    // GET по ID
    @GetMapping("{id}")
    @ResponseStatus(HttpStatus.FOUND)
    public Faculty getFacultyInfo(@PathVariable Long id) {
        return facultyService.findFaculty(id);
    }

    @GetMapping("{id}/students")
    @ResponseStatus(HttpStatus.OK)
    public Collection<Student> getStudentsByFaculty(@PathVariable Long id) {
        return facultyService.getStudentsByFacultyId(id);
    }

    // GET
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Collection<Faculty> getAllFaculties(@RequestParam(required = false) String color,
                                               @RequestParam(required = false) String search) {
        if (search != null && !search.isBlank()) {
            return facultyService.findByNameOrColor(search);
        }

        if (color != null && !color.isBlank()) {
            return facultyService.findByColor(color);
        }
        return facultyService.getAllFaculties();
    }

    // POST
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Faculty createFaculty(@RequestBody Faculty faculty) {

        return facultyService.createFaculty(faculty);
    }

    // PUT
    @PutMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Faculty editFaculty(@RequestBody Faculty faculty) {
        return facultyService.editFaculty(faculty);
    }

    // DELETE
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFaculty(@PathVariable Long id) {
        facultyService.deleteFaculty(id);
    }
}
