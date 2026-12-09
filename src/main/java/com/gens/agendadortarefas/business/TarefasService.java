package com.gens.agendadortarefas.business;

import com.gens.agendadortarefas.business.dto.TarefasDTORecord;
import com.gens.agendadortarefas.business.exceptions.ResourceNotFoundException;
import com.gens.agendadortarefas.infraestructure.entity.TarefasEntity;
import com.gens.agendadortarefas.infraestructure.enuns.StatusNotificacaoEnum;
import com.gens.agendadortarefas.infraestructure.mapper.TarefaUpdateMapper;
import com.gens.agendadortarefas.infraestructure.mapper.TarefasMapper;
import com.gens.agendadortarefas.infraestructure.repository.TarefasRepository;
import com.gens.agendadortarefas.infraestructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefasService {

    private final TarefasRepository tarefasRepository;
    private final TarefasMapper tarefasMapper;
    private final JwtUtil jwtUtil;
    private final TarefaUpdateMapper tarefaUpdateMapper;

    public TarefasDTORecord gravarTarefa(String token,  TarefasDTORecord tarefasDTORecord) {
        String emailUsuario = jwtUtil.extrairEmailDoToken(token.substring(7));
        TarefasDTORecord tarefasDTOFinal = new TarefasDTORecord(null, tarefasDTORecord.nomeDaTarefa(),
                tarefasDTORecord.descricaoDaTarefa(), LocalDateTime.now(), tarefasDTORecord.dataEvento(),
                emailUsuario, null, StatusNotificacaoEnum.PENDENTE);

        TarefasEntity tarefasEntity = tarefasMapper.paraTarefasEntity(tarefasDTOFinal);

        return tarefasMapper.para(
                tarefasRepository.save(tarefasEntity));
    }

    public List<TarefasDTORecord> buscarTarefasPorPeriodo(LocalDateTime dataInicio, LocalDateTime dataFim) {
        List<TarefasEntity> tarefasEntities = tarefasRepository.findByDataEventoBetweenAndStatus(
                dataInicio, dataFim, StatusNotificacaoEnum.PENDENTE);
        return tarefasMapper.paraLista(tarefasEntities);
    }

    public List<TarefasDTORecord> buscasTarefasEmail(String token) {
        String emailUsuario = jwtUtil.extrairEmailDoToken(token.substring(7));
        List<TarefasEntity> tarefasEntities = tarefasRepository.findByEmailUsuario(emailUsuario);
        return tarefasMapper.paraLista(tarefasEntities);
    }

    public void deletaTarefasPorId(String id) {
        if (!tarefasRepository.existsById(id)) {
            throw new ResourceNotFoundException("Tarefa não encontrada. ID: " + id);
        }
        tarefasRepository.deleteById(id);
    }

    public TarefasDTORecord atualizarStatusTarefa(String id, StatusNotificacaoEnum novoStatus) {
        TarefasEntity tarefaExistente = tarefasRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada. ID: " + id));

        tarefaExistente.setStatus(novoStatus);
        TarefasEntity tarefaAtualizada = tarefasRepository.save(tarefaExistente);

        return tarefasMapper.para(tarefaAtualizada);
    }

    public TarefasDTORecord updateTarefasId(String id,  TarefasDTORecord tarefasDTORecord) {
        TarefasEntity tarefaExistente = tarefasRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada. ID: " + id));

        tarefaUpdateMapper.updateTarefas(tarefasDTORecord, tarefaExistente);

        TarefasEntity tarefaAtualizada = tarefasRepository.save(tarefaExistente);

        return tarefasMapper.para(tarefaAtualizada);
    }


}


