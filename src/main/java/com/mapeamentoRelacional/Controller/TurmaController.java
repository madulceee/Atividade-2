package com.mapeamentoRelacional.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mapeamentoRelacional.Entity.TurmaEntity;
import com.mapeamentoRelacional.Service.TurmaService;

@RestController
@RequestMapping("/turma")
public class TurmaController {

    private final TurmaService turmaService;
    
  //Query Method
    @GetMapping("/cidade/{cidade}")
    public ResponseEntity<List<TurmaEntity>> buscarAlunosPorCidade (@PathVariable String cidade) {
    List<TurmaEntity> alunos = turmaService.buscarAlunosPorCidade (cidade);
    return ResponseEntity.ok(alunos);
    }

    public TurmaController(TurmaService turmaService) {
        this.turmaService = turmaService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<TurmaEntity> buscarPorId(@PathVariable Long id) {
        TurmaEntity turma = turmaService.buscarPorId(id);
        if (turma != null) {
            return ResponseEntity.ok(turma);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<TurmaEntity>> buscarTodos() {
        List<TurmaEntity> turmas = turmaService.buscarTodos();
        return ResponseEntity.ok(turmas);
    }

    @PostMapping
    public ResponseEntity<TurmaEntity> salvar(@RequestBody TurmaEntity turma) {
        TurmaEntity salvarTurma = turmaService.salvar(turma);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvarTurma);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TurmaEntity> alterarTurma(@PathVariable Long id, @RequestBody TurmaEntity turma) {
        TurmaEntity atualizaTurma = turmaService.alterarTurma(id, turma);
        if (atualizaTurma != null) {
            return ResponseEntity.ok(atualizaTurma);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletar = turmaService.deletar(id);
        if (deletar) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

