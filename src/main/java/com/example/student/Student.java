package com.example.student;

import jakarta.validation.constraints.*;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message="Name is required")
    private String name;
    
    @NotBlank(message="Email is required")
    @Email(message="Email should be valid")
    @Column(unique=true)
    private String email;

    @NotBlank(message="Course  is required")
    private String course;

    @Min(value=0,message="marks cannot be less than 0")
    @Max(value=100,message="marks cannot be greater than 100")
    private int marks;

    public Long getId() { 
        return id; 
    }
    public void setId(Long id) { 
        this.id = id;
     }
    public String getName() { 
        return name;
     }
    public void setName(String name) {
         this.name = name;
         }
    public String getEmail() {
         return email;
         }
    public void setEmail(String email) {
         this.email = email; 
        }
    public String getCourse() {
         return course; 
        }
    public void setCourse(String course) {
         this.course = course;
         }
    public int getMarks(){
            return marks;
         }
    public void setMarks(int marks){
        this.marks = marks;
    }
}