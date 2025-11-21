//package projeto.com.tarefas.agenda.service;
//
//import jakarta.persistence.EntityNotFoundException;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//import projeto.com.tarefas.agenda.model.Tarefa;
//import projeto.com.tarefas.agenda.repository.FuncionarioRepository;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.time.LocalTime;
//import java.util.List;
//
//@Service
//public class TarefaService {
//
//    @Autowired
//    private FuncionarioRepository repository;
//
//    @Autowired
//    private EmailService emailService;
//
//    public ResponseEntity salvar(Tarefa tarefa) {
//        Tarefa salvar = repository.save(tarefa);
//
//        // Enviar e-mail
//        String corpo = String.format("""
//                Olá!
//
//                Sua tarefa foi registrada com sucesso.
//
//                📌 Descrição: %s
//                🕒 Data/Hora: %s
//                ✅ Status: %s
//                """,
//                salvar.getDescricao(),
//                salvar.getDataHora().toString(),
//                salvar.isConcluida() ? "Concluída" : "Pendente"
//        );
//
//        emailService.enviarEmail(salvar.getEmailUsuario(), "Nova Tarefa Agendada", corpo);
//
//        return salvar;
//    }
//
//    public List<Tarefa> listarTodas() {
//        return repository.findAll();
//    }
//
//    public Tarefa buscarPorId(Long id) {
//        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Tarefa não encontrada"));
//    }
//
//    public void deletar(Long id) {
//        if (!repository.existsById(id)) {
//            throw new EntityNotFoundException("Tarefa não encontrada");
//        }
//        repository.deleteById(id);
//    }
//
//    public List<Tarefa> listarPorData(LocalDate data) {
//        LocalDateTime inicio = data.atStartOfDay();
//        LocalDateTime fim = data.atTime(LocalTime.MAX);
//        return repository.findByDataHoraBetween(inicio, fim);
//    }
//}
