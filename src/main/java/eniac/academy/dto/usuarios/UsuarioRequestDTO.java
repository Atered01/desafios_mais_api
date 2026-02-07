package eniac.academy.dto.usuarios;

import java.util.Set;

public record UsuarioRequestDTO(
        String nome,
        String email,
        String senha,
        Set<String> perfis, // Ex: ["REPRESENTANTE", "GESTOR"]
        Integer empresaId   // Pode ser nulo
) {
}