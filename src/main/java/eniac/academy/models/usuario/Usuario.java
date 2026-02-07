package eniac.academy.models.usuario;

import eniac.academy.models.empresa.Empresa;
import eniac.academy.models.permissoes.Perfil;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "USUARIOS")
public class Usuario extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    public Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "EMPRESA_ID")
    public Empresa empresa;

    @Column(name = "NOME", nullable = false)
    public String nome;

    @Column(name = "EMAIL", nullable = false, unique = true)
    public String email;

    @Column(name = "SENHA", nullable = false)
    public String senha;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "USUARIO_PERFIS",
            joinColumns = @JoinColumn(name = "USUARIO_ID"),
            inverseJoinColumns = @JoinColumn(name = "PERFIL_ID")
    )
    public Set<Perfil> perfis;

    @Column(name = "BIOGRAFIA_RESUMIDA", columnDefinition = "TEXT")
    public String biografiaResumida;

    @Column(name = "LINKEDIN_URL")
    public String linkedinUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    public StatusUsuario status;

    @Column(name = "DATA_CADASTRO", insertable = false, updatable = false)
    public LocalDateTime dataCadastro;

    public static Usuario findByEmail(String email) {
        return find("email", email).firstResult();
    }
}
