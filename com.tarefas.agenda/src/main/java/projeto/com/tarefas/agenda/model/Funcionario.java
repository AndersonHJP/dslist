package projeto.com.tarefas.agenda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "funcionarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tarefa_id", nullable = false)
    @ToString.Exclude
    private Tarefa tarefa;

    @NotBlank(message = "Nome é obrigatório")
    @Column(nullable = false)
    private String nome;

    @NotBlank(message = "CPF é obrigatório")
    @Column(nullable = false, length = 11)
    private String cpf;

    @Email(message = "Email inválido")
    private String email;

    @NotBlank(message = "Cargo é obrigatório")
    @Column(nullable = false)
    private String cargo;

    @NotBlank(message = "Departamento é obrigatório")
    @Column(nullable = false)
    private String departamento;

    @NotNull(message = "Data de referência é obrigatória")
    @Column(name = "data_referencia", nullable = false)
    private LocalDate dataReferencia;

    @Column(name = "data_ultima_execucao")
    private LocalDate dataUltimaExecucao;

    @Column(name = "ativo")
    private Boolean ativo = true;

    @Column(name = "observacoes", length = 500)
    private String observacoes;

    @Column(name = "data_cadastro")
    private LocalDate dataCadastro;

    @Column(name = "data_atualizacao")
    private LocalDate dataAtualizacao;

    @PrePersist
    protected void onCreate() {
        dataCadastro = LocalDate.now();
        dataAtualizacao = LocalDate.now();
        if (ativo == null) {
            ativo = true;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        dataAtualizacao = LocalDate.now();
    }

    /**
     * Calcula a próxima data de vencimento da tarefa
     * Baseado na data de referência (ex: admissão) ou última execução
     */
    public LocalDate getProximaDataVencimento() {
        if (tarefa == null) {
            return null;
        }

        LocalDate dataBase = dataUltimaExecucao != null
                ? dataUltimaExecucao
                : dataReferencia;

        return dataBase.plusDays(tarefa.getPeriodicidadeDias());
    }

    /**
     * Verifica se a tarefa está próxima do vencimento
     */
    public boolean isTarefaProximaVencimento() {
        if (tarefa == null || !tarefa.getAtiva() || !ativo) {
            return false;
        }

        LocalDate proximoVencimento = getProximaDataVencimento();
        if (proximoVencimento == null) {
            return false;
        }

        LocalDate dataAlerta = proximoVencimento.minusDays(tarefa.getDiasAntecedencia());
        LocalDate hoje = LocalDate.now();

        return hoje.isEqual(dataAlerta) ||
                (hoje.isAfter(dataAlerta) && hoje.isBefore(proximoVencimento));
    }

    /**
     * Calcula dias até o vencimento
     */
    public long getDiasAteVencimento() {
        LocalDate proximoVencimento = getProximaDataVencimento();
        if (proximoVencimento == null) {
            return -1;
        }
        return java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), proximoVencimento);
    }

    /**
     * Verifica se está vencido
     */
    public boolean isVencido() {
        LocalDate proximoVencimento = getProximaDataVencimento();
        return proximoVencimento != null && LocalDate.now().isAfter(proximoVencimento);
    }
}