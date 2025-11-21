package projeto.com.tarefas.agenda.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import projeto.com.tarefas.agenda.model.Tarefa;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TarefaDTO {

    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    @NotBlank(message = "Descrição é obrigatória")
    private String descricao;

    @NotNull(message = "Tipo é obrigatório")
    private Tarefa.TipoTarefa tipo;

    @NotNull(message = "Periodicidade é obrigatória")
    @Min(value = 1, message = "Periodicidade deve ser maior que 0")
    private Integer periodicidadeDias;

    @NotNull(message = "Dias de antecedência é obrigatório")
    @Min(value = 0, message = "Dias de antecedência não pode ser negativo")
    private Integer diasAntecedencia;

    private Boolean ativa;

    @Email(message = "Email inválido")
    private String emailDestinatario;

    private String cor;

    private Integer totalFuncionarios;
}
