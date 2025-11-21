package projeto.com.tarefas.agenda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tarefas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome da tarefa é obrigatório")
    @Column(nullable = false)
    private String nome;

    @NotBlank(message = "Descrição é obrigatória")
    @Column(nullable = false, length = 500)
    private String descricao;

    @NotNull(message = "Tipo de tarefa é obrigatório")
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false)
    private TipoTarefa tipo;

    @NotNull(message = "Periodicidade é obrigatória")
    @Column(nullable = false)
    private Integer periodicidadeDias;

    @NotNull(message = "Dias de antecedência é obrigatório")
    @Column(name = "dias_antecedencia", nullable = false)
    private Integer diasAntecedencia;

    @Column(name = "ativa")
    private Boolean ativa = true;

    @Column(name = "email_destinatario")
    private String emailDestinatario;

    @Column(name = "cor", length = 7)
    private String cor = "#e74c3c";

    @OneToMany(mappedBy = "tarefa", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Funcionario> funcionarios = new ArrayList<>();

    @Column(name = "data_cadastro")
    private LocalDate dataCadastro;

    @Column(name = "data_atualizacao")
    private LocalDate dataAtualizacao;

    @PrePersist
    protected void onCreate() {
        dataCadastro = LocalDate.now();
        dataAtualizacao = LocalDate.now();
        if (ativa == null) {
            ativa = true;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        dataAtualizacao = LocalDate.now();
    }

    public enum TipoTarefa {
        ASO_PERIODICO("ASO Periódico", "Atestado de Saúde Ocupacional Periódico"),
        ASO_ADMISSIONAL("ASO Admissional", "Atestado de Saúde Ocupacional Admissional"),
        ASO_DEMISSIONAL("ASO Demissional", "Atestado de Saúde Ocupacional Demissional"),
        RENOVACAO_CONTRATO("Renovação de Contrato", "Renovação de contrato de trabalho"),
        VENCIMENTO_DOCUMENTOS("Vencimento de Documentos", "Verificação de documentos"),
        AVALIACAO_DESEMPENHO("Avaliação de Desempenho", "Avaliação periódica de desempenho"),
        FERIAS("Férias", "Programação de férias"),
        OUTROS("Outros", "Outras tarefas personalizadas");

        private final String nome;
        private final String descricao;

        TipoTarefa(String nome, String descricao) {
            this.nome = nome;
            this.descricao = descricao;
        }

        public String getNome() {
            return nome;
        }

        public String getDescricao() {
            return descricao;
        }
    }

    /**
     * Adiciona funcionário à tarefa
     */
    public void adicionarFuncionario(Funcionario funcionario) {
        funcionarios.add(funcionario);
        funcionario.setTarefa(this);
    }

    /**
     * Remove funcionário da tarefa
     */
    public void removerFuncionario(Funcionario funcionario) {
        funcionarios.remove(funcionario);
        funcionario.setTarefa(null);
    }
}
