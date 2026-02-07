package eniac.academy.models.empresa;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity(name = "Empresa")
@Table(name = "EMPRESAS")
public class Empresa extends PanacheEntityBase {
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;

    @Column(name = "NOME_FANTASIA", nullable = false)
    public String nomeFantasia;

    @Column(name = "RAZAO_SOCIAL", nullable = false)
    public String razaoSocial;

    @Column(name = "CNPJ", unique = true, nullable = false)
    public String cnpj;

    @Column(name = "DESCRICAO")
    public String descricao;

    @Column(name = "LOGO_URL")
    public String logo;

    @Column(name = "SETOR_ATUACAO")
    public String setorAtuacao;

    @Column(name = "SITE_URL")
    public String siteUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    public StatusEmpresa status;

    @Column(name = "DATA_CADASTRO")
    public LocalDateTime dataCadastro;

    @PrePersist
    public void prePersist() {
        if (this.dataCadastro == null) {
            this.dataCadastro = LocalDateTime.now();
        }
        if (this.status == null) {
            this.status = StatusEmpresa.pendente; //Status padrão seguindo o banco de dados
        }
    }
}