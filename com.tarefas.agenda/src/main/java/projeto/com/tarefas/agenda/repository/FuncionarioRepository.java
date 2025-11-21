package projeto.com.tarefas.agenda.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import projeto.com.tarefas.agenda.model.Funcionario;
import projeto.com.tarefas.agenda.model.Tarefa;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

    Optional<Funcionario> findByCpf(String cpf);

    List<Funcionario> findByAtivoTrue();

    List<Funcionario> findByTarefa(Tarefa tarefa);

    List<Funcionario> findByTarefaAndAtivoTrue(Tarefa tarefa, Boolean ativo);

    List<Funcionario> findByDepartamento(String departamento);

    @Query("SELECT f FROM Funcionario f WHERE f.ativo = true AND f.tarefa.ativa = true")
    List<Funcionario> findAllAtivos();

    @Query("SELECT COUNT(f) FROM Funcionario f WHERE f.ativo = true")
    Integer countFuncionariosAtivos();

    @Query("SELECT f FROM Funcionario f " +
            "WHERE f.tarefa.id = :tarefaId " +
            "AND f.ativo = true " +
            "ORDER BY f.nome")
    List<Funcionario> findAtivosByTarefaId(@Param("tarefaId") Long tarefaId);

    boolean existsByCpf(String cpf);
}