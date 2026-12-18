package org.demo.studentmanagementsystem.controllers;

import java.util.List;

import org.demo.studentmanagementsystem.dtos.ClassRequestDto;
import org.demo.studentmanagementsystem.dtos.ClassResponseDto;
import org.demo.studentmanagementsystem.services.ClassService;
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
@RequestMapping("/api/classes")
@CrossOrigin(origins = "http://localhost:3000")
public class ClassController {
    private final ClassService classService;

    // Get All Classes
    @GetMapping
    public List<ClassResponseDto> getAllClasses() {
        return classService.getAllClasses();
    }

    // Get Class By Id
    @GetMapping("/{id}")
    public ClassResponseDto getClassById(@PathVariable Long id) {
        return classService.getClassById(id);
    }

    // Add Class
    @PostMapping
    public ClassResponseDto addClass(@Valid @RequestBody ClassRequestDto dto) {
        return classService.addClass(dto);
    }

    // Update Class
    @PutMapping("/{id}")
    public ClassResponseDto updateClass(@PathVariable Long id, @Valid @RequestBody ClassRequestDto dto) {
        return classService.updateClass(id, dto);
    }

    // Delete Class
    @DeleteMapping("/{id}")
    public void deleteClass(@PathVariable Long id) {
        classService.deleteClass(id);
    }
}
