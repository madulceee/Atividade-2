package com.mapeamentoRelacional.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.mapeamentoRelacional.Entity.TurmaEntity;
import com.mapeamentoRelacional.Repository.TurmaRepository;

@Service
public class TurmaService {
	//Query Method
	
	public List<TurmaEntity> buscarAlunosPorCidade (String cidade) {
	return TurmaRepository.findByCidade (cidade);

	}
	
	private final TurmaRepository turmaRepository;
	
    public TurmaService(TurmaRepository turmaRepository) {
		this.turmaRepository = turmaRepository;
	}

	public List<TurmaEntity> buscarTodos() {
        return turmaRepository.findAll();
    }

    public TurmaEntity buscarPorId(Long id) {
        Optional<TurmaEntity> item = turmaRepository.findById(id);
        return item.orElse(null);
    }

    public TurmaEntity salvar(TurmaEntity turma) {
        return turmaRepository.save(turma);
    }

    public TurmaEntity alterarTurma(Long id, TurmaEntity alterarIE) {
    	Optional<TurmaEntity> existeTurma = turmaRepository.findById(id);
    	if(existeTurma.isPresent()) {
    		TurmaEntity turma = existeTurma.get();
    		BeanUtils.copyProperties(alterarIE, turma, "id");
    		return turmaRepository.save(turma);
    	}
    	return null;
    }

    public Boolean deletar(Long id) {
        Optional<TurmaEntity> item = turmaRepository.findById(id);

        if (item.isPresent()) {
        	turmaRepository.deleteById(id);
            return true;
        }

        return false;
    }
}
