package com.keshavgoswami.LearningRestAPIs.service.Impl;

import com.keshavgoswami.LearningRestAPIs.dto.AddStudentRequestDto;
import com.keshavgoswami.LearningRestAPIs.dto.StudentDto;
import com.keshavgoswami.LearningRestAPIs.repository.StudentRepository;
import com.keshavgoswami.LearningRestAPIs.service.StudentService;
import com.keshavgoswami.LearningRestAPIs.entity.Student;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class StudentServiceImp implements StudentService {
 private final StudentRepository studentRepository;
 private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student>students=studentRepository.findAll();
        return students
                .stream().
                map(student ->  modelMapper.map(student,StudentDto.class)).toList();

    }



    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Student not found "+ id));
     return  modelMapper.map(student, StudentDto.class);
    }
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newstudent =modelMapper.map(addStudentRequestDto, Student.class);
        Student student =studentRepository.save(newstudent);
        return modelMapper.map(student, StudentDto.class);
    }
}
