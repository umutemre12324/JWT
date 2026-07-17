package com.example.Starter.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.Starter.Model.RefreshToken;


@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long>{
    
    @Query("from RefreshToken r where r.refreshToken = :refreshToken")
    Optional<RefreshToken>  findByRefreshToken(String refreshToken);
}
