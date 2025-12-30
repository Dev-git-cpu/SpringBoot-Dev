package com.Dev.LearnSpring.service;

import com.Dev.LearnSpring.dto.EmployeeDTO;
import com.Dev.LearnSpring.entity.Employee;
import com.Dev.LearnSpring.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    @Autowired
    EmployeeRepository employeeRepository;
    public EmployeeDTO getEmployee(Integer id){
        // Bussiness Logic
        Employee employee = employeeRepository.getEmployee(id);
        EmployeeDTO employeeDTO = new EmployeeDTO();
        return employeeDTO.EmployeeMapper(employee);
    }

}
