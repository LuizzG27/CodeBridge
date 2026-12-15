package com.codebridge.api.database.repository;

import com.codebridge.api.database.model.ProjetosModel;
import com.codebridge.api.database.model.enums.StatusProjeto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjetosRepository extends JpaRepository<ProjetosModel, Integer> {
    List<ProjetosModel> findByStatus(StatusProjeto status);
    List<ProjetosModel> findByClienteId(Integer clienteId);
}