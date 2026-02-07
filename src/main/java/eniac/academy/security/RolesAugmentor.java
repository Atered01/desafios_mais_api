package eniac.academy.security;

import eniac.academy.models.permissoes.Perfil;
import eniac.academy.models.permissoes.Permissao;
import eniac.academy.models.usuario.Usuario;
import io.quarkus.narayana.jta.QuarkusTransaction;
import io.quarkus.security.identity.AuthenticationRequestContext;
import io.quarkus.security.identity.SecurityIdentity;
import io.quarkus.security.identity.SecurityIdentityAugmentor;
import io.quarkus.security.runtime.QuarkusSecurityIdentity;
import io.smallrye.mutiny.Uni;
import io.smallrye.mutiny.infrastructure.Infrastructure;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.HashSet;
import java.util.Set;

@ApplicationScoped
public class RolesAugmentor implements SecurityIdentityAugmentor {

    @Override
    public Uni<SecurityIdentity> augment(SecurityIdentity identity, AuthenticationRequestContext context) {
        if (identity.isAnonymous()) {
            return Uni.createFrom().item(identity);
        }

        return Uni.createFrom().item(() -> {
                    return QuarkusTransaction.requiringNew().call(() -> {

                        Usuario usuario = Usuario.find("email", identity.getPrincipal().getName()).firstResult();

                        if (usuario == null) {
                            return identity;
                        }

                        Set<String> roles = new HashSet<>();
                        if (usuario.perfis != null) {
                            for (Perfil perfil : usuario.perfis) {
                                roles.add(perfil.nome);
                                for (Permissao perm : perfil.permissoes) {
                                    roles.add(perm.nome);
                                }
                            }
                        }

                        return QuarkusSecurityIdentity.builder(identity)
                                .addRoles(roles)
                                .build();
                    });
                })
                .runSubscriptionOn(Infrastructure.getDefaultWorkerPool());
    }
}