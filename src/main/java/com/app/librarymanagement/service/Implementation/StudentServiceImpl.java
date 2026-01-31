package com.app.librarymanagement.service.Implementation;

import com.app.librarymanagement.Enums.Status;
import com.app.librarymanagement.dto.StudentDTO;
import com.app.librarymanagement.model.Card;
import com.app.librarymanagement.model.Student;
import com.app.librarymanagement.repository.StudentRepository;
import com.app.librarymanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student addStudent(StudentDTO studentDTO) throws ParseException {

        Student student = new Student();
        student.setName(studentDTO.getName());
        student.setAge(studentDTO.getAge());
        student.setDepartment(studentDTO.getDepartment());
        student.setMobNo(studentDTO.getMobNo());

        // create card
        Card card = new Card();
        card.setCardStatus(Status.ACTIVATED);

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        Date expiry = format.parse(LocalDate.now().plusYears(4).toString());

        card.setExpiryDate(expiry);
        card.setStudent(student);

        student.setCard(card);

        return studentRepository.save(student);



    }

    @Override
    public Student findStudent(int id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student updateMobile(String mobile, int id) {
        Student student = findStudent(id);
        student.setMobNo(mobile);
        return studentRepository.save(student);
    }

    @Override
    public String deletebyId(int id) {
        studentRepository.deleteById(id);
        return "Student deleted";
    }
}











//package com.app.librarymanagement.Implementation;
//
//import com.app.librarymanagement.Enums.Status;
//import com.app.librarymanagement.model.Card;
//import com.app.librarymanagement.model.Student;
//import com.app.librarymanagement.repository.StudentRepository;
//import com.app.librarymanagement.service.StudentService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.text.ParseException;
//import java.text.SimpleDateFormat;
//import java.time.LocalDate;
//import java.util.Date;
//import java.util.List;
//
//@Service
//public class StudnetServiceImple implements StudentService {
//    @Autowired
//    StudentRepository studentRepository;
//
//    public StudnetServiceImple() {
//        super();
//    }
//
//
//    @Override
//    public String addStudent(Student studentData) throws ParseException {
//        Student student = new Student();
//        student.setAge(studentData.getAge());
//        student.setName(studentData.getName());
//        student.setDepartment(studentData.getDepartment());
//        student.setMobNo(studentData.getMobNo());
//        Card card = new Card();
//        card.setCardStatus(Status.ACTIVATED);
//        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
//        Date date = format.parse(LocalDate.now().plusYears(4).toString());
//        card.setExpiryDate(date);
//        card.setStudent(student);
//        student.setCard(card);
//        studentRepository.save(student);
//        return "Student added successfully";
//    }
//
//
//    @Override
//    public Student findStudent(int id) {
//        return null;
//    }
//
//    @Override
//    public List<Student> findAll() {
//        return List.of();
//    }
//
//    @Override
//    public Student updateMobile(String mobile, int id) {
//        return null;
//    }
//
//}
