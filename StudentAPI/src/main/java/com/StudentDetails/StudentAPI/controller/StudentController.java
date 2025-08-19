package com.StudentDetails.StudentAPI.controller;

import com.StudentDetails.StudentAPI.dto.MyStudent;
import com.StudentDetails.StudentAPI.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService ss;

    public StudentController(StudentService ss) {
        this.ss = ss;
    }
    @GetMapping
    public ResponseEntity<List<MyStudent>> getAllStudent(){
        try {
           List<MyStudent> ll=ss.getAllStudent();
           return new ResponseEntity<>(ll, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

   @GetMapping("/{Id}")
    public ResponseEntity<MyStudent> getStudentById(@PathVariable Long Id){
        try {
            MyStudent ms=ss.getStudentById(Id);
            return new ResponseEntity<>(ms, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @PostMapping
    public ResponseEntity<MyStudent> addStudent(@RequestBody MyStudent ms){
        try {
             MyStudent result=ss.addStudent(ms);
             System.out.println("-------------------------------------");
            return new ResponseEntity<>(result, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id){
        try {
              ss.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id,@RequestBody  MyStudent ms){
        try {
             MyStudent result=ss.updateStudent(id,ms);
            return new ResponseEntity<>(result,HttpStatus.OK);
        }
        catch (Exception e){
            System.out.println(e.getMessage()+"--------------------");
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

}
