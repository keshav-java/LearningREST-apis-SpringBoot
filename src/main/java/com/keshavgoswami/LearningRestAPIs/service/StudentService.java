package com.keshavgoswami.LearningRestAPIs.service;

import com.keshavgoswami.LearningRestAPIs.dto.AddStudentRequestDto;
import com.keshavgoswami.LearningRestAPIs.dto.StudentDto;

import java.util.List;

public interface StudentService {
    static StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        return null;
    }


    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

}
