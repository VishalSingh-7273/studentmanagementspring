package com.example.student.service;

import com.example.student.dto.CommonDto;
import com.example.student.dto.StudentDto;

public interface StudentService {

    CommonDto<StudentDto> insert(StudentDto studentDto);

    CommonDto<StudentDto> getStudentById(Long id);
}