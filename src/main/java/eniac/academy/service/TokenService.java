package eniac.academy.service;

import eniac.academy.models.permissoes.Perfil;
import eniac.academy.models.permissoes.Permissao;
import eniac.academy.models.usuario.Usuario;
import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.Duration;
import java.util.HashSet;
import java.util.Set;

@ApplicationScoped
public class TokenService {
    public String gerarToken(Usuario usuario) {
        Set<String> roles = new HashSet<>();

        for (Perfil perfil : usuario.perfis) {
            roles.add(perfil.nome);

            for (Permissao permissao : perfil.permissoes) {
                roles.add(permissao.nome);
            }
        }

        return Jwt.issuer("eniac-academy")
                .upn(usuario.email)
                .groups(roles)
                .expiresIn(Duration.ofHours(24))
                .claim("id_usuario", usuario.id)
                .sign();
    }
}