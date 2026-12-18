package org.demo.studentmanagementsystem.services;

import java.util.List;

import org.demo.studentmanagementsystem.dtos.ClassRequestDto;
import org.demo.studentmanagementsystem.dtos.ClassResponseDto;
import org.demo.studentmanagementsystem.models.Classes;
import org.demo.studentmanagementsystem.repos.ClassRepo;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ClassService {
    private final ClassRepo classRepo;

    // Get All Classes
    public List<ClassResponseDto> getAllClasses() {
        return classRepo.findAll().stream().map(classes -> {
            ClassResponseDto dto = new ClassResponseDto();

            dto.setId(classes.getId());
            dto.setName(classes.getName());
            dto.setBatches(classes.getBatches());
            dto.setSubjects(classes.getSubjects());

            return dto;
        }).toList();
    }

    // Get Class By Id
    public ClassResponseDto getClassById(Long id) {
        Classes classes = classRepo.findById(id).orElseThrow(() -> new RuntimeException("Class not found!"));

        return new ClassResponseDto(
                classes.getId(),
                classes.getName(),
                classes.getBatches(),
                classes.getSubjects());
    }

    // Add Class
    public ClassResponseDto addClass(ClassRequestDto dto) {
        Classes classes = new Classes();

        classes.setName(dto.getName());
        classes.setBatches(dto.getBatches());
        classes.setSubjects(dto.getSubjects());

        Classes savedClass = classRepo.save(classes);

        ClassResponseDto response = new ClassResponseDto();

        response.setId(savedClass.getId());
        response.setName(savedClass.getName());
        response.setBatches(savedClass.getBatches());
        response.setSubjects(savedClass.getSubjects());

        return response;
    }

    // Update Class
    public ClassResponseDto updateClass(Long id, ClassRequestDto dto) {
        Classes classes = classRepo.findById(id).orElseThrow(() -> new RuntimeException("Class not found!"));

        classes.setName(dto.getName());
        classes.setBatches(dto.getBatches());
        classes.setSubjects(dto.getSubjects());

        Classes updatClass = classRepo.save(classes);

        ClassResponseDto response = new ClassResponseDto();

        response.setId(updatClass.getId());
        response.setName(updatClass.getName());
        response.setBatches(updatClass.getBatches());
        response.setSubjects(updatClass.getSubjects());

        return response;
    }

    // Delete Class
    public void deleteClass(Long id) {
        Classes classes = classRepo.findById(id).orElseThrow(() -> new RuntimeException("Class not found!"));

        classRepo.delete(classes);
    }
}
