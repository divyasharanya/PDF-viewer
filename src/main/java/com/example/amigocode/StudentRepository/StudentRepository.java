package com.example.amigocode.StudentRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.amigocode.StudentModel.Student_Model;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
@Repository
public interface StudentRepository extends JpaRepository<Student_Model,Long> {

    @Query("SELECT stu FROM Student_Model stu WHERE stu.email = :email AND stu.password = :password")
    Student_Model findByPass(@Param("email") String email, @Param("password") String password);

}
