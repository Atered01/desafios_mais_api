package eniac.academy.service;

import eniac.academy.dto.candidatura.AvaliacaoDTO;
import eniac.academy.dto.candidatura.CandidaturaRequestDTO;
import eniac.academy.dto.candidatura.CandidaturaResponseDTO;
import eniac.academy.models.candidatura.CandidaturaDesafio;
import eniac.academy.models.candidatura.StatusCandidatura;
import eniac.academy.models.desafio.DesafioMvp;
import eniac.academy.models.usuario.Usuario;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class CandidaturaService {

    @Inject
    NotificacaoService notificacaoService;

    @Transactional
    public CandidaturaResponseDTO criar(CandidaturaRequestDTO dto, Integer alunoId) {
        Usuario aluno = Usuario.findById(alunoId);
        if (aluno == null) throw new NotFoundException("Aluno não encontrado");

        DesafioMvp desafio = DesafioMvp.findById(dto.desafioId());
        if (desafio == null) throw new NotFoundException("Desafio não encontrado");

        // Verifica se já existe candidatura deste aluno para este desafio
        boolean existe = CandidaturaDesafio.count("aluno.id = ?1 and desafio.id = ?2", alunoId, dto.desafioId()) > 0;
        if (existe) {
            throw new BadRequestException("Você já se candidatou para este desafio.");
        }

        CandidaturaDesafio candidatura = new CandidaturaDesafio();
        candidatura.aluno = aluno;
        candidatura.desafio = desafio;
        candidatura.textoMotivacao = dto.textoMotivacao();
        candidatura.linkVideoPitch = dto.linkVideoPitch();
        candidatura.status = StatusCandidatura.pendente;

        candidatura.persist();

        return new CandidaturaResponseDTO(candidatura);
    }

    @Transactional
    public CandidaturaResponseDTO avaliar(Long candidaturaId, AvaliacaoDTO avaliacao) {
        CandidaturaDesafio candidatura = CandidaturaDesafio.findById(candidaturaId);
        if (candidatura == null) throw new NotFoundException("Candidatura não encontrada");

        // Atualiza dados
        candidatura.status = avaliacao.novoStatus();
        candidatura.feedbackAdmin = avaliacao.feedback();

        // Dispara Notificações AUTOMATICAMENTE
        Usuario aluno = candidatura.aluno;
        String nomeDesafio = candidatura.desafio.titulo;

        if (candidatura.status == StatusCandidatura.aprovado) {
            notificacaoService.notificarCandidaturaAceita(aluno, nomeDesafio);
        } else if (candidatura.status == StatusCandidatura.rejeitado) {
            notificacaoService.notificarCandidaturaRejeitada(aluno, nomeDesafio);
        }

        if (avaliacao.feedback() != null && !avaliacao.feedback().isBlank()) {
            notificacaoService.notificarFeedback(aluno, nomeDesafio, avaliacao.feedback());
        }

        return new CandidaturaResponseDTO(candidatura);
    }

    public List<CandidaturaResponseDTO> listarMinhas(Integer alunoId) {
        return CandidaturaDesafio.find("aluno.id", Sort.descending("dataCandidatura"), alunoId)
                .stream()
                .map(c -> new CandidaturaResponseDTO((CandidaturaDesafio) c))
                .collect(Collectors.toList());
    }

    public List<CandidaturaResponseDTO> listarPorDesafio(Integer desafioId) {
        return CandidaturaDesafio.find("desafio.id", Sort.descending("dataCandidatura"), desafioId)
                .stream()
                .map(c -> new CandidaturaResponseDTO((CandidaturaDesafio) c))
                .collect(Collectors.toList());
    }
}
