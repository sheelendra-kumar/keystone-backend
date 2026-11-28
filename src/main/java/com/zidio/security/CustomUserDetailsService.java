package com.zidio.security;

import com.zidio.entity.UserAuth;
import com.zidio.repository.UserAuthRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserAuthRepository userAuthRepository;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        UserAuth user = userAuthRepository.findByUserEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        Set<String> authorities = new HashSet<>();

        // Role
        authorities.add("ROLE_" + user.getRole().name());

        // Permissions
        RoleBasedPermissions
                .getPermissions(user.getRole())
                .forEach(permission -> authorities.add(permission.name()));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUserEmail())
                .password(user.getPassword())
                .authorities(authorities.toArray(new String[0]))
                .build();
    }
}