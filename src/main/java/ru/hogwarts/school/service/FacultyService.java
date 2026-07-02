package ru.hogwarts.school.service;

import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Faculty;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;


@Service
public class FacultyService {
    private final Map<Long, Faculty> faculties = new HashMap<>();
    private long lastId = 0;

    // Создание (CREATE) — возвращает Long id под критерий POST
    public Long createFaculty(Faculty faculty) {
        faculty.setId(++lastId);
        faculties.put(lastId, faculty);
        return faculty.getId();
    }

    // Чтение по ID (READ) с защитой от null
    public Faculty findFaculty(Long id) {
        if (!faculties.containsKey(id)) {
            throw new IllegalArgumentException("Faculty not found with id: " + id);
        }
        return faculties.get(id);
    }

    // Изменение (UPDATE) с защитой от null
    public Faculty editFaculty(Faculty faculty) {
        if (!faculties.containsKey(faculty.getId())) {
            throw new IllegalArgumentException("Cannot update. Faculty not found with id: " + faculty.getId());
        }
        faculties.put(faculty.getId(), faculty);
        return faculty;
    }

    // Удаление (DELETE) — возвращает void под критерий
    public void deleteFaculty(Long id) {
        if (!faculties.containsKey(id)) {
            throw new IllegalArgumentException("Cannot delete. Faculty not found with id: " + id);
        }
        faculties.remove(id);
    }

    // Получение всех
    public Collection<Faculty> getAllFaculties() {
        return faculties.values();
    }

    // Фильтрация по цвету без учета регистра букв
    public Collection<Faculty> findByColor(String color) {
        return faculties.values().stream()
                .filter(faculty -> faculty.getColor().equalsIgnoreCase(color))
                .collect(Collectors.toList());
    }
}
