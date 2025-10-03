package com.example.gerenciador_tarefas.service;

import com.example.gerenciador_tarefas.model.Tarefa;
import com.example.gerenciador_tarefas.refository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository tarefaRepository;

    public List<Tarefa> buscarTodasTarefas() {
        return  tarefaRepository.findbyOrderByDataCriacaoDesc();
    }

    public Optional<Tarefa> buscarTarefaPorId(Long id){
        return tarefaRepository.findById(id);
    }
    public Tarefa criarTarefa(Tarefa tarefa){
        return  tarefaRepository.save(tarefa);
    }

    public Tarefa atulizarTarefa(Long id, Tarefa detalhesTarefa){
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada com id: " + id));

        tarefa.setTitulo(detalhesTarefa.getTitulo());
        tarefa.setDescricao(detalhesTarefa.getDescricao());
        tarefa.setConcluida(detalhesTarefa.isConcluida());
        return tarefaRepository.save(tarefa);
    }
    public void deletarTarefa(Long id) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada com id: " + id));
        tarefaRepository.delete(tarefa);

    }
    public List<Tarefa> buscarTarefaPorConclusao(boolean concluida) {
        return tarefaRepository.findByConcluida(concluida);
    }
    public Tarefa marcarComoConclida(Long id) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarafa não encontrada com id: + id"));
        tarefa.setConcluida(true);
        return tarefaRepository.save(tarefa);
    }
    public List<Tarefa> buscarTarefaPorTitulo(String titulo) {
        return tarefaRepository.findByTituloContainigIgnorCase(titulo);
    }


}
