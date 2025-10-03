package com.example.gerenciador_tarefas.refository;

import com.example.gerenciador_tarefas.model.tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TarefaRepository extends JpaRepository<tarefa, Long> {
    List<tarefa> findByConcluida(boolean concluida);
    List<tarefa> findByTituloContainigIgnorCase(String titulo);
    List<tarefa> findbyOrderByDataCriacaoDesc();
}
