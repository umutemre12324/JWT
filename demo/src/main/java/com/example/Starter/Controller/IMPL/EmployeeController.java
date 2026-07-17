package com.example.Starter.Controller.IMPL;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Starter.Controller.IEmployeeController;
import com.example.Starter.Dto.DtoEmployee;
import com.example.Starter.Service.IMPL.EmployeeService;


@RequestMapping("/rest/api")
@RestController
public class EmployeeController implements IEmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/get/{id}")
    @Override
    public DtoEmployee findEmployeeById(@PathVariable(name="id")Long id){

        return employeeService.findByIdEmployee(id);
    }
    

}
