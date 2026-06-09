package com.example.student.controller;

import com.example.student.dto.CommonDto;
import com.example.student.dto.StudentDto;
import com.example.student.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/students")
    public ResponseEntity<CommonDto<StudentDto>>
    insert(@RequestBody StudentDto studentDto){

        CommonDto<StudentDto> studentDtoCommonDto =
                studentService.insert(studentDto);

        return new ResponseEntity<>(
                studentDtoCommonDto,
                HttpStatus.CREATED
        );
    }

    @GetMapping("/students")
    public ResponseEntity<CommonDto<StudentDto>>
    getAllStudents(){

        CommonDto<StudentDto> response =
                studentService.getAllStudents();

        return new ResponseEntity<>(
                response,
                HttpStatus.OK
        );
    }
}