package com.mapeamentoRelacional.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapeamentoRelacional.Entity.AlunoEntity;

public interface AlunoRepository extends JpaRepository<AlunoEntity, Long> {
List<AlunoEntity> findByCidade (String cidade);
}

