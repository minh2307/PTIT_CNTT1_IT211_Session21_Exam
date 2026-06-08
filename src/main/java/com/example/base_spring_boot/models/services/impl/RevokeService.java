package com.example.base_spring_boot.models.services.impl;

import com.example.base_spring_boot.models.repositories.RefreshTokenRepository;
import org.springframework.stereotype.Service;

@Service
public class RevokeService {
    private final RefreshTokenRepository refreshTokenRepository;

    public RevokeService(RefreshTokenRepository refreshTokenRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
    }

    public void revokeToken(String token) {
        refreshTokenRepository.findByToken(token).ifPresent(refreshTokenRepository::delete);
    }

}
