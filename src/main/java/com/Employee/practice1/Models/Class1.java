package com.Employee.practice1.Models;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Class1 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @OneToOne
    private Class2 class2;

    @OneToMany(mappedBy = "class1", cascade = CascadeType.ALL)
    private List<Class3> class3;

    @ManyToMany(cascade = CascadeType.ALL)
    private List<Class4> class4;
}
