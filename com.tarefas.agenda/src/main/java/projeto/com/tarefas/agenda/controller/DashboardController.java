//package projeto.com.tarefas.agenda.controller;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import projeto.com.tarefas.agenda.dto.DashboardDTO;
//
//@RestController
//@RequestMapping("/api/dashboard")
//@RequiredArgsConstructor
//@Tag(name = "Dashboard", description = "Informações gerais do sistema")
//public class DashboardController {
//
//    private final DashboardService dashboardService;
//
//    @GetMapping
//    @Operation(summary = "Obter dados do dashboard")
//    public ResponseEntity<DashboardDTO> obterDados() {
//        return ResponseEntity.ok(dashboardService.obterDadosDashboard());
//    }
//}
