package com.codebridge.api.database.repository;

import com.codebridge.api.database.model.UsuariosModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuariosRepository extends JpaRepository<UsuariosModel, Integer> {
    Optional<UsuariosModel> findByEmail(String email);
    boolean existsByEmail(String email);
}