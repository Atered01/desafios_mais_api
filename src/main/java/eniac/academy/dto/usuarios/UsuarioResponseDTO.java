package eniac.academy.dto.usuarios;

import eniac.academy.models.usuario.Usuario;

import java.util.Set;
import java.util.stream.Collectors;

public record UsuarioResponseDTO(
        int id,
        String nome,
        String email,
        Set<String> perfis, // Lista de nomes
        String status,
        Integer empresaId
) {
    public UsuarioResponseDTO(Usuario u) {
        this(
                u.id,
                u.nome,
                u.email,
                // Converte a lista de objetos Perfil para lista de Strings (Nomes)
                u.perfis.stream()
                        .map(perfil -> perfil.nome)
                        .collect(Collectors.toSet()),
                u.status != null ? u.status.name() : "INATIVO", // Null safe
                u.empresa != null ? u.empresa.id : null         // Null safe
        );
    }
}
