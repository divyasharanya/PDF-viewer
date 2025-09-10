package com.example.amigocode.StudentRepository;

import com.example.amigocode.StudentModel.Student_Model;
import com.example.amigocode.StudentModel.TeacherModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<TeacherModel,Long> {
    @Query("SELECT t FROM TeacherModel t WHERE t.email = :email AND t.password = :password")
    TeacherModel findByPass(@Param("email") String email, @Param("password") String password);



}
