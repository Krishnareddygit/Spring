package com.Employee.practice1.Services;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
@Lazy
public class LazyLoadedService {

    public LazyLoadedService() {
        System.out.println("Lazy loaded service created");
    }

    @PostConstruct
    public void init() {
        System.out.println("this is the post construct method");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("this is the pre destroy method");
    }
}
