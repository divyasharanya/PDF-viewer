package com.example.amigocode.StudentModel;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;

@Component
@Entity
public class Student_Model  {
    private String name;
    @Id
    @GeneratedValue
    private Long id;
    private String email;
    private String password;
    public Student_Model(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail(){return this.email;}
    public void setEmail(String email){this.email=email;}
    public void setPassword(String password){
        this.password=password;
    }
    public String getPassword(){
        return this.password;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return this.name;
    }
    public boolean isError() {
        return false;
    }
}
