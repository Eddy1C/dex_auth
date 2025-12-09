package org.eddytucubal.dex_auth.dominio.dto;

public record LoginResponseDto (
        Long id,
        String username,
        String email,
        String token){
}
