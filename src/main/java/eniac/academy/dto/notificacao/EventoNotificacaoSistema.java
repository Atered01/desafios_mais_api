package eniac.academy.dto.notificacao;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record EventoNotificacaoSistema(String titulo,
                                       String mensagem) {
}
