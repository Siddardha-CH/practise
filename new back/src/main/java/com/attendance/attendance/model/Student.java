package com.attendance.attendance.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table (name = "students")

public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank(message = "required")
    private String name;

    @NotBlank(message = "required")
    @Column(unique = true)
    private String rollNumber;

    @NotBlank(message = "required")
    @Email(message = "valid")
    @Column(unique = true)
    private String email;

    private String phone;
    private String department;
    private int year;

    public Student() {

    }

    //getters and setters

    public void setId(Long id) {
        this.id = id;
    }
    public Long getId() {
        return id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }
    public String getRollNumber() {
        return rollNumber;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getEmail() {
        return email;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getDepartment() {
        return department;
    }

    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public void  setYear(int year) {
        this.year = year;
    }
    public int getYear() {
        return year;
    }


}
