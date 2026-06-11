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

    @PostMapping("/student")
    public ResponseEntity<CommonDto<StudentDto>> insert(@RequestBody StudentDto studentDto){

        CommonDto<StudentDto> studentDtoCommonDto = studentService.insert(studentDto);

        return new ResponseEntity<>(studentDtoCommonDto, HttpStatus.CREATED);
    }

    @GetMapping("/student/{id}")
    public ResponseEntity<CommonDto<StudentDto>> getStudentById(@PathVariable Long id){

        CommonDto<StudentDto> studentDtoCommonDto = studentService.getStudentById(id);

        return new ResponseEntity<>(studentDtoCommonDto, HttpStatus.OK);
    }

    @GetMapping("/student")
    public ResponseEntity<CommonDto<StudentDto>> getStudentByName(@RequestParam String name){

        CommonDto<StudentDto> studentDtoCommonDto = studentService.getStudentByName(name);

        return new ResponseEntity<>(studentDtoCommonDto, HttpStatus.OK);
    }

    @GetMapping("/students")
    public ResponseEntity<CommonDto<StudentDto>> getStudents(){

        CommonDto<StudentDto> studentDtoCommonDto = studentService.getStudents();

        return new ResponseEntity<>(studentDtoCommonDto, HttpStatus.OK);
    }

    @PutMapping("/student/{id}")
    public ResponseEntity<CommonDto<StudentDto>> updateStudentById(@PathVariable Long id, @RequestBody StudentDto studentDto){

        CommonDto<StudentDto> studentDtoCommonDto = studentService.updateStudentById(id, studentDto);

        return new ResponseEntity<>(studentDtoCommonDto, HttpStatus.OK);
    }

    @DeleteMapping("/student/{id}")
    public ResponseEntity<CommonDto<StudentDto>> deleteStudentById(@PathVariable Long id){

        CommonDto<StudentDto> studentDtoCommonDto = studentService.deleteStudentById(id);

        return new ResponseEntity<>(studentDtoCommonDto, HttpStatus.OK);
    }
}