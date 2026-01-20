package com.Employee.practice1.Controllers;

import com.Employee.practice1.Models.Employee;
import com.Employee.practice1.Models.RandPerson;
import com.Employee.practice1.Services.EmployeeService;
import com.Employee.practice1.Services.LazyLoadedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    EmployeeService employeeService;
//    LazyLoadedService lazyLoadedService;
    public EmployeeController(EmployeeService employeeService) {
        System.out.println("Employee Controller Constructor");
        this.employeeService = employeeService;
//        this.lazyLoadedService = lazyLoadedService;
    }

    @GetMapping("/getemp/{name}")
    public List<Employee> getEmployee(@PathVariable("name") String name){
        return employeeService.findEmployeeByName(name);
    }

    @GetMapping("/getemp2/{name}")
    public List<Employee> getEmployee2(@PathVariable("name") String name){
        return employeeService.findEmployeeByNameWithNativeSql(name);
    }

    @GetMapping("/getdep/{dep}")
    public List<Employee> getEmployeeByDepartment(@PathVariable("dep") String dep){
        return employeeService.findEmployeeByDepartment(dep);
    }

    @GetMapping("/getdep2/{dep}")
    public List<Employee> getEmployeeByDepartment2(@PathVariable("dep") String dep){
        return employeeService.findEmployeeByDepartmentWithNativeSql(dep);
    }

    @PutMapping("/update")
    public Employee updateEmployee(@RequestBody Employee employee){
        return employeeService.updateEmployee(employee);
    }

    @DeleteMapping("/del/{id}")
    public void deleteEmployee(@PathVariable("id") int id){
        employeeService.deleteEmployee(id);
    }




    @GetMapping("/getEmp")
    public List<Employee> getEmp(){
        return employeeService.getEmployeeDetails();
    }

//    @Autowired
//    LazyLoadedService lazyLoadedService;

    @GetMapping("/tst1")
    public String getEmpname(@RequestParam String name){
        System.out.println(name);
        return name;
    }

    @GetMapping("/tst2")
    public String getEmpname2(@RequestParam(required = false) String name, @RequestParam String id){
        System.out.println(name);
        System.out.println(id);
        return name+"  "+id;
    }

    @GetMapping("/tst3/{name}")
    public String test3(@PathVariable(required = false) String name){
        return name;
    }

    @PostMapping("/lala")
    public RandPerson lala(@RequestBody RandPerson emp){
        return emp;
    }



    @PostMapping("/addEmp")
    public void addEmp(@RequestBody Employee employee){
        employeeService.addNewEmployee(employee);
    }

    @GetMapping("/deptTest")
    public List<Employee> getEmployeesByDepartment(){
        return employeeService.getEmployeesByDepartment();
    }

    @GetMapping("/getString")
    public ResponseEntity<String> getString(){
        return new ResponseEntity<>("sfsfsd", HttpStatus.OK);
    }

}
