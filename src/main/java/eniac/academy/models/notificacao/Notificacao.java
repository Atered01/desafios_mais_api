package eniac.academy.models.notificacao;

import eniac.academy.models.usuario.Usuario;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "NOTIFICACOES")
public class Notificacao extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USUARIO_ID")
    public Usuario usuario;

    @Column(nullable = false)
    public String titulo;

    @Column(columnDefinition = "TEXT")
    public String mensagem;

    public boolean lida;

    @Column(name = "DATA_CRIACAO", updatable = false)
    public LocalDateTime dataCriacao;

    @Column(name = "LINK_DESTINO")
    public String linkDestino;

    @Enumerated(EnumType.STRING)
    @Column(name = "TIPO", nullable = false)
    public TipoNotificacao tipo;

    @PrePersist
    public void prePersist() {
        if (this.dataCriacao == null) {
            this.dataCriacao = LocalDateTime.now();
        }
        if (this.tipo == null) {
            this.tipo = TipoNotificacao.GERAL;
        }
    }
}