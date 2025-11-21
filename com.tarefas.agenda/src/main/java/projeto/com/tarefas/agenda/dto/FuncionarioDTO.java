package projeto.com.tarefas.agenda.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FuncionarioDTO {

    private Long id;

    @NotNull(message = "ID da tarefa é obrigatório")
    private Long tarefaId;

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    @NotBlank(message = "CPF é obrigatório")
    @Pattern(regexp = "\\d{11}", message = "CPF deve conter 11 dígitos")
    private String cpf;

    @Email(message = "Email inválido")
    private String email;

    @NotBlank(message = "Cargo é obrigatório")
    private String cargo;

    @NotBlank(message = "Departamento é obrigatório")
    private String departamento;

    @NotNull(message = "Data de referência é obrigatória")
    private LocalDate dataReferencia;

    private LocalDate dataUltimaExecucao;

    private Boolean ativo;

    private String observacoes;
}
