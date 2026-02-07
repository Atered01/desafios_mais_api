package eniac.academy.dto.candidatura;

import jakarta.validation.constraints.NotNull;

public record CandidaturaRequestDTO(@NotNull(message = "O ID do desafio é obrigatório")
                                    Integer desafioId,
                                    String textoMotivacao,
                                    String linkVideoPitch) {
}
