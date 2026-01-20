package com.Employee.practice1.Models;

import jakarta.persistence.*;

@Entity
public class Class3 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @ManyToOne
    private Class1 class1;

}
