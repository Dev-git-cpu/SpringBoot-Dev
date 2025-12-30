package com.Dev.LearnSpring.repository;

import com.Dev.LearnSpring.entity.Employee;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository {
    public Employee getEmployee(Integer id){
        return new Employee(1,"Dev","IT",22);

    }
}
