package com.sprbt.controllers;

import com.sprbt.dto.StudentSaveDto;
import com.sprbt.dto.StudentsGet;
import com.sprbt.entity.StudentEntity;
import com.sprbt.services.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/save")
    public StudentSaveDto saveStudent(@Valid @RequestBody StudentSaveDto student){
        System.out.println(student);
        return studentService.saveStudents(student);
    }


    @GetMapping("/students")
    public List<StudentsGet> getAllStudents(){
        return studentService.getStudents();
    }

    @GetMapping("/student/{id}")
    public Optional<StudentEntity> getStudent(@PathVariable Integer id){
        return studentService.getStudents(id);
    }
    @GetMapping("/studentByName/{name}")
    public List<StudentEntity> getStudents(@PathVariable String name){
        return studentService.getStudents(name);
    }
}
