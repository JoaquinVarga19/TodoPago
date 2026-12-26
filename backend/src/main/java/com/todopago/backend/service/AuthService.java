package com.todopago.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import com.todopago.backend.repository.UsuarioRepository;
import com.todopago.backend.security.CustomUserDetailsService;
import com.todopago.backend.dto.AuthResponse;
import com.todopago.backend.dto.RegistroRequest;
import com.todopago.backend.dto.LoginRequest;
import com.todopago.backend.model.Usuario;
import org.springframework.security.core.userdetails.UserDetails;
import com.todopago.backend.security.JwtService;

/**
 * Servicio de autenticación que maneja el registro y el inicio de sesión de los usuarios.
 * Este servicio utiliza el repositorio de usuarios, el codificador de contraseñas,
 * el servicio JWT y el administrador de autenticación para realizar sus operaciones.
 */
@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService userDetailsService;
        
        public AuthService(
            UsuarioRepository usuarioRepository, 
            PasswordEncoder passwordEncoder, 
            JwtService jwtService,
            AuthenticationManager authenticationManager, 
            CustomUserDetailsService userDetailsService
        ) {
            this.usuarioRepository = usuarioRepository;
            this.passwordEncoder = passwordEncoder;
            this.jwtService = jwtService;
            this.authenticationManager = authenticationManager;
            this.userDetailsService = userDetailsService;
        }

        public AuthResponse register(RegistroRequest request) {
            if (usuarioRepository.existsByEmail(request.email())) {
                throw new IllegalArgumentException("El email ya está registrado");
            }

            Usuario usuario = new Usuario();
            usuario.setEmail(request.email());
            usuario.setPassword(passwordEncoder.encode(request.password()));

            usuarioRepository.save(usuario);

            UserDetails userDetails = userDetailsService.loadUserByUsername(usuario.getEmail());
            String token = jwtService.generateToken(userDetails);

            return new AuthResponse(token, usuario.getEmail());
        }

        public AuthResponse login(LoginRequest request) {
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
            );

            Usuario usuario = usuarioRepository.findByEmail(request.email())
                .orElseThrow(() -> new IllegalArgumentException("Credenciales invalidas"));

            UserDetails userDetails = userDetailsService.loadUserByUsername(usuario.getEmail());
            String token = jwtService.generateToken(userDetails);

            return new AuthResponse(token, usuario.getEmail());
        }

}