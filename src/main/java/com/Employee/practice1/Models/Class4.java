package com.Employee.practice1.Models;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Class4 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @ManyToMany
    private List<Class1> class1;
}
