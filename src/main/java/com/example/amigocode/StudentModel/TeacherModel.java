package com.example.amigocode.StudentModel;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class TeacherModel {

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    @Id
    @GeneratedValue
    private long id;
    private String clgPass;
    private String email;
    private String password;
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getClgPass() {
        return clgPass;
    }

    public void setClgPass(String clgPass) {
        this.clgPass = clgPass;
    }

    public void setId(long id){
        this.id=id;
    }
    public long getId(){
        return this.id;
    }
    public void setPassword(String password){
        this.password=password;
    }
    public String getPassword(){
        return this.password;
    }

}
