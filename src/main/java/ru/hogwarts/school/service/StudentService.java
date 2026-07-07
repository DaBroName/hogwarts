package ru.hogwarts.school.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;

import java.util.Collection;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Создание, CREATE
    public Student createStudent(Student student) {
        // вызываем сеттер и записываем id увеличенное сначала на 1
        return studentRepository.save(student);
    }

    // Чтение по ID, READ
    public Student findStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Студент с этим id не найден: " + id));
    }

    // Изменение, UPDATE
    public Student editStudent(Student student) {
        if (!studentRepository.existsById(student.getId())) {
            throw new IllegalArgumentException("Не могу обновить. Студент не найден");
        }
        return studentRepository.save(student);
    }

    // Удаление, DELETE
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Не могу удалить. Студент не найден");
        }
        studentRepository.deleteById(id);
    }

    // Дополнительный метод для получения всех студентов
    public Collection<Student> getAllStudents() {

        return studentRepository.findAll();
    }

    // Фильтрация студентов по конкретному возрасту
    public Collection<Student> findByAge(int age) {
        return studentRepository.findByAge(age);
    }

    public Collection<Student> findByAgeBetween(int min, int max) {
        return studentRepository.findByAgeBetween(min, max);
    }

    public Faculty getFacultyByStudentId(Long studentId) {
        return findStudent(studentId).getFaculty();
    }
}
