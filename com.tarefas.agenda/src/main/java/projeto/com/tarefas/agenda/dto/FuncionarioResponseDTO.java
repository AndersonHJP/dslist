package projeto.com.tarefas.agenda.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import projeto.com.tarefas.agenda.model.Tarefa;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FuncionarioResponseDTO {

    private Long id;
    private String nome;
    private String cpf;
    private String email;
    private String cargo;
    private String departamento;
    private LocalDate dataReferencia;
    private LocalDate dataUltimaExecucao;
    private Boolean ativo;
    private String observacoes;

    // Informações da tarefa
    private Long tarefaId;
    private String tarefaNome;
    private Tarefa.TipoTarefa tarefaTipo;

    // Informações calculadas
    private LocalDate proximaDataVencimento;
    private Long diasAteVencimento;
    private Boolean isVencido;
    private Boolean isProximoVencimento;
}
