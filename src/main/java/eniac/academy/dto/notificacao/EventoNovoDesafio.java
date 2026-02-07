package eniac.academy.dto.notificacao;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record EventoNovoDesafio(Integer idDesafio,
                                String tituloDesafio) {
}
