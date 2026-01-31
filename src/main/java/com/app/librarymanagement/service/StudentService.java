package com.app.librarymanagement.service;

import com.app.librarymanagement.dto.StudentDTO;
import com.app.librarymanagement.model.Student;

import java.text.ParseException;
import java.util.List;

public interface StudentService {

    Student addStudent(StudentDTO studentDTO) throws ParseException;

    Student findStudent(int id);

    List<Student> findAll();

    Student updateMobile(String mobile, int id);

    public String deletebyId(int id);
}




