package com.example.gerenciador_tarefas.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TarefaRequest {

    @NotBlank(message = "Titulo é obrigatório")
    private String titulo;

    private String descricao;
}
