package net.javahuides.sms.service;

import jakarta.validation.Valid;
import net.javahuides.sms.dto.StudentDto;
import java.util.List;

public interface StudentService {
    void deleteStudent(Long studentId);

    List<StudentDto>getAllStudents();

    void createStudent(StudentDto student);

    StudentDto getStudentById(Long studentId);

    void updateStudent(@Valid StudentDto studentDto);
}
