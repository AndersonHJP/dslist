package projeto.com.tarefas.agenda.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardDTO {

    private Integer totalTarefas;
    private Integer tarefasAtivas;
    private Integer totalFuncionarios;
    private Integer funcionariosAtivos;
    private Integer alertasHoje;
    private Integer tarefasVencidas;
    private Integer notificacoesEnviadas;
    private Integer notificacoesFalhas;
}
