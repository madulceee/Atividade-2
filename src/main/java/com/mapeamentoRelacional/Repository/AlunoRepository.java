package com.mapeamentoRelacional.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapeamentoRelacional.Entity.AlunoEntity;

public interface AlunoRepository extends JpaRepository<AlunoEntity, Long>{

}
