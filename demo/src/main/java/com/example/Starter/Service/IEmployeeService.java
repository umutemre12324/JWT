package com.example.Starter.Service;

import com.example.Starter.Dto.DtoEmployee;

public interface IEmployeeService {


    DtoEmployee findByIdEmployee(Long id);

}
