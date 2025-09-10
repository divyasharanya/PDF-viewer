package com.example.amigocode.StudentService;

import com.example.amigocode.StudentModel.Questions;
import com.example.amigocode.StudentRepository.QuestionsRepository;
import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class QuestionService {
    @Autowired
    QuestionsRepository qrepo;
    public ResponseEntity<?> addQuestion(Questions question){
        try{
            Questions one = qrepo.save(question);
            if(one==null){
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(one,HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(new Exception("Not found"),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
