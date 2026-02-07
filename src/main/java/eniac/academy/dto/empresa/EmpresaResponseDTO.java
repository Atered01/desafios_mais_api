package eniac.academy.dto.empresa;

import eniac.academy.models.empresa.Empresa;

public record EmpresaResponseDTO(Integer id,
                                 String nomeFantasia,
                                 String razaoSocial,
                                 String cnpj,
                                 String descricao,
                                 String logo,
                                 String setorAtuacao,
                                 String siteUrl,
                                 String status,
                                 String dataCadastro) {
    public EmpresaResponseDTO(Empresa e) {
        this(
                e.id,
                e.nomeFantasia,
                e.razaoSocial,
                e.cnpj,
                e.descricao,
                e.logo,
                e.setorAtuacao,
                e.siteUrl,
                e.status != null ? e.status.name() : "pendente",
                e.dataCadastro != null ? e.dataCadastro.toString() : null
        );
    }
}
