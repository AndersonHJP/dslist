package projeto.com.tarefas.agenda.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import projeto.com.tarefas.agenda.enums.StatusNotificacao;
import projeto.com.tarefas.agenda.model.Funcionario;
import projeto.com.tarefas.agenda.model.Notificacao;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface NotificacaoRepository extends JpaRepository<Notificacao, Long> {

    List<Notificacao> findByFuncionario(Funcionario funcionario);

    List<Notificacao> findByStatus(StatusNotificacao status);

    List<Notificacao> findByDataEnvioBetween(LocalDateTime inicio, LocalDateTime fim);

    boolean existsByFuncionarioAndDataVencimentoAsoAndStatus(
            Funcionario funcionario,
            LocalDateTime dataVencimento,
            StatusNotificacao status
    );

    @Query("SELECT COUNT(n) FROM Notificacao n WHERE n.status = 'ENVIADA'")
    Integer countNotificacoesEnviadas();

    @Query("SELECT COUNT(n) FROM Notificacao n WHERE n.status = 'FALHA'")
    Integer countNotificacoesFalhas();

    @Query("SELECT COUNT(n) FROM Notificacao n " +
            "WHERE DATE(n.dataEnvio) = :data " +
            "AND n.status = 'ENVIADA'")
    Integer countNotificacoesEnviadasNoDia(LocalDate data);
}