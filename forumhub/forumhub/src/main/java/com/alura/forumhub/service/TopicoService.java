package com.alura.forumhub.service;

import com.alura.forumhub.model.Topico;
import com.alura.forumhub.repository.TopicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository topicoRepository;

    public Page<Topico> listar(Pageable pageable) {
        return topicoRepository.findAll(pageable);
    }

    public Optional<Topico> buscarPorId(Long id) {
        return topicoRepository.findById(id);
    }

    public Topico salvar(Topico topico) {
        return topicoRepository.save(topico);
    }

    public void deletar(Topico topico) {
        topicoRepository.delete(topico);
    }

    public boolean existeDuplicado(String title, String message) {
        return topicoRepository.existsByTitleAndMessage(title, message);
    }
}