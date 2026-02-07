package eniac.academy.models.permissoes;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.util.Set;

@Entity(name = "Perfil")
@Table(name = "PERFIS")
public class Perfil extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    public Integer id;

    @Column(name = "NOME", nullable = false, unique = true)
    public String nome; // Ex: "REPRESENTANTE"

    @ManyToMany(fetch = FetchType.EAGER) // EAGER para carregar permissões junto
    @JoinTable(
            name = "PERFIL_PERMISSOES",
            joinColumns = @JoinColumn(name = "PERFIL_ID"),
            inverseJoinColumns = @JoinColumn(name = "PERMISSAO_ID")
    )
    public Set<Permissao> permissoes;
}
