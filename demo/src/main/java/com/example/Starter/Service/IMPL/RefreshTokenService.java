package com.example.Starter.Service.IMPL;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Starter.Model.RefreshToken;
import com.example.Starter.Model.User;
import com.example.Starter.Repository.RefreshTokenRepository;
import com.example.Starter.Service.IRefreshTokenService;
import com.example.Starter.jwt.AuthRespond;
import com.example.Starter.jwt.JwtService;
import com.example.Starter.jwt.RefreshTokenRequest;

@Service
public class RefreshTokenService implements IRefreshTokenService{


    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Autowired
    private JwtService jwtService;


    public boolean isRefreshTokenExpired(Date expiredDate){
        return new Date().before(expiredDate);


    }

    public RefreshToken createRefreshToken(User user){

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(user);
        refreshToken.setRefreshToken(UUID.randomUUID().toString());
        refreshToken.setExpireDate(new Date(System.currentTimeMillis()+1000*60*60*4));

        return refreshToken;

    }


    @Override
    public AuthRespond refreshToken(RefreshTokenRequest request){

        Optional<RefreshToken> optional;
        optional = refreshTokenRepository.findByRefreshToken(request.getRefreshToken());

        if(optional.isEmpty()){

            System.out.println("RefreshToken geçersizdir:"+request.getRefreshToken());
        }

        RefreshToken refreshToken = optional.get();

        if (!isRefreshTokenExpired(refreshToken.getExpireDate())){
            System.out.println("RefreshToken expired olmuştur"+request.getRefreshToken());
            
        }

        String accessToken= jwtService.generateToken(refreshToken.getUser());
        RefreshToken refreshToken1= createRefreshToken(refreshToken.getUser());
        RefreshToken savedRefreshToken=refreshTokenRepository.save(refreshToken1);


        return new AuthRespond(accessToken, savedRefreshToken.getRefreshToken());
    }
    

}
