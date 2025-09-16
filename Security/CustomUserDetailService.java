package com.Healthcare.MicroHealth.Security;

import com.Healthcare.MicroHealth.Model.User;
import com.Healthcare.MicroHealth.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collections;

@Service
public class CustomUserDetailService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // Find user by email
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        // Convert User to Spring Security UserDetails
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),                   // username
                user.getPassword(),                // password (BCrypt encoded)
                Collections.singleton(new SimpleGrantedAuthority("ROLE_" + user.getRole())) // roles
        );
    }
}
