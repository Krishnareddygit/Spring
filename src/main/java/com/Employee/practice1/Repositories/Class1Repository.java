package com.Employee.practice1.Repositories;

import com.Employee.practice1.Models.Class1;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Class1Repository extends JpaRepository<Class1, Integer> {
}
