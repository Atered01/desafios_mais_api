package eniac.academy.resources;

import eniac.academy.dto.notificacao.NotificacaoResponseDTO;
import eniac.academy.service.NotificacaoService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.util.List;

@Path("/notificacoes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"ALUNO", "GESTOR", "ADMIN", "REPRESENTANTE"})
public class NotificacaoResource {

    @Inject
    JsonWebToken jwt;

    @Inject
    NotificacaoService service;

    @GET
    public List<NotificacaoResponseDTO> listarMinhasNotificacoes() {
        return service.listarPorUsuario(getUsuarioId());
    }

    @PUT
    @Path("/{id}/lida")
    public Response marcarComoLida(@PathParam("id") Integer id) {
        NotificacaoResponseDTO dto = service.marcarComoLida(id, getUsuarioId());
        return Response.ok(dto).build();
    }

    @GET
    @Path("/nao-lidas/count")
    public long contarNaoLidas() {
        return service.contarNaoLidas(getUsuarioId());
    }

    // Método auxiliar para extrair ID do Token e evitar repetição de código
    private Integer getUsuarioId() {
        Number usuarioIdNumber = (Number) jwt.getClaim("id_usuario");
        if (usuarioIdNumber == null) {
            throw new NotAuthorizedException("ID do usuário não encontrado no token");
        }
        return usuarioIdNumber.intValue();
    }
}