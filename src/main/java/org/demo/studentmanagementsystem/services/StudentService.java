package org.demo.studentmanagementsystem.services;

import java.util.List;

import org.demo.studentmanagementsystem.dtos.StudentRequestDto;
import org.demo.studentmanagementsystem.dtos.StudentResponseDto;
import org.demo.studentmanagementsystem.models.Classes;
import org.demo.studentmanagementsystem.models.Students;
import org.demo.studentmanagementsystem.repos.ClassRepo;
import org.demo.studentmanagementsystem.repos.StudentRepo;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class StudentService {

    private final StudentRepo studentRepo;
    private final ClassRepo classRepo;

    // Get All Students
    public List<StudentResponseDto> getAllStudents() {
        return studentRepo.findAll().stream().map(student -> new StudentResponseDto(
                student.getId(),
                student.getName(),
                student.getPhone(),
                student.getEmail(),
                student.getStudentClass().getId(),
                student.getBatch())).toList();
    }

    // Get Student By Id
    public StudentResponseDto getStudentById(Long id) {
        Students students = studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Student not found!"));

        return new StudentResponseDto(
                students.getId(),
                students.getName(),
                students.getPhone(),
                students.getEmail(),
                students.getStudentClass().getId(),
                students.getBatch());
    }

    // Add Student
    public StudentResponseDto addStudent(StudentRequestDto dto) {
        Classes studentClass = classRepo.findById(dto.getClassId())
                .orElseThrow(() -> new RuntimeException("Class not found!"));

        if (!studentClass.getBatches().contains(dto.getBatch())) {
            throw new RuntimeException("Invalid batch!");
        }
        Students students = new Students();

        students.setName(dto.getName());
        students.setPhone(dto.getPhone());
        students.setEmail(dto.getEmail());
        students.setStudentClass(studentClass);
        students.setBatch(dto.getBatch());

        Students savedStudent = studentRepo.save(students);

        return new StudentResponseDto(
                savedStudent.getId(),
                savedStudent.getName(),
                savedStudent.getPhone(),
                savedStudent.getEmail(),
                savedStudent.getStudentClass().getId(),
                savedStudent.getBatch());
    }

    // Update Student
    public StudentResponseDto updateStudent(Long id, StudentRequestDto dto) {
        Students students = studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Student not found!"));

        Classes studentClass = classRepo.findById(dto.getClassId())
                .orElseThrow(() -> new RuntimeException("Class not found!"));

        if (!studentClass.getBatches().contains(dto.getBatch())) {
            throw new RuntimeException("Invalid batch!");
        }

        students.setName(dto.getName());
        students.setPhone(dto.getPhone());
        students.setEmail(dto.getEmail());
        students.setStudentClass(studentClass);
        students.setBatch(dto.getBatch());

        Students savedStudent = studentRepo.save(students);

        return new StudentResponseDto(
                savedStudent.getId(),
                savedStudent.getName(),
                savedStudent.getPhone(),
                savedStudent.getEmail(),
                savedStudent.getStudentClass().getId(),
                savedStudent.getBatch());
    }

    // Delete Student
    public void deleteStudent(Long id) {
        Students students = studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Student not found!"));

        studentRepo.delete(students);
    }

}
