package com.mapeamentoRelacional.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.mapeamentoRelacional.Entity.AlunoEntity;
import com.mapeamentoRelacional.Repository.AlunoRepository;
import com.mapeamentoRelacional.Repository.TurmaRepository;

@Service
public class AlunoService {
	
private final AlunoRepository alunoRepository = null;
private AlunoRepository AlunoRepository;
	
    {
		this.AlunoRepository = AlunoRepository;
	}

	public List<AlunoEntity> buscarTodos() {
        return AlunoRepository.findAll();
    }

    public AlunoEntity buscarPorId(Long id) {
        Optional<AlunoEntity> item = AlunoRepository.findById(id);
        return item.orElse(null);
    }

    public AlunoEntity salvar(AlunoEntity aluno) {
        return AlunoRepository.save(aluno);
    }

    public AlunoEntity alterarAluno(Long id, AlunoEntity alterarIE) {
    	Optional<AlunoEntity> existeAluno = AlunoRepository.findById(id);
    	if(existeAluno.isPresent()) {
    		AlunoEntity aluno = existeAluno.get();
    		BeanUtils.copyProperties(alterarIE, aluno, "id");
    		return AlunoRepository.save(aluno);
    	}
    	return null;
    }

    public Boolean deletar(Long id) {
        Optional<AlunoEntity> item = AlunoRepository.findById(id);

        if (item.isPresent()) {
        	AlunoRepository.deleteById(id);
            return true;
        }

        return false;
    }
}

