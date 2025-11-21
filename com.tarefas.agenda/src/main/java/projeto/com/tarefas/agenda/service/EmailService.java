//package projeto.com.tarefas.agenda.service;
//
//import jakarta.mail.MessagingException;
//import jakarta.mail.internet.MimeMessage;
//import lombok.RequiredArgsConstructor;
//import lombok.Value;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.mail.javamail.MimeMessageHelper;
//import org.springframework.stereotype.Service;
//import projeto.com.tarefas.agenda.model.Funcionario;
//
//import java.time.LocalDate;
//import java.time.format.DateTimeFormatter;
//
//@Service
//@RequiredArgsConstructor
//@Slf4j
//public class EmailService {
//
//    private final JavaMailSender mailSender;
//
//    @Value("${app.email.from}")
//    private String emailFrom;
//
//    @Value("${app.email.to}")
//    private String emailTo;
//
//    private static final DateTimeFormatter DATE_FORMATTER =
//            DateTimeFormatter.ofPattern("dd/MM/yyyy");
//
//    public void enviarNotificacaoAso(Funcionario funcionario) throws MessagingException {
//        MimeMessage message = mailSender.createMimeMessage();
//        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
//
//        helper.setFrom(emailFrom);
//        helper.setTo(emailTo);
//        helper.setSubject("🔔 Alerta: ASO Próximo do Vencimento - " + funcionario.getNome());
//
//        String htmlContent = construirCorpoEmail(funcionario);
//        helper.setText(htmlContent, true);
//
//        mailSender.send(message);
//        log.info("Email enviado com sucesso para funcionário: {}", funcionario.getNome());
//    }
//
//    private String construirCorpoEmail(Funcionario funcionario) {
//        LocalDate proximoVencimento = funcionario.getProximoVencimentoAso();
//
//        return """
//            <!DOCTYPE html>
//            <html>
//            <head>
//                <meta charset="UTF-8">
//                <style>
//                    body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }
//                    .container { max-width: 600px; margin: 0 auto; padding: 20px; }
//                    .header { background-color: #e74c3c; color: white; padding: 20px; text-align: center; border-radius: 5px 5px 0 0; }
//                    .content { background-color: #f9f9f9; padding: 30px; border: 1px solid #ddd; }
//                    .info-box { background-color: white; padding: 15px; margin: 15px 0; border-left: 4px solid #e74c3c; }
//                    .info-label { font-weight: bold; color: #555; }
//                    .info-value { color: #333; margin-left: 10px; }
//                    .alert { background-color: #fff3cd; border: 1px solid #ffc107; padding: 15px; border-radius: 5px; margin: 20px 0; }
//                    .footer { text-align: center; padding: 20px; color: #777; font-size: 12px; }
//                    .button { display: inline-block; padding: 12px 24px; background-color: #e74c3c; color: white; text-decoration: none; border-radius: 5px; margin: 15px 0; }
//                </style>
//            </head>
//            <body>
//                <div class="container">
//                    <div class="header">
//                        <h1>⚠️ Alerta de ASO</h1>
//                        <p>Atenção: ASO próximo do vencimento</p>
//                    </div>
//
//                    <div class="content">
//                        <div class="alert">
//                            <strong>⏰ Ação necessária:</strong> O ASO do funcionário abaixo está próximo do vencimento.
//                            Por favor, agende o exame ocupacional com a clínica o mais breve possível.
//                        </div>
//
//                        <div class="info-box">
//                            <p><span class="info-label">👤 Funcionário:</span><span class="info-value">%s</span></p>
//                            <p><span class="info-label">🆔 CPF:</span><span class="info-value">%s</span></p>
//                            <p><span class="info-label">💼 Cargo:</span><span class="info-value">%s</span></p>
//                            <p><span class="info-label">🏢 Departamento:</span><span class="info-value">%s</span></p>
//                            <p><span class="info-label">📅 Data de Admissão:</span><span class="info-value">%s</span></p>
//                            <p><span class="info-label">🔔 Vencimento do ASO:</span><span class="info-value" style="color: #e74c3c; font-weight: bold;">%s</span></p>
//                        </div>
//
//                        <div style="margin-top: 25px; padding: 15px; background-color: #e8f4f8; border-radius: 5px;">
//                            <p><strong>📋 Próximos passos:</strong></p>
//                            <ol>
//                                <li>Entre em contato com a clínica ocupacional</li>
//                                <li>Agende o exame ASO periódico</li>
//                                <li>Comunique o funcionário sobre a data do exame</li>
//                                <li>Após realização, atualize o sistema com a nova data</li>
//                            </ol>
//                        </div>
//                    </div>
//
//                    <div class="footer">
//                        <p>Este é um email automático do Sistema de Gestão de ASO</p>
//                        <p>Por favor, não responda este email</p>
//                        <p>Data de envio: %s</p>
//                    </div>
//                </div>
//            </body>
//            </html>
//            """.formatted(
//                funcionario.getNome(),
//                formatarCpf(funcionario.getCpf()),
//                funcionario.getCargo(),
//                funcionario.getDepartamento(),
//                funcionario.getDataAdmissao().format(DATE_FORMATTER),
//                proximoVencimento.format(DATE_FORMATTER),
//                LocalDate.now().format(DATE_FORMATTER)
//        );
//    }
//
//    private String formatarCpf(String cpf) {
//        if (cpf == null || cpf.length() != 11) {
//            return cpf;
//        }
//        return cpf.substring(0, 3) + "." +
//                cpf.substring(3, 6) + "." +
//                cpf.substring(6, 9) + "-" +
//                cpf.substring(9);
//    }
//}
