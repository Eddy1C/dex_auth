package org.eddytucubal.dex_auth.dominio.dto;

public record RegisterRequestDto(
        String nombre,
        String apellido,
        String correo,
        String contrasenia,
        String fecha_creacion,
        String fecha_nacimiento,
        String genero_usuario,
        String passwordEncriptada,
        String keyUser
) {

}
