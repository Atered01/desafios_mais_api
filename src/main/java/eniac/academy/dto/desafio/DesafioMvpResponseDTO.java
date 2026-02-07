package eniac.academy.dto.desafio;

import eniac.academy.models.desafio.DesafioMvp;

import java.time.LocalDateTime;

public record DesafioMvpResponseDTO(int id,
                                    String titulo,
                                    String descricaoCurta,
                                    String descricaoCompleta,
                                    String imagemCapa,
                                    String nomeEmpresa,
                                    String status,
                                    String nivel,
                                    LocalDateTime dataCriacao
) {
    public DesafioMvpResponseDTO(DesafioMvp d) {
        this(
                d.id,
                d.titulo,
                d.descricaoCurta,
                d.descricaoCompleta,
                d.imagemCapa,
                d.nomeEmpresa,
                (d.status != null ? d.status.name() : null),
                (d.nivelDificuldade != null ? d.nivelDificuldade.name() : null),
                d.dataCriacao
        );
    }
}
