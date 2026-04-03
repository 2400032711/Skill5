package com.spring.entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id = 101;
    private String name = "Dhanush";
    private String gender = "Male";

    @Autowired
    private Certification certification;

    public void display() {
        System.out.println(id + " " + name + " " + gender);
        System.out.println("Certification: " + certification);
    }
}