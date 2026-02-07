package eniac.academy.models.desafio;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "DESAFIOS_MVP")
public class DesafioMvp extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DESAFIO_ID")
    public Integer id;

    @Column(name = "CATEGORIA_ID")
    public int categoriaId;

    @Column(name = "TITULO")
    public String titulo;

    @Column(name = "DESCRICAO_CURTA", columnDefinition = "TEXT")
    public String descricaoCurta;

    @Column(name = "DESCRICAO_COMPLETA", columnDefinition = "TEXT")
    public String descricaoCompleta;

    @Enumerated(EnumType.STRING)
    @Column(name = "NIVEL_DIFICULDADE")
    public NivelDificuldade nivelDificuldade;

    @Column(name = "TIPO_RECOMPENSA")
    public String tipoRecompensa;

    @Column(name = "IMAGEM_CAPA")
    public String imagemCapa;

    @Column(name = "PRAZO_CANDIDATURA")
    public LocalDateTime prazoCandidatura;

    @Column(name = "PRAZO_ENTREGA_SOLUCAO")
    public LocalDateTime prazoEntregaSolucao;

    @Column(name = "VAGAS_DISPONIVEIS")
    public Integer vagasDisponiveis;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    public StatusDesafio status;

    @Column(name = "DATA_CRIACAO", updatable = false)
    public LocalDateTime dataCriacao;

    @Column(name = "NOME_EMPRESA")
    public String nomeEmpresa;

    public DesafioMvp() {
    }

    public static DesafioMvp findById(Integer id) {
        return find("id", id).firstResult();
    }

    @PrePersist
    public void prePersist() {
        if (this.dataCriacao == null) {
            this.dataCriacao = LocalDateTime.now();
        }
        if (this.status == null) {
            this.status = StatusDesafio.rascunho;
        }
    }
}