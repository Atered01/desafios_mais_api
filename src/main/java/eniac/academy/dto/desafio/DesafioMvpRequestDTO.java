package eniac.academy.dto.desafio;

import eniac.academy.models.desafio.NivelDificuldade;

import java.time.LocalDateTime;

public record DesafioMvpRequestDTO(String titulo,
                                   int categoriaId,
                                   String nomeEmpresa,
                                   String descricaoCurta,
                                   String descricaoCompleta,
                                   NivelDificuldade nivel,
                                   Integer vagas,
                                   String recompensa,
                                   LocalDateTime prazoCandidatura) {
}

