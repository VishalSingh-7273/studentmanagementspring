package com.example.student.serviceimpl;

import com.example.student.dto.CommonDto;
import com.example.student.dto.StudentDto;
import com.example.student.entity.StudentEntity;
import com.example.student.repository.StudentRepository;
import com.example.student.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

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

        CommonDto<StudentDto> response =
                new CommonDto<>();

        response.setData(studentDto);
        response.setMessage("Student inserted successfully");
        response.setStatus("SUCCESS");
        response.setStatusCode("201");

        return response;
    }

    @Override
    public CommonDto<StudentDto> getAllStudents() {

        List<StudentEntity> studentEntities =
                studentRepository.findAll();

        List<StudentDto> studentDtos =
                new ArrayList<>();

        for (StudentEntity entity : studentEntities) {

            StudentDto dto = new StudentDto();

            dto.setStudentName(entity.getStudentName());
            dto.setStudentEmail(entity.getStudentEmail());
            dto.setStudentCourse(entity.getStudentCourse());
            dto.setStudentCity(entity.getStudentCity());

            studentDtos.add(dto);
        }

        CommonDto<StudentDto> response =
                new CommonDto<>();

        response.setDataList(studentDtos);
        response.setMessage("Students fetched successfully");
        response.setStatus("SUCCESS");
        response.setStatusCode("200");

        return response;
    }
}