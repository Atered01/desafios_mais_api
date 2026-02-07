package eniac.academy.models.candidatura;

import eniac.academy.models.desafio.DesafioMvp;
import eniac.academy.models.usuario.Usuario;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "CANDIDATURAS_DESAFIO")
public class CandidaturaDesafio extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DESAFIO_ID", nullable = false)
    public DesafioMvp desafio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ALUNO_ID", nullable = false)
    public Usuario aluno;

    @Column(name = "TEXTO_MOTIVACAO", columnDefinition = "TEXT")
    public String textoMotivacao;

    @Column(name = "LINK_VIDEO_PITCH")
    public String linkVideoPitch;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    public StatusCandidatura status;

    @Column(name = "FEEDBACK_ADMIN", columnDefinition = "TEXT")
    public String feedbackAdmin;

    @Column(name = "DATA_CANDIDATURA", updatable = false)
    public LocalDateTime dataCandidatura;

    @PrePersist
    public void prePersist() {
        if (this.dataCandidatura == null) {
            this.dataCandidatura = LocalDateTime.now();
        }
        if (this.status == null) {
            this.status = StatusCandidatura.pendente;
        }
    }
}