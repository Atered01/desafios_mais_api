package eniac.academy.resources;

import eniac.academy.dto.usuarios.UsuarioRequestDTO;
import eniac.academy.dto.usuarios.UsuarioResponseDTO;
import eniac.academy.models.empresa.Empresa;
import eniac.academy.models.permissoes.Perfil;
import eniac.academy.models.usuario.StatusUsuario;
import eniac.academy.models.usuario.Usuario;
import io.quarkus.elytron.security.common.BcryptUtil;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Path("/usuarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UsuarioResources {

    @GET
    @RolesAllowed({"ADMIN", "GESTOR"})
    public List<UsuarioResponseDTO> listar() {
        return Usuario.<Usuario>listAll().stream()
                .map(UsuarioResponseDTO::new)
                .collect(Collectors.toList());
    }

    @POST
    @PermitAll
    @Transactional
    public Response criar(UsuarioRequestDTO dto) {
        Usuario usuario = new Usuario();
        usuario.nome = dto.nome();
        usuario.email = dto.email();
        usuario.senha = BcryptUtil.bcryptHash(dto.senha());
        usuario.status = StatusUsuario.ativo;

        if (dto.empresaId() != null) {
            Empresa empresaEncontrada = Empresa.findById(dto.empresaId());

            if (empresaEncontrada == null) {
                throw new NotFoundException("Empresa não encontrada");
            }
            usuario.empresa = empresaEncontrada;
        }

        usuario.perfis = new HashSet<>();

        if (dto.perfis() == null || dto.perfis().isEmpty()) {
            Perfil perfilPadrao = Perfil.find("nome", "ALUNO").firstResult();
            usuario.perfis.add(perfilPadrao);
        } else {
            for (String nomePerfil : dto.perfis()) {
                Perfil p = Perfil.find("nome", nomePerfil).firstResult();
                if (p != null) {
                    usuario.perfis.add(p);
                } else {
                    throw new BadRequestException("Perfil inválido: " + nomePerfil);
                }
            }
        }
        usuario.persist();

        return Response.ok(new UsuarioResponseDTO(usuario)).build();
    }
}
