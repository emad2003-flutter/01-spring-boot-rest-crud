package com.luv2code.demo.rest;
import com.luv2code.demo.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {
   private List<Student> students;

   // define @postconstruct to load the student data ... only once!
    @PostConstruct
    public void loadData()
    {
        students = new ArrayList<>();
        students.add(new Student("Emad","Mahgoub"));
        students.add(new Student("Mona","Mahgoub"));
        students.add(new Student("Hanan","Mahgoub"));
        students.add(new Student("Abo Azza","Mahgoub"));
    }

    // Define endpoint for "/students" - return a list of student
    @GetMapping("/students")
    public List<Student> getStudents() {
        return students;
    }

    // define endpoint "/students/{studentId}" - return student at index

    @GetMapping("/students/{studentId}")
    public  Student getStudent(@PathVariable int studentId)
    {
        // Just index into the list ... keep it simple for now
        
        // Check the studentID again list size
        if ((studentId >= students.size()) || (studentId < 0)) {
            throw  new StudentNotFoundException("Student id not found - " + studentId);
        }
        return  students.get(studentId);
    }

    // Add an exception handler using @ExceptionHandler

    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleException(StudentNotFoundException exc){
        // create a studentErrorResponse
        StudentErrorResponse error = new StudentErrorResponse();

        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());

        // return ResponseEntity
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND );
    }

    // Add another exception handler ... to catch my exception (catch all)
    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleException(Exception exc){
        // create a studentErrorResponse
        StudentErrorResponse error = new StudentErrorResponse();

        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());

        // return ResponseEntity
        return new ResponseEntity<>(error, HttpStatus.BAD_GATEWAY );
    }
}
