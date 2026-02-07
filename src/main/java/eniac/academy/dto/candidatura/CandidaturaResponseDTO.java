package eniac.academy.dto.candidatura;

import eniac.academy.models.candidatura.CandidaturaDesafio;

import java.time.LocalDateTime;

public record CandidaturaResponseDTO(Integer id,
                                     Integer desafioId,
                                     String tituloDesafio,
                                     Integer alunoId,
                                     String nomeAluno,
                                     String textoMotivacao,
                                     String linkVideoPitch,
                                     String status,
                                     String feedbackAdmin,
                                     LocalDateTime dataCandidatura
) {
    public CandidaturaResponseDTO(CandidaturaDesafio c) {
        this(
                c.id,
                c.desafio.id,
                c.desafio.titulo,
                c.aluno.id,
                c.aluno.nome,
                c.textoMotivacao,
                c.linkVideoPitch,
                c.status.name(),
                c.feedbackAdmin,
                c.dataCandidatura
        );
    }
}