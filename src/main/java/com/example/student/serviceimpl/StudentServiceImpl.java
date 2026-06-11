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
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    StudentRepository studentRepository;

    @Override
    public CommonDto<StudentDto> insert(StudentDto studentDto) {

        CommonDto<StudentDto> studentDtoCommonDto = new CommonDto<>();

        try {

            StudentEntity student = new StudentEntity();

            student.setStudentName(studentDto.getStudentName());
            student.setStudentEmail(studentDto.getStudentEmail());
            student.setStudentCourse(studentDto.getStudentCourse());
            student.setStudentCity(studentDto.getStudentCity());

            studentRepository.save(student);

            studentDtoCommonDto.setMessage("Data inserted successfully");

        } catch (Exception e) {

            studentDtoCommonDto.setMessage(e.toString());

            studentDtoCommonDto.setStatus("Failed");
        }

        return studentDtoCommonDto;
    }

    @Override
    public CommonDto<StudentDto> getStudentById(Long id) {

        CommonDto<StudentDto> studentDtoCommonDto = new CommonDto<>();

        try {

            Optional<StudentEntity> optional = studentRepository.findById(id);

            StudentEntity entity = optional.get();

            StudentDto studentDto = new StudentDto();

            studentDto.setStudentName(entity.getStudentName());
            studentDto.setStudentEmail(entity.getStudentEmail());
            studentDto.setStudentCourse(entity.getStudentCourse());
            studentDto.setStudentCity(entity.getStudentCity());

            studentDtoCommonDto.setData(studentDto);

            studentDtoCommonDto.setMessage("Student data fetched successfully");

        } catch (Exception e) {

            studentDtoCommonDto.setMessage(e.toString());
        }

        return studentDtoCommonDto;
    }

    @Override
    public CommonDto<StudentDto> getStudentByName(String name) {

        CommonDto<StudentDto> studentDtoCommonDto = new CommonDto<>();

        try {

            Optional<StudentEntity> optional = studentRepository.findByStudentName(name);

            StudentEntity entity = optional.get();

            StudentDto studentDto = new StudentDto();

            studentDto.setStudentName(entity.getStudentName());
            studentDto.setStudentEmail(entity.getStudentEmail());
            studentDto.setStudentCourse(entity.getStudentCourse());
            studentDto.setStudentCity(entity.getStudentCity());

            studentDtoCommonDto.setData(studentDto);

            studentDtoCommonDto.setMessage("Student data fetched successfully");

        } catch (Exception e) {

            studentDtoCommonDto.setMessage(e.toString());
        }

        return studentDtoCommonDto;
    }

    @Override
    public CommonDto<StudentDto> getStudents() {

        CommonDto<StudentDto> studentDtoCommonDto = new CommonDto<>();

        try {

            List<StudentEntity> studentEntities = studentRepository.findAll();

            List<StudentDto> studentDtos = new ArrayList<>();

            for (StudentEntity entity : studentEntities) {

                StudentDto studentDto = new StudentDto();

                studentDto.setStudentName(entity.getStudentName());
                studentDto.setStudentEmail(entity.getStudentEmail());
                studentDto.setStudentCourse(entity.getStudentCourse());
                studentDto.setStudentCity(entity.getStudentCity());

                studentDtos.add(studentDto);
            }

            studentDtoCommonDto.setDataList(studentDtos);

            studentDtoCommonDto.setMessage("Students fetched successfully");

        } catch (Exception e) {

            studentDtoCommonDto.setMessage(e.toString());
        }

        return studentDtoCommonDto;
    }

    @Override
    public CommonDto<StudentDto> updateStudentById(Long id, StudentDto studentDto) {

        CommonDto<StudentDto> studentDtoCommonDto = new CommonDto<>();

        try {

            Optional<StudentEntity> optional = studentRepository.findById(id);

            StudentEntity entity = optional.get();

            entity.setStudentName(studentDto.getStudentName());
            entity.setStudentEmail(studentDto.getStudentEmail());
            entity.setStudentCourse(studentDto.getStudentCourse());
            entity.setStudentCity(studentDto.getStudentCity());

            studentRepository.save(entity);

            studentDtoCommonDto.setMessage("Student updated successfully");

        } catch (Exception e) {
            studentDtoCommonDto.setMessage(e.toString());
        }

        return studentDtoCommonDto;
    }

    @Override
    public CommonDto<StudentDto> deleteStudentById(Long id) {

        CommonDto<StudentDto> studentDtoCommonDto = new CommonDto<>();

        try {

            Optional<StudentEntity> optional = studentRepository.findById(id);

            StudentEntity entity = optional.get();

            studentRepository.delete(entity);

            studentDtoCommonDto.setMessage("Student deleted successfully");

        } catch (Exception e) {

            studentDtoCommonDto.setMessage(e.toString());
        }

        return studentDtoCommonDto;
    }
}