package eniac.academy.resources;

import eniac.academy.dto.empresa.EmpresaRequestDTO;
import eniac.academy.dto.empresa.EmpresaResponseDTO;
import eniac.academy.models.empresa.Empresa;
import eniac.academy.models.empresa.StatusEmpresa;
import io.quarkus.panache.common.Sort;
import jakarta.annotation.security.RolesAllowed;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@Path("/empresas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EmpresaResource {

    @GET
    public Response listar(@QueryParam("status") String statusFiltro) {
        List<Empresa> empresas;

        if (statusFiltro == null) {
            empresas = Empresa.list("status", Sort.by("nome"), StatusEmpresa.ativa);

        } else if (statusFiltro.equalsIgnoreCase("TODAS")) {
            empresas = Empresa.listAll(Sort.by("nome"));

        } else {
            try {
                StatusEmpresa status = StatusEmpresa.valueOf(statusFiltro.toLowerCase());
                empresas = Empresa.list("status", Sort.by("nome"), status);
            } catch (IllegalArgumentException e) {
                throw new BadRequestException("Status inválido. Use: ativa, inativa, pendente ou TODAS");
            }
        }

        List<EmpresaResponseDTO> dtos = empresas.stream()
                .map(EmpresaResponseDTO::new)
                .collect(Collectors.toList());

        return Response.ok(dtos).build();
    }

    // --- 2. BUSCAR POR ID ---
    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Integer id) {
        Empresa empresa = Empresa.findById(id);
        if (empresa == null) {
            throw new NotFoundException("Empresa não encontrada");
        }
        return Response.ok(new EmpresaResponseDTO(empresa)).build();
    }

    @POST
    @RolesAllowed("ADMIN")
    @Transactional
    public Response criar(@Valid EmpresaRequestDTO dto) {
        String cnpjLimpo = dto.cnpj().replaceAll("[^a-zA-Z0-9]", "").toUpperCase();

        if (cnpjLimpo.length() != 14) {
            throw new BadRequestException("CNPJ deve conter 14 dígitos numéricos.");
        }

        if (Empresa.find("cnpj", cnpjLimpo).count() > 0) {
            throw new BadRequestException("CNPJ já cadastrado.");
        }

        Empresa empresa = new Empresa();
        empresa.nomeFantasia = dto.nomeFantasia();
        empresa.razaoSocial = dto.razaoSocial();
        empresa.cnpj = dto.cnpj();
        empresa.descricao = dto.descricao();
        empresa.logo = dto.logo();
        empresa.setorAtuacao = dto.setorAtuacao();
        empresa.siteUrl = dto.siteUrl();
        empresa.status = StatusEmpresa.pendente;

        empresa.cnpj = cnpjLimpo;

        empresa.persist();

        return Response.created(URI.create("/empresas/" + empresa.id))
                .entity(new EmpresaResponseDTO(empresa))
                .build();
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed({"ADMIN", "REPRESENTANTE"})
    @Transactional
    public Response atualizar(@PathParam("id") Integer id, @Valid EmpresaRequestDTO dto) {
        Empresa empresa = Empresa.findById(id);
        if (empresa == null) {
            throw new NotFoundException("Empresa não encontrada");
        }

        empresa.nomeFantasia = dto.nomeFantasia();
        empresa.descricao = dto.descricao();
        empresa.logo = dto.logo();
        empresa.setorAtuacao = dto.setorAtuacao();
        empresa.siteUrl = dto.siteUrl();
        return Response.ok(new EmpresaResponseDTO(empresa)).build();
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("ADMIN")
    @Transactional
    public Response inativar(@PathParam("id") Integer id) {
        Empresa empresa = Empresa.findById(id);

        if (empresa == null) {
            throw new NotFoundException("Empresa não encontrada");
        }
        empresa.status = StatusEmpresa.inativa;

        // Futuramente adicionar a data de inativação da empresa e o usuario que fez isso
        // empresa.dataInativacao = LocalDateTime.now();

        empresa.persist();

        return Response.noContent().build();
    }
}