package com.zidio.repository;

import com.zidio.entity.LogoutToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogoutTokenRepository extends JpaRepository<LogoutToken, Long> {
    boolean existsByToken(String token);
}
