package com.example.Starter.Service.IMPL;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Starter.Dto.DtoUser;
import com.example.Starter.Model.RefreshToken;
import com.example.Starter.Model.User;
import com.example.Starter.Repository.RefreshTokenRepository;
import com.example.Starter.Repository.UserRepository;
import com.example.Starter.Service.IAuthService;
import com.example.Starter.jwt.AuthRequest;
import com.example.Starter.jwt.AuthRespond;
import com.example.Starter.jwt.JwtService;

@Service
public class AuthService implements IAuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationProvider authenticationProvider;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    private RefreshToken CreateRefreshToken(User user){

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setRefreshToken(UUID.randomUUID().toString());
        refreshToken.setExpireDate(new Date(System.currentTimeMillis()+1000*60*60*4));
        refreshToken.setUser(user);

        return refreshToken;


    }

    @Override
    public DtoUser register(AuthRequest request){
        User user = new User();
        DtoUser dtoUser = new DtoUser();

        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        User savedUser= userRepository.save(user);

        BeanUtils.copyProperties(savedUser, dtoUser);


        return dtoUser;
    }

    @Override
    public AuthRespond authenticate(AuthRequest request){

        try {
            UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = 
            new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword());
            authenticationProvider.authenticate(usernamePasswordAuthenticationToken);

           Optional<User> optionalUser =userRepository.findByUsername(request.getUsername());
           String accessToken=  jwtService.generateToken(optionalUser.get()); 
           
           RefreshToken refreshToken= CreateRefreshToken(optionalUser.get());
           refreshTokenRepository.save(refreshToken);

          return new AuthRespond(accessToken,refreshToken.getRefreshToken());    
           
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    

}
