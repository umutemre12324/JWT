package com.example.Starter.Controller.IMPL;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Starter.Controller.IAutController;
import com.example.Starter.Dto.DtoUser;
import com.example.Starter.Service.IAuthService;
import com.example.Starter.Service.IRefreshTokenService;
import com.example.Starter.jwt.AuthRequest;
import com.example.Starter.jwt.AuthRespond;
import com.example.Starter.jwt.RefreshTokenRequest;

import jakarta.validation.Valid;



@RestController
public class RestAuthController implements IAutController{


    @Autowired
    private IAuthService authService;

    @Autowired
    private IRefreshTokenService refreshTokenService;

   
    @PostMapping(path="/register")
    @Override
    public DtoUser register(@Valid @RequestBody AuthRequest request){
        
        return authService.register(request);

    }

    @Override
    @PostMapping("/authenticate")
    public AuthRespond authenticate(@Valid @RequestBody AuthRequest request){

        return authService.authenticate(request);
    }

    @Override
    @PostMapping("/refreshToken")
    public AuthRespond refreshToken(@RequestBody RefreshTokenRequest request){

        return refreshTokenService.refreshToken(request);
    }
    

}
