package eniac.academy.service;

import eniac.academy.dto.notificacao.EventoNotificacaoSistema;
import eniac.academy.dto.notificacao.EventoNovoDesafio;
import eniac.academy.dto.notificacao.EventoPrazoProximo;
import eniac.academy.dto.notificacao.NotificacaoResponseDTO;
import eniac.academy.models.notificacao.Notificacao;
import eniac.academy.models.notificacao.TipoNotificacao;
import eniac.academy.models.usuario.Usuario;
import io.quarkus.panache.common.Sort;
import io.vertx.core.eventbus.EventBus;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.NotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class NotificacaoService {
    @Inject
    EventBus eventBus;

    @Transactional
    public void criar(Usuario destinatario, String titulo, String mensagem, TipoNotificacao tipo, String link) {
        if (destinatario == null) return;

        Notificacao n = new Notificacao();
        n.usuario = destinatario;
        n.titulo = titulo;
        n.mensagem = mensagem;
        n.tipo = tipo;
        n.linkDestino = link;
        n.persist();
    }

    @Transactional
    public void notificarCandidaturaAceita(Usuario aluno, String nomeDesafio) {
        criar(
                aluno,
                "Candidatura Aprovada! 🚀",
                "Parabéns! Você foi aceito no desafio: " + nomeDesafio + ". Acesse para ver os próximos passos.",
                TipoNotificacao.CANDIDATURA_ACEITA,
                "/meus-desafios"
        );
    }

    @Transactional
    public void notificarCandidaturaRejeitada(Usuario aluno, String nomeDesafio) {
        criar(
                aluno,
                "Atualização sobre sua candidatura",
                "Sua candidatura para o desafio " + nomeDesafio + " não seguiu adiante desta vez. Não desanime!",
                TipoNotificacao.CANDIDATURA_REJEITADA,
                "/desafios"
        );
    }

    @Transactional
    public void notificarFeedback(Usuario aluno, String nomeDesafio, String feedbackResumido) {
        criar(
                aluno,
                "Feedback Disponível 📝",
                "Você recebeu um feedback sobre o desafio '" + nomeDesafio + "'.",
                TipoNotificacao.FEEDBACK,
                "/meus-desafios"
        );
    }

    @Transactional
    public void notificarGeral(Usuario destinatario, String titulo, String mensagem) {
        criar(
                destinatario,
                titulo,
                mensagem,
                TipoNotificacao.GERAL,
                null
        );
    }

    public List<NotificacaoResponseDTO> listarPorUsuario(Integer usuarioId) {
        return Notificacao.find("usuario.id", Sort.descending("dataCriacao"), usuarioId)
                .stream()
                .map(n -> new NotificacaoResponseDTO((Notificacao) n))
                .collect(Collectors.toList());
    }

    @Transactional
    public NotificacaoResponseDTO marcarComoLida(Integer idNotificacao, Integer idUsuario) {
        Notificacao notificacao = Notificacao.findById(idNotificacao);

        if (notificacao == null) {
            throw new NotFoundException("Notificação não encontrada");
        }

        if (!notificacao.usuario.id.equals(idUsuario)) {
            throw new ForbiddenException("Esta notificação não pertence ao usuário");
        }

        notificacao.lida = true;

        return new NotificacaoResponseDTO(notificacao);
    }

    public long contarNaoLidas(Integer usuarioId) {
        return Notificacao.count("usuario.id = ?1 and lida = false", usuarioId);
    }

    public void notificarNovoDesafio(String nomeDesafio, Integer idDesafio) {
        EventoNovoDesafio evento = new EventoNovoDesafio(idDesafio, nomeDesafio);
        eventBus.publish("notificacoes-novos-desafios", evento);
    }

    public void notificarSistemaParaTodos(String titulo, String mensagem) {
        EventoNotificacaoSistema evento = new EventoNotificacaoSistema(titulo, mensagem);
        eventBus.publish("notificacoes-sistema", evento);
    }

    public void notificarPrazoProximo(Integer idDesafio, String tituloDesafio, int diasRestantes) {
        EventoPrazoProximo evento = new EventoPrazoProximo(idDesafio, tituloDesafio, diasRestantes);
        eventBus.publish("notificacoes-prazos", evento);
    }
}