package com.example.amigocode.StudentService;

import com.example.amigocode.StudentModel.Questions;
import com.example.amigocode.StudentModel.Student_Model;
import com.example.amigocode.StudentModel.TeacherModel;
import com.example.amigocode.StudentRepository.QuestionsRepository;
import com.example.amigocode.StudentRepository.StudentRepository;
import com.example.amigocode.StudentRepository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TeacherServer {

    @Autowired
    QuestionService qserver;
    @Autowired
    QuestionsRepository question_repo;
    @Autowired
    TeacherRepository repo;
    @Autowired
    StudentRepository student_repo;

    public TeacherModel checkTeacher(String email, String password) {
        return repo.findByPass(email, password);
    }

    public ResponseEntity<?> getStudent() {
        try {
            List<Student_Model> model = student_repo.findAll();
            if (model.isEmpty()) {
                return new ResponseEntity<>(new ArrayList<>(null), HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(model, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error occured", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<?> getStudentById(long id) {
        try {
            Student_Model model = student_repo.findById(id).orElse(null);
            if (model == null) {
                return new ResponseEntity<>("Student Not Found", HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(model, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new Exception("Internal Error"), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<?> addQuestion(Questions question) {
        return qserver.addQuestion(question);
    }

    public TeacherModel addTeaccher(TeacherModel model) {
       return repo.save(model);
    }
}
