package org.eddytucubal.dex_auth.dominio.dto;

public record LoginResponseDto (
    String token,
    Long userId,
    String email,
    String rol
){
}
