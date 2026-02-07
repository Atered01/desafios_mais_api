package eniac.academy.dto.empresa;

import jakarta.validation.constraints.NotBlank;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.hibernate.validator.constraints.br.CNPJ;

public record EmpresaRequestDTO(
        @NotBlank(message = "Nome Fantasia é obrigatório")
        @Schema(example = "Eniac Tecnologia Ltda", description = "Nome Fantasia da empresa")
        String nomeFantasia,

        @NotBlank(message = "Razão Social é obrigatória")
        @Schema(example = "Edvac", description = "Nome jurídico oficial de uma empresa")
        String razaoSocial,

        @NotBlank(message = "CNPJ é obrigatório")
        @CNPJ(format= CNPJ.Format.ALPHANUMERIC, message = "CNPJ inválido") //Suporte para CNPJ Alfa Numerico
        @Schema(example = "06.990.590/0001-23", description = "CNPJ com pontuação")
        String cnpj,

        @Schema(example = "Empresa focada em soluções de IA e Educação", description = "Breve descrição")
        String descricao,

        @Schema(example = "https://i.imgur.com/logo-eniac.png")
        String logo,

        @Schema(example = "Tecnologia")
        String setorAtuacao,

        @Schema(example = "https://www.eniac.com.br")
        String siteUrl) {
}
