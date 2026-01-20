package com.Employee.practice1.Services;

import com.Employee.practice1.Models.Employee;
import com.Employee.practice1.Repositories.EmployeeRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        System.out.println("Employee Service Constructor");
        this.employeeRepository = employeeRepository;
    }

//    public EmployeeService() {
//        System.out.println("Employee Service default Constructor");
//    }


    public List<Employee> findEmployeeByName(String name) {
        return employeeRepository.findByName(name);
    }

    public List<Employee> findEmployeeByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }

    public List<Employee> findEmployeeByNameWithNativeSql(String name) {
        return employeeRepository.findByNameNativeQuery(name);
    }

    public List<Employee> findEmployeeByDepartmentWithNativeSql(String department) {
        return employeeRepository.findByDepartmentNativeQuery(department);
    }


    public List<Employee> getEmployeeDetails(){

        List<Employee> employeeList = new ArrayList<>();

        Optional<List<Employee>> employeeOptional = Optional.ofNullable(employeeRepository.findAll());

        if(employeeOptional.isPresent()){
            employeeList = employeeOptional.get();
        }
        else{
            System.out.println("Employee not found");
        }

        return employeeList;
    }


    public void addNewEmployee(Employee employee){
        try{
            employeeRepository.save(employee);
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }


    public Employee updateEmployee(Employee employee){
        try{
            employeeRepository.save(employee);
            return  employee;
        }  catch(Exception e){
            System.out.println(e.getMessage());
            return null;
        }
    }


    public void deleteEmployee(int employeeId){

        try{

            Employee employee = employeeRepository.getById(employeeId);

            employeeRepository.delete(employee);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }





    @Value("${app.department}")
    private String targetDepartment;

    public List<Employee> getEmployeesByDepartment(){
        List<Employee> employeeList = new ArrayList<>();

        employeeList = employeeRepository.findByDepartment(targetDepartment);
        return employeeList;
    }
}
