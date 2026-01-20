package com.Employee.practice1.Configurations;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomBeans {

    @Bean
    public int returnInt(){
        return 139;
    }

    @Bean
    public String returnString(){
        return "Anirudh";
    }
}
