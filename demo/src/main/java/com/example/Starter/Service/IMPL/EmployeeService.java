package com.example.Starter.Service.IMPL;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Starter.Dto.DtoDepartment;
import com.example.Starter.Dto.DtoEmployee;
import com.example.Starter.Model.Department;
import com.example.Starter.Model.Employee;
import com.example.Starter.Repository.EmployeeRepository;
import com.example.Starter.Service.IEmployeeService;

@Service
public class EmployeeService implements IEmployeeService{

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public DtoEmployee findByIdEmployee(Long id){
      DtoEmployee dtoEmployee = new DtoEmployee();
      DtoDepartment dtoDepartment = new DtoDepartment();
    
      Optional<Employee> optional=employeeRepository.findById(id);
      if(optional.isEmpty()){

        return null;
      }
      Employee employee = optional.get();
      Department department = employee.getDeparment();

      BeanUtils.copyProperties(employee,dtoEmployee);
      BeanUtils.copyProperties(department, dtoDepartment);

      dtoEmployee.setDepartment(dtoDepartment);

      return dtoEmployee;
      

    
    }


}
