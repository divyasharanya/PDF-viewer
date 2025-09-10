package com.example.amigocode.StudentController;

import com.example.amigocode.StudentModel.Student_Model;
import com.example.amigocode.StudentService.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("student")
@CrossOrigin(origins = "*") // Allow requests from frontend
public class StudentController {
    @Autowired
    StudentService service;
    @GetMapping("login")

    public ResponseEntity<?> checkStudent(@RequestParam String email, @RequestParam String password) {
        try {
            Student_Model student = service.checkStudent(email, password);
            if (student != null) {
                return new ResponseEntity<>(student, HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Student not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @PostMapping("signIn")
    public ResponseEntity<String> studentSingIn(@RequestBody  Student_Model student){
      try{
          Student_Model one= service.studentSingIn(student);
          if(one==null){
              return new ResponseEntity<>("failed", HttpStatus.NOT_FOUND);
          }
          return new ResponseEntity<>("registered Sucessfully",HttpStatus.OK);
      }catch(Exception e){
          e.printStackTrace();
      }
      return new ResponseEntity<>("Failed",HttpStatus.INTERNAL_SERVER_ERROR);

    }
}
