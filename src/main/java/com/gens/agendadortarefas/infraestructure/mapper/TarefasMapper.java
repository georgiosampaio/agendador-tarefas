package com.gens.agendadortarefas.infraestructure.mapper;


import com.gens.agendadortarefas.business.dto.TarefasDTORecord;
import com.gens.agendadortarefas.infraestructure.entity.TarefasEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TarefasMapper {

    TarefasDTORecord para(TarefasEntity tarefasEntity);

    TarefasEntity paraTarefasEntity( TarefasDTORecord tarefasDTO);

    List<TarefasDTORecord> paraLista(List<TarefasEntity> tarefasEntities);

    List<TarefasEntity> paraListaTarefasEntity(List<TarefasDTORecord> tarefasDTOs);
}
