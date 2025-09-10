package com.example.amigocode.StudentService;

import com.example.amigocode.StudentRepository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.amigocode.StudentModel.Student_Model;
@Service
public class StudentService {
    @Autowired
    StudentRepository student_repo;
    @Autowired
    Student_Model student;

    public Student_Model studentSingIn(Student_Model student){
       return student_repo.save(student);
    }

    public Student_Model checkStudent(String email, String password) {
        return student_repo.findByPass(email,password);
    }
}
