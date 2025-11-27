package com.example.studentcrudapp.mapper;
import com.example.studentcrudapp.dto.StudentDTO;
import com.example.studentcrudapp.model.Student;
public class StudentMapper
{
    public static StudentDTO toDTO(Student s){
        StudentDTO d=new StudentDTO();
        d.setId(s.getId());
        d.setName(s.getName());
        d.setEmail(s.getEmail());
        d.setCourse(s.getCourse());
        return d;
    }
    public static Student toEntity(StudentDTO d)
    {
        Student s=new Student();
        s.setId(d.getId());
        s.setName(d.getName());
        s.setEmail(d.getEmail());
        s.setCourse(d.getCourse());
        return s;
    }
}