package eniac.academy.dto.notificacao;

import eniac.academy.models.notificacao.Notificacao;
import eniac.academy.models.notificacao.TipoNotificacao;

import java.time.LocalDateTime;

public record NotificacaoResponseDTO(
        Integer id,
        String titulo,
        String mensagem,
        boolean lida,
        LocalDateTime dataCriacao,
        String linkDestino,
        TipoNotificacao tipo
) {
    public NotificacaoResponseDTO(Notificacao n) {
        this(n.id, n.titulo, n.mensagem, n.lida, n.dataCriacao, n.linkDestino, n.tipo);
    }
}