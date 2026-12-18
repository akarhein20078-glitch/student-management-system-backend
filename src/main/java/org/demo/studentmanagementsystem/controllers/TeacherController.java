package org.demo.studentmanagementsystem.controllers;

import java.util.List;

import org.demo.studentmanagementsystem.dtos.TeacherRequestDto;
import org.demo.studentmanagementsystem.dtos.TeacherResponseDto;
import org.demo.studentmanagementsystem.services.TeacherService;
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

@RestController
@AllArgsConstructor
@RequestMapping("/api/teachers")
@CrossOrigin(origins = "http://localhost:3000")

public class TeacherController {

    private final TeacherService teacherService;

    // Get All Teachers
    @GetMapping
    public List<TeacherResponseDto> getAllTeachers() {
        return teacherService.getAllTeacher();
    }

    // Get Teacher By Id
    @GetMapping("/{id}")
    public TeacherResponseDto getTeacherById(@PathVariable Long id) {
        return teacherService.getTeacherById(id);
    }

    // Add Teacher
    @PostMapping
    public TeacherResponseDto addTeacher(@Valid @RequestBody TeacherRequestDto dto) {
        return teacherService.addTeacher(dto);
    }

    // Update Teacher
    @PutMapping("/{id}")
    public TeacherResponseDto updateTeacher(@PathVariable Long id, @Valid @RequestBody TeacherRequestDto dto) {
        return teacherService.updateTeacher(id, dto);
    }

    // Delete Teacher
    @DeleteMapping("/{id}")
    public void deleteTeacher(@PathVariable Long id) {
        teacherService.deleteTeacher(id);
    }
}
