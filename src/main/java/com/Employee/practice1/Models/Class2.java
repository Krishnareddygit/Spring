package com.Employee.practice1.Models;

import jakarta.persistence.*;

@Entity
public class Class2 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @OneToOne
    private Class1 class1;


}
