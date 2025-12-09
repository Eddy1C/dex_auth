package org.eddytucubal.dex_auth.dominio.dto;

public record AuthResponseDto
        (String token,
         UserResponseDto user
        ){
}
