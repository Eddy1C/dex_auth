package org.eddytucubal.dex_auth.dominio.dto;

public record LoginRequestDto(
        String email,
        String password
) {
}
