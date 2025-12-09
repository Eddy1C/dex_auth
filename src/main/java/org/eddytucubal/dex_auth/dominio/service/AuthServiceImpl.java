package org.eddytucubal.dex_auth.dominio.service;

import lombok.RequiredArgsConstructor;
import org.eddytucubal.dex_auth.client.UserClient;
import org.eddytucubal.dex_auth.dominio.dto.*;
import org.eddytucubal.dex_auth.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{

    private final UserClient userClient;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public LoginResponseDto login(LoginRequestDto dto) {

        UserResponseDto user = userClient.obtenerPorEmail(dto.email());

        if (!passwordEncoder.matches(dto.password(), user.passwordEncriptada())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        String token = jwtService.generarToken(user);

        return new LoginResponseDto(
                user.id(),
                user.nombre(),
                user.correo(),
                token
        );
    }

    @Override
    public RegisterResponseDto register(RegisterRequestDto dto) {

        String passwordEncriptada = passwordEncoder.encode(dto.contrasenia());

        // key_user generado automáticamente
        String keyUser = UUID.randomUUID().toString();

        RegisterRequestDto dtoDB = new RegisterRequestDto(
                dto.nombre(),
                dto.apellido(),
                dto.correo(),
                dto.contrasenia(),
                dto.fecha_creacion(),
                dto.fecha_nacimiento(),
                dto.genero_usuario(),
                passwordEncriptada,
                keyUser
        );

        UserResponseDto userGuardado = userClient.crearUsuario(dtoDB);

        return new RegisterResponseDto(
                userGuardado.nombre(),
                userGuardado.correo(),
                "Usuario registrado exitosamente"
        );
    }
}
