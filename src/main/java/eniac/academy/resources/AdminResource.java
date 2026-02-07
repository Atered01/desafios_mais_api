package eniac.academy.resources;

import eniac.academy.dto.notificacao.AvisoDTO;
import eniac.academy.service.NotificacaoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

public class AdminResource {
    @Inject
    NotificacaoService notificacaoService;

    @POST
    @Path("/broadcast")
    public void enviarAvisoGeral(AvisoDTO aviso) {
        notificacaoService.notificarSistemaParaTodos(aviso.titulo(), aviso.mensagem());
    }
}
