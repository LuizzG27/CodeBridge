package com.codebridge.api.dto;

import com.codebridge.api.database.model.UsuariosModel;
import com.codebridge.api.database.model.enums.TipoUsuario;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuariosResponseDTO {

    private Integer id;
    private String nome;
    private String email;
    private TipoUsuario tipo;
    private String bio;
    private String habilidades;

    public static UsuariosResponseDTO fromEntity(UsuariosModel usuario) {
        return UsuariosResponseDTO.builder()
                .id(usuario.getId())
                .nome(usuario.getNome())
                .email(usuario.getEmail())
                .tipo(usuario.getTipo())
                .bio(usuario.getBio())
                .habilidades(usuario.getHabilidades())
                .build();
    }
}