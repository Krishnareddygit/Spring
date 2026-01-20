package com.Employee.practice1.Repositories;

import com.Employee.practice1.Models.Class2;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Class2Repository extends JpaRepository<Class2, Integer> {
}
