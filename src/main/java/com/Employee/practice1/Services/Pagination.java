package com.Employee.practice1.Services;

import com.Employee.practice1.Models.Employee;
import com.Employee.practice1.Repositories.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Pagination {

    private final EmployeeRepository employeeRepository;
    public Pagination(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    int pageSize = 2;

    public List<Employee> getEmployeesList(int pageNo) {

        int start = (pageNo-1)*pageSize;
        int end = pageNo*pageSize;
        return employeeRepository.getEmployeesByPage(start, end);
    }
}
