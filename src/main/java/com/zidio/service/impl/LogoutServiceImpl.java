package com.zidio.service.impl;

import com.zidio.entity.LogoutToken;
import com.zidio.jwt.JwtService;
import com.zidio.repository.LogoutTokenRepository;
import com.zidio.service.LogoutService;
import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class LogoutServiceImpl implements LogoutService {

    private final LogoutTokenRepository logoutTokenRepository;
    private final JwtService jwtService;

    @Override
    @Transactional
    public void logout(String token) {

        if (logoutTokenRepository.existsByToken(token)) {
            return;
        }

        Claims claims = jwtService.extractAllClaims(token);
        Date expiration = claims.getExpiration();

        OffsetDateTime expiresAt = expiration.toInstant()
                .atOffset(ZoneOffset.UTC);

        if (!expiresAt.isAfter(OffsetDateTime.now(ZoneOffset.UTC))) {
            throw new IllegalArgumentException("JWT token has expired");
        }

        LogoutToken logoutToken = LogoutToken.builder()
                .token(token)
                .expiresAt(expiresAt)
                .loggedOutAt(OffsetDateTime.now(ZoneOffset.UTC))
                .build();

        logoutTokenRepository.save(logoutToken);
    }
}