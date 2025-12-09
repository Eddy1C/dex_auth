package org.eddytucubal.dex_auth.dominio.service;

import org.eddytucubal.dex_auth.dominio.dto.*;

public interface AuthService {
    LoginResponseDto login(LoginRequestDto dto);

    RegisterResponseDto register(RegisterRequestDto dto);

    /*UserResponseDto obtenerPorEmail(String email);

    boolean validarToken(String token);*/
}