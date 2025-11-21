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
public class AlertaPendenteDTO {

    private Long funcionarioId;
    private String funcionarioNome;
    private String funcionarioCpf;
    private String cargo;
    private String departamento;

    private Long tarefaId;
    private String tarefaNome;
    private Tarefa.TipoTarefa tarefaTipo;

    private LocalDate dataVencimento;
    private Long diasRestantes;
    private String status; // "ALERTA", "VENCIDO", "PRÓXIMO"
}
