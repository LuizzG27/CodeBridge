package com.codebridge.api.database.repository;

import com.codebridge.api.database.model.PropostasModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PropostasRepository extends JpaRepository<PropostasModel, Integer> {
    List<PropostasModel> findByProjetoId(Integer projetoId);
    List<PropostasModel> findByFreelancerId(Integer freelancerId);
}