package com.example.studentManager.controller;

import com.example.studentManager.model.School;
import com.example.studentManager.model.Student;
import com.example.studentManager.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class StudentController {
    @Autowired
    public StudentService service;

    @GetMapping("/api/")
    public ResponseEntity<List<String>> getAll(){
        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);
    }
    @GetMapping("/api/{school}/")
    public ResponseEntity<List<Student>> getStds(@PathVariable String school){
        return new ResponseEntity<>(service.getStds(school),HttpStatus.OK);
    }
    @GetMapping("/api/identity:{id}/")
    public ResponseEntity<Student>getStudent(@PathVariable int id){
        Student std=service.getById(id);
        if(std!=null) {
            return new ResponseEntity<>(std, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/api/{school}/{id}/")
    public ResponseEntity<Student>getStudent(@PathVariable int id,@PathVariable String school){
        Student std=service.getByRoll(id,school);
        if(std!=null) {
            return new ResponseEntity<>(std, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/api/{school}/{subject}")
    public ResponseEntity<List<Student>> getStdBySub(@PathVariable String subject, @PathVariable String school){
        return new ResponseEntity<>(service.getBySub(subject,school),HttpStatus.OK);
    }

    @GetMapping("/api/{school}/{symbol}/{marks}")
    public ResponseEntity<List<Student>> getStdByMarks(@PathVariable int marks,@PathVariable String symbol, @PathVariable String school){
        return new ResponseEntity<>(service.getByMarks(marks,symbol,school),HttpStatus.OK);
    }
    @PostMapping("/api/addstudent")
    public ResponseEntity<?> addStudent(@RequestBody Student student){
        try{
            Student std=service.addStudent(student);
            return new ResponseEntity<>(std,HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PostMapping("/api/register")
    public ResponseEntity<?> addSchool(@RequestBody School school){
        try{
            School sch=service.addSchool(school);
            return new ResponseEntity<>(sch,HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/api/{id}")
    public ResponseEntity<String> update(@PathVariable int id, @RequestBody Student student){
        Student std=service.updateStudent(id,student);
        if(std!=null){
            return new ResponseEntity<>("Updated",HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Failed",HttpStatus.BAD_REQUEST);
        }

    }
    @DeleteMapping("/api/{id}")
    public ResponseEntity<String> delete(@PathVariable int id){
        Student std=service.getById(id);
        if (std!=null){
            service.deleteStudent(id);
            return new ResponseEntity<>("Deleted",HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Product Not Found",HttpStatus.NOT_FOUND);
        }
    }

}
