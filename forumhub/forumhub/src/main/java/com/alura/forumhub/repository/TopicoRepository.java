package com.alura.forumhub.repository;

import com.alura.forumhub.model.Topico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    Page<Topico> findAll(Pageable pageable);
    boolean existsByTitleAndMessage(String title, String message);
}