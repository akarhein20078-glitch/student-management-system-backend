package org.demo.studentmanagementsystem.services;

import java.util.List;

import org.demo.studentmanagementsystem.dtos.TeacherRequestDto;
import org.demo.studentmanagementsystem.dtos.TeacherResponseDto;
import org.demo.studentmanagementsystem.models.Classes;
import org.demo.studentmanagementsystem.models.Teachers;
import org.demo.studentmanagementsystem.repos.ClassRepo;
import org.demo.studentmanagementsystem.repos.TeacherRepo;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TeacherService {

    private final TeacherRepo teacherRepo;
    private final ClassRepo classRepo;

    // Get All Teachers
    public List<TeacherResponseDto> getAllTeacher() {
        return teacherRepo.findAll().stream().map(teacher -> new TeacherResponseDto(
                teacher.getId(),
                teacher.getName(),
                teacher.getPhone(),
                teacher.getEmail(),
                teacher.getTeacherClass().getId(),
                teacher.getSubject())).toList();
    }

    // Get Teacher By Id
    public TeacherResponseDto getTeacherById(Long id) {
        Teachers teachers = teacherRepo.findById(id).orElseThrow(() -> new RuntimeException("Teacher not found!"));

        return new TeacherResponseDto(
                teachers.getId(),
                teachers.getName(),
                teachers.getPhone(),
                teachers.getEmail(),
                teachers.getTeacherClass().getId(),
                teachers.getSubject());
    }

    // Add Teacher
    public TeacherResponseDto addTeacher(TeacherRequestDto dto) {
        Classes teacherClass = classRepo.findById(dto.getClassId())
                .orElseThrow(() -> new RuntimeException("Class not found!"));

        Teachers teachers = new Teachers();

        teachers.setName(dto.getName());
        teachers.setPhone(dto.getPhone());
        teachers.setEmail(dto.getEmail());
        teachers.setTeacherClass(teacherClass);
        teachers.setSubject(dto.getSubject());

        Teachers savedTeacher = teacherRepo.save(teachers);

        return new TeacherResponseDto(
                savedTeacher.getId(),
                savedTeacher.getName(),
                savedTeacher.getPhone(),
                savedTeacher.getEmail(),
                savedTeacher.getTeacherClass().getId(),
                savedTeacher.getSubject());
    }

    // Update Teacher
    public TeacherResponseDto updateTeacher(Long id, TeacherRequestDto dto) {
        Teachers teachers = teacherRepo.findById(id).orElseThrow(() -> new RuntimeException("Teacher not found!"));

        Classes teacherClass = classRepo.findById(dto.getClassId())
                .orElseThrow(() -> new RuntimeException("Class not found!"));

        teachers.setName(dto.getName());
        teachers.setPhone(dto.getPhone());
        teachers.setEmail(dto.getEmail());
        teachers.setTeacherClass(teacherClass);
        teachers.setSubject(dto.getSubject());

        Teachers savedTeacher = teacherRepo.save(teachers);

        return new TeacherResponseDto(
                savedTeacher.getId(),
                savedTeacher.getName(),
                savedTeacher.getPhone(),
                savedTeacher.getEmail(),
                savedTeacher.getTeacherClass().getId(),
                savedTeacher.getSubject());
    }

    // Delete Teacher
    public void deleteTeacher(Long id) {
        Teachers teachers = teacherRepo.findById(id).orElseThrow(() -> new RuntimeException("Teacher not found!"));

        teacherRepo.delete(teachers);
    }

}
