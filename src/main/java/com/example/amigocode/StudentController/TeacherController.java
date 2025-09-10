package com.example.amigocode.StudentController;

import com.example.amigocode.StudentModel.Questions;
import com.example.amigocode.StudentModel.Student_Model;
import com.example.amigocode.StudentModel.TeacherModel;
import com.example.amigocode.StudentService.TeacherServer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping("teacher")
public class TeacherController {
    private final String clgPassword = "Rk@9000071104";

    @Autowired
    TeacherServer server;

    @GetMapping("login")
    public ResponseEntity<?> teacherLogin(@RequestParam String email,@RequestParam  String password){
        try{
            TeacherModel one = server.checkTeacher(email,password);
            if(one==null){
                return new ResponseEntity<>("data not found",HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>("data found", HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>("Error occured", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PostMapping("/signIn")
    public ResponseEntity<?>  sighIn(@RequestBody TeacherModel model){
        try{
            if("Rk@9000071104".equals(model.getClgPass())) {
                TeacherModel a = server.addTeaccher(model);
                if (a == null) {
                    return new ResponseEntity<>(a, HttpStatus.NOT_FOUND);
                }
                return new ResponseEntity<>(a, HttpStatus.OK);
            }
        }catch(Exception e ){
            e.printStackTrace();
        }
        return new ResponseEntity<>("College password mismatch", HttpStatus.FORBIDDEN);

    }
    @GetMapping("getStudents")
    public ResponseEntity<?> getStudent(){
        return server.getStudent();
    }
    @GetMapping("getStudentById/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable long id){
        return server.getStudentById(id);
    }
}
