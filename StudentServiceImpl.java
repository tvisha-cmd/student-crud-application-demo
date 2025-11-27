package com.example.studentcrudapp.service.impl;
import com.example.studentcrudapp.dto.StudentDTO;
import com.example.studentcrudapp.mapper.StudentMapper;
import com.example.studentcrudapp.model.Student;
import com.example.studentcrudapp.repository.StudentRepository;
import com.example.studentcrudapp.service.StudentService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository repo;
    public StudentServiceImpl(StudentRepository repo)
    {
        this.repo=repo;
    }
    public StudentDTO saveStudent(StudentDTO d)
    {
        return StudentMapper.toDTO(repo.save(StudentMapper.toEntity(d)));
    }
    public List<StudentDTO> getAllStudents()
    {
        return repo.findAll().stream().map(StudentMapper::toDTO).collect(Collectors.toList());
    }
    public StudentDTO getStudentById(Long id)
    {
        return repo.findById(id).map(StudentMapper::toDTO).orElse(null);
    }
    public StudentDTO updateStudent(Long id, StudentDTO dto)
    {
        Student s=repo.findById(id).orElse(null);
        if(s==null) return null;
        s.setName(dto.getName());
        s.setEmail(dto.getEmail());
        s.setCourse(dto.getCourse());
        return StudentMapper.toDTO(repo.save(s));
    }
    public void deleteStudent(Long id)
    {
        repo.deleteById(id);
    }
}