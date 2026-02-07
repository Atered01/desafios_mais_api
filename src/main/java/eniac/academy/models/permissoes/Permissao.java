package eniac.academy.models.permissoes;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity(name = "Permissao")
@Table(name = "PERMISSOES")
public class Permissao extends PanacheEntityBase {
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;

    @Column(name = "NOME", nullable = false, unique = true)
    public String nome; // Ex: "CRIAR_DESAFIO"

    @Column(name = "DESCRICAO")
    public String descricao;
}
