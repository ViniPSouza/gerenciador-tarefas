package com.example.gerenciador_tarefas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "tarefas")
public class Tarefa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "Titulo é obrigatório")
    private String titulo;

    private String descricao;

    private  boolean concluida = false;

    private LocalDateTime dataCriacao;

    private  LocalDateTime dataAtualizacao;

    private  LocalDateTime dataConclusao;


    @PrePersist
    protected  void aoCriar(){
        dataCriacao = LocalDateTime.now();
        dataAtualizacao = LocalDateTime.now();
    }
    @PrePersist
    protected  void aoAtualizacao(){
        dataAtualizacao = LocalDateTime.now();
        if (concluida && dataConclusao == null){
            dataConclusao = LocalDateTime.now();
        }
    }

}
