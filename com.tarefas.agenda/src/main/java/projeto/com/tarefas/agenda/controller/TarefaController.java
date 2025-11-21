//package projeto.com.tarefas.agenda.controller;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import projeto.com.tarefas.agenda.dto.TarefaDTO;
//import projeto.com.tarefas.agenda.service.TarefaService;
//
//import java.time.LocalDate;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/tarefas")
//@RequiredArgsConstructor
//@Tag(name = "Tarefas", description = "Gerenciamento de tarefas de notificação")
//public class TarefaController {
//
//    private final TarefaService tarefaService;
//
//    @PostMapping
//    @Operation(summary = "Criar nova tarefa")
//    public ResponseEntity<TarefaDTO> criar(@Valid @RequestBody TarefaDTO dto) {
//        TarefaDTO criada = tarefaService.criar(dto);
//        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
//    }
//
//    @GetMapping
//    @Operation(summary = "Listar todas as tarefas")
//    public ResponseEntity<List<TarefaDTO>> listarTodas() {
//        return ResponseEntity.ok(tarefaService.listarTodas());
//    }
//
//    @GetMapping("/{id}")
//    @Operation(summary = "Buscar tarefa por ID")
//    public ResponseEntity<TarefaDTO> buscarPorId(@PathVariable Long id) {
//        return ResponseEntity.ok(tarefaService.buscarPorId(id));
//    }
//
//    @GetMapping("/ativas")
//    @Operation(summary = "Listar apenas tarefas ativas")
//    public ResponseEntity<List<TarefaDTO>> listarAtivas() {
//        return ResponseEntity.ok(tarefaService.listarAtivas());
//    }
//
//    @PutMapping("/{id}")
//    @Operation(summary = "Atualizar tarefa")
//    public ResponseEntity<TarefaDTO> atualizar(
//            @PathVariable Long id,
//            @Valid @RequestBody TarefaDTO dto) {
//        return ResponseEntity.ok(tarefaService.atualizar(id, dto));
//    }
//
//    @DeleteMapping("/{id}")
//    @Operation(summary = "Deletar tarefa")
//    public ResponseEntity<Void> deletar(@PathVariable Long id) {
//        tarefaService.deletar(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    @PatchMapping("/{id}/ativar")
//    @Operation(summary = "Ativar tarefa")
//    public ResponseEntity<Void> ativar(@PathVariable Long id) {
//        tarefaService.alterarStatus(id, true);
//        return ResponseEntity.ok().build();
//    }
//
//    @PatchMapping("/{id}/desativar")
//    @Operation(summary = "Desativar tarefa")
//    public ResponseEntity<Void> desativar(@PathVariable Long id) {
//        tarefaService.alterarStatus(id, false);
//        return ResponseEntity.ok().build();
//    }
//}
