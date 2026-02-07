package eniac.academy.resources;

import eniac.academy.dto.categoria.CategoriaDTO;
import eniac.academy.models.categoria.Categoria;
import io.quarkus.panache.common.Sort;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@Path("/categorias")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoriaResource {
    @GET
    @PermitAll
    public List<CategoriaDTO> listar() {
        return Categoria.<Categoria>listAll(Sort.by("ordem").ascending())
                .stream()
                .map(CategoriaDTO::new)
                .collect(Collectors.toList());
    }

    @GET
    @Path("/{id}")
    @PermitAll
    public Response buscar(@PathParam("id") Integer id) {
        Categoria entity = Categoria.findById(id);
        if (entity == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(new CategoriaDTO(entity)).build();
    }

    @POST
    @Transactional
    @RolesAllowed({"ADMIN", "GESTOR"})
    public Response criar(CategoriaDTO dto) {
        Categoria entity = dto.toEntity();
        entity.persist();

        return Response.created(URI.create("/categorias/" + entity.id))
                .entity(new CategoriaDTO(entity))
                .build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    @RolesAllowed({"ADMIN"})
    public Response deletar(@PathParam("id") Integer id) {
        boolean deletou = Categoria.deleteById(id);
        if (!deletou) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}