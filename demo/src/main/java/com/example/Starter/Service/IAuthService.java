package com.example.Starter.Service;

import com.example.Starter.Dto.DtoUser;
import com.example.Starter.jwt.AuthRequest;
import com.example.Starter.jwt.AuthRespond;

public interface IAuthService {

    public DtoUser register(AuthRequest request);

    public AuthRespond authenticate(AuthRequest request);
}
