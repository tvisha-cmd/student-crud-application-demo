package com.example.studentcrudapp.service;
import com.example.studentcrudapp.dto.StudentDTO;
import java.util.List;
public interface StudentService {
    StudentDTO saveStudent(StudentDTO dto);
    List<StudentDTO> getAllStudents();
    StudentDTO getStudentById(Long id);
    StudentDTO updateStudent(Long id, StudentDTO dto);
    void deleteStudent(Long id);
}