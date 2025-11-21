package projeto.com.tarefas.agenda.model;

import jakarta.persistence.*;
import lombok.*;
import projeto.com.tarefas.agenda.enums.StatusNotificacao;

import java.time.LocalDateTime;

@Entity
@Table(name = "notificacoes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notificacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "funcionario_id", nullable = false)
    private Funcionario funcionario;

    @Column(name = "data_envio", nullable = false)
    private LocalDateTime dataEnvio;

    @Column(name = "data_vencimento_aso", nullable = false)
    private LocalDateTime dataVencimentoAso;

    @Column(name = "email_destinatario", nullable = false)
    private String emailDestinatario;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private StatusNotificacao status;

    @Column(name = "mensagem_erro", length = 500)
    private String mensagemErro;

    @Column(name = "tentativas")
    private Integer tentativas = 0;

    @PrePersist
    protected void onCreate() {
        if (dataEnvio == null) {
            dataEnvio = LocalDateTime.now();
        }
        if (tentativas == null) {
            tentativas = 0;
        }
    }
}