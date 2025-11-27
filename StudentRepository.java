package com.example.studentcrudapp.repository;
import com.example.studentcrudapp.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
public interface StudentRepository extends JpaRepository<Student, Long> {}