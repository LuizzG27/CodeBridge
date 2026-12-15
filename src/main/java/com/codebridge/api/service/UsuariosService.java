package com.codebridge.api.service;

import com.codebridge.api.database.model.UsuariosModel;
import com.codebridge.api.database.repository.UsuariosRepository;
import com.codebridge.api.dto.UsuariosRequestDTO;
import com.codebridge.api.dto.UsuariosResponseDTO;
import com.codebridge.api.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuariosService {

    private final UsuariosRepository usuariosRepository;

    public UsuariosResponseDTO createUsuario(UsuariosRequestDTO dto) {
        if (usuariosRepository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Este e-mail já está cadastrado!");
        }

        UsuariosModel novoUsuario = UsuariosModel.builder()
                .nome(dto.getNome())
                .email(dto.getEmail())
                .senha(dto.getSenha())
                .tipo(dto.getTipo())
                .bio(dto.getBio())
                .habilidades(dto.getHabilidades())
                .build();

        UsuariosModel salvo = usuariosRepository.save(novoUsuario);
        return UsuariosResponseDTO.fromEntity(salvo);
    }

    public List<UsuariosResponseDTO> findAll() {
        return usuariosRepository.findAll()
                .stream()
                .map(UsuariosResponseDTO::fromEntity)
                .toList();
    }

    public UsuariosResponseDTO findById(Integer id) {
        UsuariosModel usuario = usuariosRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado!"));
        return UsuariosResponseDTO.fromEntity(usuario);
    }

    public UsuariosResponseDTO updateUsuario(Integer id, UsuariosRequestDTO dto) {
        UsuariosModel usuario = usuariosRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado!"));

        if (!usuario.getEmail().equals(dto.getEmail()) && usuariosRepository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Este e-mail já está em uso por outro usuário!");
        }

        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setSenha(dto.getSenha());
        usuario.setTipo(dto.getTipo());
        usuario.setBio(dto.getBio());
        usuario.setHabilidades(dto.getHabilidades());

        return UsuariosResponseDTO.fromEntity(usuariosRepository.save(usuario));
    }

    public void deleteUsuario(Integer id) {
        UsuariosModel usuario = usuariosRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado!"));
        usuariosRepository.delete(usuario);
    }
}