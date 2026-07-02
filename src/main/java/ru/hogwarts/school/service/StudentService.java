package ru.hogwarts.school.service;

import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Student;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Service
public class StudentService {
    private final Map<Long, Student> students = new HashMap<>();
    // Счетчик для генерации уникальных ID
    private long lastId = 0;

    // Создание, CREATE
    public Long createStudent(Student student) {
        // вызываем сеттер и записываем id увеличенное сначала на 1
        student.setId(++lastId);
        students.put(lastId, student);
        return student.getId();
    }

    // Чтение по ID, READ
    public Student findStudent(Long id) {
        if (!students.containsKey(id)) {
            throw new IllegalArgumentException("Студент с этим id не найден: " + id);
        }
        return students.get(id);
    }

    // Изменение, UPDATE
    public Student editStudent(Student student) {
        if (!students.containsKey(student.getId())) {
            // Если студента с таким ID нет, выбрасываем исключение
            throw new IllegalArgumentException("Не могу обновить. Студент не найден");
        }
        students.put(student.getId(), student);
        return student;
    }

    // Удаление, DELETE
    public void deleteStudent(Long id) {
        if (!students.containsKey(id)) {
            throw new IllegalArgumentException("Не могу удалить. Студент не найден");
        }
        students.remove(id);
    }

    // Дополнительный метод для получения всех студентов
    public Collection<Student> getAllStudents() {
        return students.values();
    }

    // Фильтрация студентов по конкретному возрасту
    public Collection<Student> findByAge(int age) {
        return students.values().stream()
                .filter(student -> student.getAge() == age)
                .collect(java.util.stream.Collectors.toList());
    }

}
