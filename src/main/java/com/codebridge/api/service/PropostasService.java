package com.codebridge.api.service;

import com.codebridge.api.database.model.ProjetosModel;
import com.codebridge.api.database.model.PropostasModel;
import com.codebridge.api.database.model.UsuariosModel;
import com.codebridge.api.database.model.enums.StatusProjeto;
import com.codebridge.api.database.model.enums.StatusProposta;
import com.codebridge.api.database.model.enums.TipoUsuario;
import com.codebridge.api.database.repository.ProjetosRepository;
import com.codebridge.api.database.repository.PropostasRepository;
import com.codebridge.api.database.repository.UsuariosRepository;
import com.codebridge.api.dto.PropostasRequestDTO;
import com.codebridge.api.dto.PropostasResponseDTO;
import com.codebridge.api.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PropostasService {

    private final PropostasRepository propostasRepository;
    private final ProjetosRepository projetosRepository;
    private final UsuariosRepository usuariosRepository;

    @Transactional
    public PropostasResponseDTO enviarProposta(PropostasRequestDTO dto) {
        ProjetosModel projeto = projetosRepository.findById(dto.getProjetoId())
                .orElseThrow(() -> new NotFoundException("Projeto não encontrado!"));

        if (projeto.getStatus() != StatusProjeto.ABERTO) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Este projeto não está mais aberto para propostas.");
        }

        UsuariosModel freelancer = usuariosRepository.findById(dto.getFreelancerId())
                .orElseThrow(() -> new NotFoundException("Freelancer não encontrado!"));

        if (freelancer.getTipo() != TipoUsuario.FREELANCER) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Apenas usuários do tipo FREELANCER podem enviar propostas.");
        }

        PropostasModel novaProposta = PropostasModel.builder()
                .valorProposto(dto.getValorProposto())
                .prazoEstimado(dto.getPrazoEstimado())
                .mensagem(dto.getMensagem())
                .status(StatusProposta.PENDENTE)
                .projeto(projeto)
                .freelancer(freelancer)
                .build();

        return PropostasResponseDTO.fromEntity(propostasRepository.save(novaProposta));
    }

    @Transactional(readOnly = true)
    public List<PropostasResponseDTO> listarPorProjeto(Integer projetoId) {
        if (!projetosRepository.existsById(projetoId)) {
            throw new NotFoundException("Projeto não encontrado!");
        }
        return propostasRepository.findByProjetoId(projetoId)
                .stream()
                .map(PropostasResponseDTO::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<PropostasResponseDTO> listarPorFreelancer(Integer freelancerId) {
        if (!usuariosRepository.existsById(freelancerId)) {
            throw new NotFoundException("Freelancer não encontrado!");
        }
        return propostasRepository.findByFreelancerId(freelancerId)
                .stream()
                .map(PropostasResponseDTO::fromEntity)
                .toList();
    }

    @Transactional
    public PropostasResponseDTO aceitarProposta(Integer propostaId, Integer clienteId) {
        PropostasModel propostaEscolhida = propostasRepository.findById(propostaId)
                .orElseThrow(() -> new NotFoundException("Proposta não encontrada!"));

        ProjetosModel projeto = propostaEscolhida.getProjeto();

        if (!projeto.getCliente().getId().equals(clienteId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Apenas o cliente dono do projeto pode aceitar uma proposta.");
        }

        if (projeto.getStatus() != StatusProjeto.ABERTO) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Este projeto já possui uma proposta aceita ou está encerrado.");
        }

        // Recusa todas as outras propostas do mesmo projeto
        List<PropostasModel> todasPropostas = propostasRepository.findByProjetoId(projeto.getId());
        for (PropostasModel p : todasPropostas) {
            if (!p.getId().equals(propostaId)) {
                p.setStatus(StatusProposta.RECUSADA);
            }
        }
        propostasRepository.saveAll(todasPropostas);

        // Aceita a proposta escolhida e atualiza o status do projeto
        propostaEscolhida.setStatus(StatusProposta.ACEITA);
        projeto.setStatus(StatusProjeto.EM_ANDAMENTO);
        projetosRepository.save(projeto);

        return PropostasResponseDTO.fromEntity(propostasRepository.save(propostaEscolhida));
    }

    @Transactional
    public void recusarProposta(Integer propostaId, Integer clienteId) {
        PropostasModel proposta = propostasRepository.findById(propostaId)
                .orElseThrow(() -> new NotFoundException("Proposta não encontrada!"));

        if (!proposta.getProjeto().getCliente().getId().equals(clienteId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Apenas o cliente dono do projeto pode recusar uma proposta.");
        }

        proposta.setStatus(StatusProposta.RECUSADA);
        propostasRepository.save(proposta);
    }

    @Transactional
    public void excluirProposta(Integer id) {
        PropostasModel proposta = propostasRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Proposta não encontrada!"));

        if (proposta.getStatus() == StatusProposta.ACEITA) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Não é possível excluir uma proposta já aceita.");
        }

        propostasRepository.delete(proposta);
    }
}