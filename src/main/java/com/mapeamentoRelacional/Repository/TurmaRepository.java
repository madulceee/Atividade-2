package com.mapeamentoRelacional.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapeamentoRelacional.Entity.TurmaEntity;

public interface TurmaRepository extends JpaRepository<TurmaEntity, Long> {
static List<TurmaEntity> findByCidade (String cidade) {
	// TODO Auto-generated method stub
	return null;
}
}
