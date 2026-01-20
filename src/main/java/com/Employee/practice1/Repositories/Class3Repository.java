package com.Employee.practice1.Repositories;

import com.Employee.practice1.Models.Class3;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Class3Repository extends JpaRepository<Class3, Integer> {
}
