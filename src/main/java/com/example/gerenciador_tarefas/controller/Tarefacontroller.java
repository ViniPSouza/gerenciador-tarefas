package com.example.gerenciador_tarefas.controller;

import com.example.gerenciador_tarefas.dto.TarefaRequest;
import com.example.gerenciador_tarefas.model.Tarefa;
import com.example.gerenciador_tarefas.service.TarefaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tarefas")
@CrossOrigin(origins = "*")
public class Tarefacontroller {
    @Autowired
    private TarefaService tarefaService;

    @GetMapping
    public List<Tarefa> listarTodasTarefas() {
        return tarefaService.buscarTodasTarefas();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarTarefaPorId(@PathVariable Long id) {
        Optional<Tarefa> tarefa = tarefaService.buscarTarefaPorId(id);
        return tarefa.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping
    public Tarefa criarTarefa(@Valid @RequestBody TarefaRequest tarefaRequest) {
        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo(tarefaRequest.getTitulo());
        tarefa.setDescricao(tarefaRequest.getDescricao());
        return tarefaService.criarTarefa(tarefa);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable Long id,
                                                  @Valid @RequestBody TarefaRequest tarefaRequest){
        try {
            Tarefa detalhesTarefa = new Tarefa();
            detalhesTarefa.setTitulo(tarefaRequest.getTitulo());
            detalhesTarefa.setDescricao(tarefaRequest.getDescricao());

            Tarefa tarefaAtualizada = tarefaService.atulizarTarefa(id, detalhesTarefa);
            return ResponseEntity.ok(tarefaAtualizada);
        }catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTarefa(@PathVariable Long id) {
        try {
            tarefaService.deletarTarefa(id);
            return ResponseEntity.noContent().build();
        }catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }
    @PatchMapping("/{id}/concluir")
    public ResponseEntity<Tarefa> marcarComoConcluida(@PathVariable Long id) {
        try {

            Tarefa tarefaConclida = tarefaService.marcarComoConclida(id);
            return ResponseEntity.ok(tarefaConclida);
        }catch (RuntimeException e) {
            return  ResponseEntity.notFound().build();
        }
    }
    @GetMapping("/status/{concluida}")
    public List<Tarefa> buscarTarefaPorStatus(@PathVariable boolean concluida) {
       return tarefaService.buscarTarefaPorConclusao(concluida);
    }

    @GetMapping("/buscar")
    public List<Tarefa> buscarTarefaPortitulo(@RequestParam String titulo) {
        return  tarefaService.buscarTarefaPorTitulo(titulo);
    }

}
