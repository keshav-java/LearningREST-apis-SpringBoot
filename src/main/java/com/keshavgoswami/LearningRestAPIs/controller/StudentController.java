package com.keshavgoswami.LearningRestAPIs.controller;

import com.keshavgoswami.LearningRestAPIs.dto.AddStudentRequestDto;
import com.keshavgoswami.LearningRestAPIs.dto.StudentDto;
import com.keshavgoswami.LearningRestAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;


    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudent() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
        // return studentService.getStudentById(id);
    }

    @PostMapping
    public ResponseEntity<StudentDto> createNewStudent
            (@RequestBody AddStudentRequestDto addStudentRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(StudentService
                .createNewStudent(addStudentRequestDto))
                ;}

        
    }
