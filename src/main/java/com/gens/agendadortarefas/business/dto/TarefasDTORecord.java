package com.gens.agendadortarefas.business.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.gens.agendadortarefas.infraestructure.enuns.StatusNotificacaoEnum;

import java.time.LocalDateTime;

public record TarefasDTORecord(
        String id,
        String nomeDaTarefa,
        String descricaoDaTarefa,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy'T'HH:mm:ss")
        LocalDateTime dataCriacao,
        @JsonFormat(shape=JsonFormat.Shape.STRING, pattern ="dd-MM-yyyy'T'HH:mm:ss")
        LocalDateTime dataEvento,
        String emailUsuario,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy'T'HH:mm:ss")
        LocalDateTime dataAlteracao,
        StatusNotificacaoEnum status){
        }
