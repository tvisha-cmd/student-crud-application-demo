package com.example.studentcrudapp.controller;
import com.example.studentcrudapp.dto.StudentDTO;
import com.example.studentcrudapp.service.StudentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service){this.service=service;}
    @PostMapping
    public StudentDTO create(@RequestBody StudentDTO d)
    {
        return service.saveStudent(d);
    }
    @GetMapping
    public List<StudentDTO> getAll()
    {
        return service.getAllStudents();
    }
    @GetMapping("/{id}")
    public StudentDTO get(@PathVariable Long id)
    {
        return service.getStudentById(id);
    }
    @PutMapping("/{id}")
    public StudentDTO update(@PathVariable Long id,@RequestBody StudentDTO d)
    {
        return service.updateStudent(id,d);
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id)
    {
        service.deleteStudent(id);
        return "Deleted";
    }
}