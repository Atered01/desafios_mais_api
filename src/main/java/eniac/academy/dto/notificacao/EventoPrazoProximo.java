package eniac.academy.dto.notificacao;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection //Garante que não seja removido durante a compliação da imagem nativa
public record EventoPrazoProximo(Integer idDesafio,
                                 String tituloDesafio,
                                 int diasRestantes) {
}
