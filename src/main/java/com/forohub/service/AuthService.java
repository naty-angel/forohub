package com.forohub.service;

import com.forohub.dto.AuthDtos;
import com.forohub.model.Role;
import com.forohub.model.User;
import com.forohub.model.enums.RoleName;
import com.forohub.repository.RoleRepository;
import com.forohub.repository.UserRepository;
import com.forohub.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager,
                       JwtService jwtService) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Transactional
    public void register(AuthDtos.RegisterRequest req) {
        if (userRepository.existsByUsername(req.username)) {
            throw new IllegalArgumentException("El usuario ya existe");
        }
        User u = new User(req.username, passwordEncoder.encode(req.password));
        Role userRole = roleRepository.findByName(RoleName.ROLE_USER)
                .orElseGet(() -> roleRepository.save(new Role(RoleName.ROLE_USER)));
        u.getRoles().add(userRole);
        userRepository.save(u);
    }

    public AuthDtos.AuthResponse login(AuthDtos.LoginRequest req) {
        var token = new UsernamePasswordAuthenticationToken(req.username, req.password);
        authenticationManager.authenticate(token);

        var user = userRepository.findByUsername(req.username).orElseThrow();
        String jwt = jwtService.generateToken(
                new org.springframework.security.core.userdetails.User(
                        user.getUsername(),
                        user.getPassword(),
                        java.util.Collections.emptyList()
                )
        );

        return new AuthDtos.AuthResponse(jwt);
    }

}
