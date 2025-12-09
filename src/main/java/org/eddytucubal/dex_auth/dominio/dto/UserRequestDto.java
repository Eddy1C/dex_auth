package org.eddytucubal.dex_auth.dominio.dto;

public record UserRequestDto(
        String username,
        String email,
        String passwordEncriptada,
        String keyUser
) {
}
