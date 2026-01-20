package com.Employee.practice1.Services;

import org.springframework.stereotype.Component;

@Component
public class DemoComponent {

    int x;
    String name;

    public DemoComponent(int x, String name){
        this.x = x;
        this.name = name;
    }
}
