package eniac.academy.resources;

import eniac.academy.dto.usuarios.LoginDTO;
import eniac.academy.dto.usuarios.TokenResponseDTO;
import eniac.academy.models.usuario.Usuario;
import eniac.academy.service.TokenService;
import io.quarkus.elytron.security.common.BcryptUtil;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResources {

    @Inject
    TokenService tokenService;

    @POST
    @Path("/login")
    @Transactional
    public Response login(LoginDTO loginDTO) {

        Usuario usuario = Usuario.find("email", loginDTO.email()).firstResult();

        if (usuario == null) {
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }
        if (!BcryptUtil.matches(loginDTO.senha(), usuario.senha)) {
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }

        String token = tokenService.gerarToken(usuario);
        return Response.ok(new TokenResponseDTO(token)).build();
    }
}