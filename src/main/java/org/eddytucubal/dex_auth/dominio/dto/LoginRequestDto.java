package org.eddytucubal.dex_auth.dominio.dto;

public record LoginRequestDto(
    String username,
    String email,
    String password
) {
}
