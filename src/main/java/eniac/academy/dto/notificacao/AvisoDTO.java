package eniac.academy.dto.notificacao;

import jakarta.validation.constraints.NotBlank;

public record AvisoDTO(@NotBlank(message = "O título é obrigatório")
                       String titulo,

                       @NotBlank(message = "A mensagem é obrigatória")
                       String mensagem) {
}
