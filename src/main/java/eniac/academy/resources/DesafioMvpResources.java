package eniac.academy.resources;

import eniac.academy.dto.desafio.DesafioMvpRequestDTO;
import eniac.academy.dto.desafio.DesafioMvpResponseDTO;
import eniac.academy.models.desafio.DesafioMvp;
import eniac.academy.service.NotificacaoService;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@Path("/desafios-mvp")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DesafioMvpResources {

    @Inject
    NotificacaoService notificacaoService;

    @GET
    @PermitAll // Qualquer um pode ver os desafios
    public List<DesafioMvpResponseDTO> listarDesafio() {
        return DesafioMvp.<DesafioMvp>listAll()
                .stream()
                .map(DesafioMvpResponseDTO::new)
                .collect(Collectors.toList());
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Integer id) {
        DesafioMvp desafio = DesafioMvp.findById(id);
        if (desafio == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(new DesafioMvpResponseDTO(desafio)).build();
    }

    @POST
    @Transactional
    @RolesAllowed({"ADMIN", "GESTOR", "REPRESETANTE"}) // Protegido
    public Response criarDesafio(DesafioMvpRequestDTO dto) {
        DesafioMvp desafio = new DesafioMvp();

        desafio.titulo = dto.titulo();
        desafio.categoriaId = dto.categoriaId();
        desafio.nomeEmpresa = dto.nomeEmpresa();
        desafio.descricaoCurta = dto.descricaoCurta();
        desafio.descricaoCompleta = dto.descricaoCompleta();
        desafio.nivelDificuldade = dto.nivel();
        desafio.vagasDisponiveis = dto.vagas();
        desafio.tipoRecompensa = dto.recompensa();
        desafio.prazoCandidatura = dto.prazoCandidatura();

        desafio.prePersist();

        notificacaoService.notificarNovoDesafio(desafio.titulo, desafio.id);

        return Response.created(URI.create("/desafios-mvp/" + desafio.id))
                .entity(new DesafioMvpResponseDTO(desafio))
                .build();
    }
}