package com.Employee.practice1.Controllers;

import com.Employee.practice1.Models.Employee;
import com.Employee.practice1.Services.Pagination;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PaginationController {

    private Pagination pagination;
    public PaginationController(Pagination pagination) {
        this.pagination = pagination;
    }

    @GetMapping("/getList/{page}")
    public List<Employee> getList(@PathVariable int page){
        return pagination.getEmployeesList(page);
    }
}
