package com.sprbt.services;

import com.sprbt.dto.StudentSaveDto;
import com.sprbt.dto.StudentsGet;
import com.sprbt.entity.StudentEntity;
import com.sprbt.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    private StudentEntity toStudentEntity(StudentSaveDto student) {
        var studentDetails = new StudentEntity();
        studentDetails.setFirstName(student.getFirName());
        studentDetails.setLastName(student.getLasName());
        studentDetails.setAge(student.getUserAge());
        studentDetails.setEmail(student.getUserEmail());
        return studentDetails;
    }

    private StudentSaveDto toStudentSaveDto(StudentEntity student) {
        return new StudentSaveDto(
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getAge()
        );
    }

    public StudentSaveDto saveStudents(StudentSaveDto student) {
        var students = toStudentEntity(student);
        var savedStudent = studentRepository.save(students);
        return toStudentSaveDto(savedStudent);
    }

    private StudentsGet toStudent(StudentEntity student) {
        return new StudentsGet(student.getFirstName(), student.getLastName(), student.getEmail(), student.getAge());
    }

    public List<StudentsGet> getStudents() {
        return studentRepository.findAll().stream()
                .map(this::toStudent).collect(Collectors.toList());
    }
    
    public Optional<StudentEntity> getStudents(Integer id){
        return studentRepository.findById(id);
    }

    public List<StudentEntity> getStudents(String name){
        return studentRepository.findByLastName(name);
    }
}
