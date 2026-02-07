package eniac.academy.models.categoria;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity
@Table(name = "CATEGORIAS")
public class Categoria extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    public Integer id;

    @Column(name = "NOME", nullable = false)
    public String nome;

    @Column(name = "COR_HEX", length = 7)
    public String corHex;

    @Column(name = "ICONE_CLASS")
    public String iconeClass;

    @Column(name = "ORDEM")
    public Integer ordem;

    public Categoria() {
    }
}
