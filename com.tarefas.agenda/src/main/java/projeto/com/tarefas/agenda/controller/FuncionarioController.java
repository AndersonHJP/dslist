//package projeto.com.tarefas.agenda.controller;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import projeto.com.tarefas.agenda.dto.FuncionarioDTO;
//import projeto.com.tarefas.agenda.dto.FuncionarioResponseDTO;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/funcionarios")
//@RequiredArgsConstructor
//@Tag(name = "Funcionários", description = "Gerenciamento de funcionários")
//public class FuncionarioController {
//
//    private final FuncionarioService funcionarioService;
//
//    @PostMapping
//    @Operation(summary = "Cadastrar funcionário em uma tarefa")
//    public ResponseEntity<FuncionarioResponseDTO> cadastrar(
//            @Valid @RequestBody FuncionarioDTO dto) {
//        FuncionarioResponseDTO criado = funcionarioService.cadastrar(dto);
//        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
//    }
//
//    @GetMapping
//    @Operation(summary = "Listar todos os funcionários")
//    public ResponseEntity<List<FuncionarioResponseDTO>> listarTodos() {
//        return ResponseEntity.ok(funcionarioService.listarTodos());
//    }
//
//    @GetMapping("/{id}")
//    @Operation(summary = "Buscar funcionário por ID")
//    public ResponseEntity<FuncionarioResponseDTO> buscarPorId(@PathVariable Long id) {
//        return ResponseEntity.ok(funcionarioService.buscarPorId(id));
//    }
//
//    @GetMapping("/tarefa/{tarefaId}")
//    @Operation(summary = "Listar funcionários de uma tarefa")
//    public ResponseEntity<List<FuncionarioResponseDTO>> listarPorTarefa(
//            @PathVariable Long tarefaId) {
//        return ResponseEntity.ok(funcionarioService.listarPorTarefa(tarefaId));
//    }
//
//    @GetMapping("/alertas-pendentes")
//    @Operation(summary = "Listar funcionários com alertas pendentes")
//    public ResponseEntity<List<AlertaPendenteDTO>> listarAlertasPendentes() {
//        return ResponseEntity.ok(funcionarioService.listarAlertasPendentes());
//    }
//
//    @PutMapping("/{id}")
//    @Operation(summary = "Atualizar funcionário")
//    public ResponseEntity<FuncionarioResponseDTO> atualizar(
//            @PathVariable Long id,
//            @Valid @RequestBody FuncionarioDTO dto) {
//        return ResponseEntity.ok(funcionarioService.atualizar(id, dto));
//    }
//
//    @DeleteMapping("/{id}")
//    @Operation(summary = "Deletar funcionário")
//    public ResponseEntity<Void> deletar(@PathVariable Long id) {
//        funcionarioService.deletar(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    @PatchMapping("/{id}/registrar-execucao")
//    @Operation(summary = "Registrar que a tarefa foi executada (ex: ASO realizado)")
//    public ResponseEntity<Void> registrarExecucao(@PathVariable Long id) {
//        funcionarioService.registrarExecucao(id);
//        return ResponseEntity.ok().build();
//    }
//}
