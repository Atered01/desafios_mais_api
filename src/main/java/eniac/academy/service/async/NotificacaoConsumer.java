package eniac.academy.service.async;

import eniac.academy.dto.notificacao.EventoNotificacaoSistema;
import eniac.academy.dto.notificacao.EventoNovoDesafio;
import eniac.academy.dto.notificacao.EventoPrazoProximo;
import eniac.academy.models.notificacao.TipoNotificacao;
import io.quarkus.hibernate.orm.panache.Panache;
import io.quarkus.vertx.ConsumeEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class NotificacaoConsumer {

    @ConsumeEvent(value = "notificacoes-novos-desafios", blocking = true)
    @Transactional
    public void processarNovoDesafio(EventoNovoDesafio evento) {
        String sql = """
                    INSERT INTO NOTIFICACOES (USUARIO_ID, TITULO, MENSAGEM, TIPO, LINK_DESTINO, DATA_CRIACAO, LIDA)
                    SELECT 
                        u.ID, 
                        ?1, 
                        ?2, 
                        ?3, 
                        ?4, 
                        NOW(), 
                        FALSE
                    FROM USUARIOS u
                    WHERE u.STATUS = 'ativo'
                """;

        Panache.getEntityManager().createNativeQuery(sql)
                .setParameter(1, "Novo Desafio Disponível 🔥")
                .setParameter(2, "Confira: " + evento.tituloDesafio())
                .setParameter(3, TipoNotificacao.NOVO_DESAFIO.name())
                .setParameter(4, "/desafios/" + evento.idDesafio())
                .executeUpdate();
    }

    // --- 2. PROCESSAMENTO: AVISO DE SISTEMA (Broadcast Geral) ---
    @ConsumeEvent(value = "notificacoes-sistema", blocking = true)
    @Transactional
    public void processarNotificacaoSistema(EventoNotificacaoSistema evento) {
        String sql = """
                    INSERT INTO NOTIFICACOES (USUARIO_ID, TITULO, MENSAGEM, TIPO, LINK_DESTINO, DATA_CRIACAO, LIDA)
                    SELECT 
                        u.ID, 
                        ?1, 
                        ?2, 
                        ?3, 
                        NULL, 
                        NOW(), 
                        FALSE
                    FROM USUARIOS u
                    WHERE u.STATUS = 'ativo'
                """;

        Panache.getEntityManager().createNativeQuery(sql)
                .setParameter(1, evento.titulo())
                .setParameter(2, evento.mensagem())
                .setParameter(3, TipoNotificacao.SISTEMA.name())
                .executeUpdate();
    }

    @ConsumeEvent(value = "notificacoes-prazos", blocking = true)
    @Transactional
    public void processarPrazoProximo(EventoPrazoProximo evento) {
        String sql = """
                    INSERT INTO NOTIFICACOES (USUARIO_ID, TITULO, MENSAGEM, TIPO, LINK_DESTINO, DATA_CRIACAO, LIDA)
                    SELECT 
                        c.ALUNO_ID, 
                        ?1, 
                        ?2, 
                        ?3, 
                        ?4, 
                        NOW(), 
                        FALSE
                    FROM CANDIDATURAS_DESAFIO c
                    WHERE c.DESAFIO_ID = ?5 
                    AND c.STATUS IN ('pendente', 'aprovado')
                """;

        String titulo = "Atenção ao Prazo! ⏳";
        String msg = "Faltam " + evento.diasRestantes() + " dias para o fim do desafio: " + evento.tituloDesafio();
        String link = "/desafios/" + evento.idDesafio();

        Panache.getEntityManager().createNativeQuery(sql)
                .setParameter(1, titulo)
                .setParameter(2, msg)
                .setParameter(3, TipoNotificacao.PRAZO_PROXIMO.name())
                .setParameter(4, link)
                .setParameter(5, evento.idDesafio())
                .executeUpdate();
    }
}