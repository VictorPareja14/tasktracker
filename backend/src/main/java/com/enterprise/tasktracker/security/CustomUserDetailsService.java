package com.enterprise.tasktracker.security;

import com.enterprise.tasktracker.model.UserEntity;
import com.enterprise.tasktracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    @NullMarked
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        String normalizedUsername =
                username.trim().toLowerCase(Locale.ROOT);

        UserEntity user = userRepository.findByUsername(normalizedUsername)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + normalizedUsername));
        return new CustomUserDetails(user);
    }
}