package org.eddytucubal.dex_auth.dominio.dto;

public record UserResponseDto
        (Long id,
         String nombre,
         String correo,
         String passwordEncriptada,
         String keyUser
        ){
}
