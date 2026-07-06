package ru.hogwarts.school.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.repository.FacultyRepository;

import java.util.Collection;
import java.util.stream.Collectors;


@Service
public class FacultyService {

    private final FacultyRepository facultyRepository;

    @Autowired
    public FacultyService(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    // Создание (CREATE) — возвращает Long id под критерий POST
    public Long createFaculty(Faculty faculty) {
        Faculty savedFaculty = facultyRepository.save(faculty);
        return savedFaculty.getId();
    }

    // Чтение по ID (READ) с защитой от null
    public Faculty findFaculty(Long id) {
        return facultyRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Студент с этим id не найден: " + id));
    }

    // Изменение (UPDATE) с защитой от null
    public Faculty editFaculty(Faculty faculty) {
        if (!facultyRepository.existsById(faculty.getId())) {
            throw new IllegalArgumentException("Не могу обновить. Студент не найден" + faculty.getId());
        }
        return facultyRepository.save(faculty);
    }

    // Удаление (DELETE) — возвращает void под критерий
    public void deleteFaculty(Long id) {
        if (!facultyRepository.existsById(id)) {
            throw new IllegalArgumentException("Не могу удалить. Студент не найден: " + id);
        }
        facultyRepository.deleteById(id);
    }

    // Получение всех
    public Collection<Faculty> getAllFaculties() {
        return facultyRepository.findAll();
    }

    // Фильтрация по цвету без учета регистра букв
    public Collection<Faculty> findByColor(String color) {
        return facultyRepository.findByColorIgnoreCase(color);
    }
}
