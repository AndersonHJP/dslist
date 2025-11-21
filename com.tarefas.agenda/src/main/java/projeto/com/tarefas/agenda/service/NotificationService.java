//package projeto.com.tarefas.agenda.service;
//
//import jakarta.mail.MessagingException;
//import lombok.RequiredArgsConstructor;
//import lombok.Value;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import projeto.com.tarefas.agenda.enums.StatusNotificacao;
//import projeto.com.tarefas.agenda.model.Funcionario;
//import projeto.com.tarefas.agenda.model.Notificacao;
//import projeto.com.tarefas.agenda.repository.FuncionarioRepository;
//import projeto.com.tarefas.agenda.repository.NotificacaoRepository;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//@Slf4j
//public class NotificationService {
//
//    private final FuncionarioRepository funcionarioRepository;
//    private final NotificacaoRepository notificacaoRepository;
//    private final EmailService emailService;
//
//    @Value("${app.notification.days-before}")
//    private int diasAntecedencia;
//
//    @Value("${app.email.to}")
//    private String emailDestinatario;
//
//    /**
//     * Verifica funcionários que precisam de notificação e envia emails
//     */
//    @Transactional
//    public void verificarEEnviarNotificacoes() {
//        log.info("Iniciando verificação de ASOs para notificação...");
//
//        List<Funcionario> funcionarios = funcionarioRepository.findByAtivoTrue();
//        int notificacoesEnviadas = 0;
//        int erros = 0;
//
//        for (Funcionario funcionario : funcionarios) {
//            try {
//                if (funcionario.isAsoProximoVencimento(diasAntecedencia)) {
//                    if (deveEnviarNotificacao(funcionario)) {
//                        enviarNotificacao(funcionario);
//                        notificacoesEnviadas++;
//                    }
//                }
//            } catch (Exception e) {
//                log.error("Erro ao processar funcionário {}: {}",
//                        funcionario.getNome(), e.getMessage());
//                erros++;
//            }
//        }
//
//        log.info("Verificação concluída. Notificações enviadas: {}, Erros: {}",
//                notificacoesEnviadas, erros);
//    }
//
//    /**
//     * Verifica se deve enviar notificação (evita duplicatas)
//     */
//    private boolean deveEnviarNotificacao(Funcionario funcionario) {
//        LocalDateTime dataVencimento = funcionario.getProximoVencimentoAso()
//                .atStartOfDay();
//
//        return !notificacaoRepository.existsByFuncionarioAndDataVencimentoAsoAndStatus(
//                funcionario,
//                dataVencimento,
//                StatusNotificacao.ENVIADA
//        );
//    }
//
//    /**
//     * Envia notificação e registra no banco
//     */
//    @Transactional
//    public void enviarNotificacao(Funcionario funcionario) {
//        Notificacao notificacao = Notificacao.builder()
//                .funcionario(funcionario)
//                .dataEnvio(LocalDateTime.now())
//                .dataVencimentoAso(funcionario.getProximoVencimentoAso().atStartOfDay())
//                .emailDestinatario(emailDestinatario)
//                .status(StatusNotificacao.PENDENTE)
//                .tentativas(1)
//                .build();
//
//        try {
//            emailService.enviarNotificacaoAso(funcionario);
//            notificacao.setStatus(StatusNotificacao.ENVIADA);
//            log.info("Notificação enviada com sucesso para: {}", funcionario.getNome());
//        } catch (MessagingException e) {
//            notificacao.setStatus(StatusNotificacao.FALHA);
//            notificacao.setMensagemErro(e.getMessage());
//            log.error("Falha ao enviar notificação para {}: {}",
//                    funcionario.getNome(), e.getMessage());
//        }
//
//        notificacaoRepository.save(notificacao);
//    }
//
//    /**
//     * Retorna lista de funcionários que precisam de ASO
//     */
//    public List<Funcionario> getFuncionariosComAsoVencendo() {
//        return funcionarioRepository.findByAtivoTrue().stream()
//                .filter(f -> f.isAsoProximoVencimento(diasAntecedencia))
//                .toList();
//    }
//
//    /**
//     * Retenta envio de notificações que falharam
//     */
//    @Transactional
//    public void retentarNotificacoesFalhadas() {
//        List<Notificacao> notificacoesFalhadas = notificacaoRepository
//                .findByStatus(StatusNotificacao.FALHA);
//
//        for (Notificacao notificacao : notificacoesFalhadas) {
//            if (notificacao.getTentativas() < 3) {
//                try {
//                    emailService.enviarNotificacaoAso(notificacao.getFuncionario());
//                    notificacao.setStatus(StatusNotificacao.ENVIADA);
//                    notificacao.setMensagemErro(null);
//                    log.info("Reenvio bem-sucedido para: {}",
//                            notificacao.getFuncionario().getNome());
//                } catch (MessagingException e) {
//                    notificacao.setTentativas(notificacao.getTentativas() + 1);
//                    notificacao.setMensagemErro(e.getMessage());
//                    log.error("Falha no reenvio para {}: {}",
//                            notificacao.getFuncionario().getNome(), e.getMessage());
//                }
//                notificacaoRepository.save(notificacao);
//            }
//        }
//    }
//}
