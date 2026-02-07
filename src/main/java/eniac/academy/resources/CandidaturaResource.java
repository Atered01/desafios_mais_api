package eniac.academy.resources;

import eniac.academy.dto.candidatura.AvaliacaoDTO;
import eniac.academy.dto.candidatura.CandidaturaRequestDTO;
import eniac.academy.dto.candidatura.CandidaturaResponseDTO;
import eniac.academy.service.CandidaturaService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.util.List;;

@Path("/candidaturas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CandidaturaResource {

    @Inject
     CandidaturaService service;

    @Inject
    JsonWebToken jwt;

    @POST
    @RolesAllowed("ALUNO")
    public Response criar(CandidaturaRequestDTO dto) {
        CandidaturaResponseDTO response = service.criar(dto, getUsuarioId());
        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    @GET
    @Path("/minhas")
    @RolesAllowed("ALUNO")
    public List<CandidaturaResponseDTO> listarMinhas() {
        return service.listarMinhas(getUsuarioId());
    }

    @GET
    @Path("/desafio/{id}")
    @RolesAllowed({"GESTOR", "ADMIN", "REPRESENTANTE"})
    public List<CandidaturaResponseDTO> listarPorDesafio(@PathParam("id") Integer idDesafio) {
        return service.listarPorDesafio(idDesafio);
    }

    @PATCH
    @Path("/{id}/avaliar")
    @RolesAllowed({"GESTOR", "ADMIN", "REPRESENTANTE"})
    public Response avaliar(@PathParam("id") Long id, AvaliacaoDTO dto) {
        CandidaturaResponseDTO response = service.avaliar(id, dto);
        return Response.ok(response).build();
    }

    private Integer getUsuarioId() {
        Number id = (Number) jwt.getClaim("id_usuario");
        if (id == null) throw new WebApplicationException("ID inválido no token", 401);
        return id.intValue();
    }
}