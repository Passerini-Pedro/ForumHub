package com.alura.forumhub.service;

import com.alura.forumhub.model.Curso;
import com.alura.forumhub.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public Page<Curso> listar(Pageable pageable) {
        return cursoRepository.findAll(pageable);
    }

    public Optional<Curso> buscarPorId(Long id) {
        return cursoRepository.findById(id);
    }

    public Curso salvar(Curso curso) {
        return cursoRepository.save(curso);
    }

    public void deletar(Curso curso) {
        cursoRepository.delete(curso);
    }

    public boolean existeDuplicado(String name) {
        return cursoRepository.existsByName(name);
    }
}