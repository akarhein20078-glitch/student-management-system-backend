package org.demo.studentmanagementsystem.controllers;

import java.util.List;

import org.demo.studentmanagementsystem.dtos.StudentRequestDto;
import org.demo.studentmanagementsystem.dtos.StudentResponseDto;
import org.demo.studentmanagementsystem.services.StudentService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {

    private final StudentService studentService;

    // Get All Students
    @GetMapping
    public List<StudentResponseDto> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Get Student By Id
    @GetMapping("/{id}")
    public StudentResponseDto getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // Add Student
    @PostMapping
    public StudentResponseDto addStudents(@Valid @RequestBody StudentRequestDto dto) {
        return studentService.addStudent(dto);
    }

    // Update Student
    @PutMapping("/{id}")
    public StudentResponseDto updateStudents(@PathVariable Long id, @Valid @RequestBody StudentRequestDto dto) {
        return studentService.updateStudent(id, dto);
    }

    // Delete Student
    @DeleteMapping("/{id}")
    public void deleteStudents(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

}
