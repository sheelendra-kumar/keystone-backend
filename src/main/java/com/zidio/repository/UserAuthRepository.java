package com.zidio.repository;

import com.zidio.entity.UserAuth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserAuthRepository extends JpaRepository<UserAuth, Long>{
    Optional<UserAuth> findByUserEmail(String userEmail);

    Optional<UserAuth> findByUserName(String userName);

    boolean existsByUserEmail(String userEmail);

    boolean existsByUserName(String userName);
    Optional<UserAuth> findByResetToken(String resetToken);

}
