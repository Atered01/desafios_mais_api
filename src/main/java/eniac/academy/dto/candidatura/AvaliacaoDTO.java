package eniac.academy.dto.candidatura;

import eniac.academy.models.candidatura.StatusCandidatura;
import jakarta.validation.constraints.NotNull;

public record AvaliacaoDTO(@NotNull StatusCandidatura novoStatus,
                           String feedback) {
}
