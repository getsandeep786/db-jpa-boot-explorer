package com.local.database.db_explorer.service;

import com.local.database.db_explorer.dto.StudentDTO;
import com.local.database.db_explorer.model.entity.Course;
import com.local.database.db_explorer.model.entity.Student;
import com.local.database.db_explorer.repository.CourseRepository;
import com.local.database.db_explorer.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Transactional
    public StudentDTO enrollStudentInCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        student.getCourses().add(course);
        student = studentRepository.save(student);
        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        dto.setEmail(student.getEmail());
        dto.setEnrollmentDate(student.getEnrollmentDate());
        dto.setCourseIds(student.getCourses().stream()
                .map(Course::getId)
                .collect(Collectors.toList()));
        return dto;
    }
}
