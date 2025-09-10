package com.example.amigocode.model;

import jakarta.persistence.*;

@Entity
public class DocumentLink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String semester;
    private String subject;
    private String unit;
    private String driveLink;

    public DocumentLink() {
    }

    public DocumentLink(String semester, String subject, String unit, String driveLink) {
        this.semester = semester;
        this.subject = subject;
        this.unit = unit;
        this.driveLink = driveLink;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getDriveLink() {
        return driveLink;
    }

    public void setDriveLink(String driveLink) {
        this.driveLink = driveLink;
    }
}
