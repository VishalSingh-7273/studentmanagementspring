package com.example.student.serviceimpl;

import com.example.student.dto.CommonDto;
import com.example.student.dto.StudentDto;
import com.example.student.entity.StudentEntity;
import com.example.student.repository.StudentRepository;
import com.example.student.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    StudentRepository studentRepository;

    @Override
    public CommonDto<StudentDto> insert(StudentDto studentDto) {

        StudentEntity studentEntity = new StudentEntity();

        studentEntity.setStudentName(studentDto.getStudentName());
        studentEntity.setStudentEmail(studentDto.getStudentEmail());
        studentEntity.setStudentCourse(studentDto.getStudentCourse());
        studentEntity.setStudentCity(studentDto.getStudentCity());

        studentRepository.save(studentEntity);

        CommonDto<StudentDto> response = new CommonDto<>();

        response.setData(studentDto);
        response.setMessage("Student inserted successfully");
        response.setStatus("SUCCESS");
        response.setStatusCode("201");

        return response;
    }
}