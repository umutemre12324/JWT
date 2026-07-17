package com.example.Starter.Controller;

import com.example.Starter.Dto.DtoEmployee;


public interface IEmployeeController {

    DtoEmployee findEmployeeById(Long id);

}