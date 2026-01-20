package com.Employee.practice1.Repositories;

import com.Employee.practice1.Models.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.support.Repositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

//    @Query("SELECT e FROM Employee e WHERE e.department = :department")
//    public List<Employee> findByDepartment(@Param("department") String department);

    public List<Employee> findByName(@Param("name") String name);
    public List<Employee> findByDepartment(@Param("department") String department);

    @Query(value = "select * from employee as e where e.name = :name",nativeQuery = true)
    public List<Employee> findByNameNativeQuery(@Param("name") String name);

    @Query(value = "select * from employee as e where e.department = :department", nativeQuery = true)
    public List<Employee> findByDepartmentNativeQuery(@Param("department") String department);

    @Query(value = "select * from employee limit :end offset :start ", nativeQuery = true)
    public List<Employee> getEmployeesByPage(@Param("start") int start,@Param("end") int end);

}
