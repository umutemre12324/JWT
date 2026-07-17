package com.example.Starter.Controller;

import com.example.Starter.Dto.DtoUser;
import com.example.Starter.jwt.AuthRequest;
import com.example.Starter.jwt.AuthRespond;
import com.example.Starter.jwt.RefreshTokenRequest;

public interface IAutController {

    public DtoUser register(AuthRequest request);

    public AuthRespond authenticate(AuthRequest request);

    public AuthRespond refreshToken(RefreshTokenRequest request);
}
