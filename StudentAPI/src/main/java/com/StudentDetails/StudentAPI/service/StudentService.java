package com.StudentDetails.StudentAPI.service;

import com.StudentDetails.StudentAPI.Entity.Student;
import com.StudentDetails.StudentAPI.dto.MyStudent;
import com.StudentDetails.StudentAPI.repository.StudentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Struct;
import java.util.List;

@Service
public class StudentService {
   @Autowired
    private StudentRepository sr;
    @Autowired
    private  ModelMapper mm;

    public List<MyStudent> getAllStudent(){
        List<Student> students=sr.findAll();
       List <MyStudent> myStudents=students
                .stream()
                .map(student ->mm.map(student,MyStudent.class))
                .toList();
       return myStudents;
    }

    public MyStudent getStudentById(Long Id){
        Student s=sr.findById(Id).orElseThrow(()->new IllegalArgumentException("Id not found"));
        return mm.map(s,MyStudent.class);//ModelMapper ak library h jo ak type ka object ko dusre type k object m convert karta h but same field
    }

    public MyStudent addStudent(MyStudent ms){
        Student s=mm.map(ms,Student.class);
        Student result=sr.save(s);
        System.out.println("out-------------------");
        return mm.map(result,MyStudent.class);

    }

    public void deleteById(Long id){
        if(!sr.existsById(id)){
            throw new IllegalArgumentException("Id Not found");
        }
        sr.deleteById(id);
    }

    public MyStudent updateStudent(Long id,MyStudent ms){
        Student s=sr.findById(id).orElseThrow(()->new IllegalArgumentException("Id not found"));
        s.setName(ms.getName());
        s.setEmail(ms.getEmail());
        s.setAddress(ms.getAddress());
        s.setPhone(ms.getPhone());
        s=sr.save(s);
        return mm.map(s,MyStudent.class);
    }
}
