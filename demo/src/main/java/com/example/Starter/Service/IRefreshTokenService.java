package com.example.Starter.Service;

import com.example.Starter.jwt.AuthRespond;
import com.example.Starter.jwt.RefreshTokenRequest;


public interface IRefreshTokenService {

    public AuthRespond refreshToken(RefreshTokenRequest request);

}
