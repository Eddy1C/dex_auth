package org.eddytucubal.dex_auth.dominio.dto;

public record RegisterRequestDto(
    String username,
    String lastName,
    String email,
    String password
) {

}
