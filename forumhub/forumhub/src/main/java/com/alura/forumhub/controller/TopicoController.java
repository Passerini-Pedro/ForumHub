package com.alura.forumhub.controller;

import com.alura.forumhub.dto.*;
import com.alura.forumhub.model.*;
import com.alura.forumhub.repository.*;
import com.alura.forumhub.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService topicoService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @GetMapping
    public Page<TopicoResponseDto> listar(@RequestParam(defaultValue = "0") int page,
                                          @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return topicoService.listar(pageable).map(this::toDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoResponseDto> buscar(@PathVariable Long id) {
        return topicoService.buscarPorId(id)
                .map(t -> ResponseEntity.ok(toDto(t)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody @Valid TopicoRequestDto dto) {
        if (topicoService.existeDuplicado(dto.getTitle(), dto.getMessage())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Tópico duplicado");
        }

        // 🔹 Por enquanto usa um usuário fixo (id=1)
        Usuario autor = usuarioRepository.findById(1L).orElse(null);
        if (autor == null) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Usuário não encontrado");

        Curso curso = cursoRepository.findById(dto.getCourseId()).orElse(null);
        if (curso == null) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Curso não encontrado");

        Topico topico = Topico.builder()
                .title(dto.getTitle())
                .message(dto.getMessage())
                .author(autor)
                .course(curso)
                .status(TopicoStatus.NAO_RESPONDIDO)
                .build();

        Topico salvo = topicoService.salvar(topico);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(salvo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody @Valid TopicoUpdateDto dto) {
        Optional<Topico> opt = topicoService.buscarPorId(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        Topico topico = opt.get();

        topico.setTitle(dto.getTitle());
        topico.setMessage(dto.getMessage());
        Topico atualizado = topicoService.salvar(topico);
        return ResponseEntity.ok(toDto(atualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        Optional<Topico> opt = topicoService.buscarPorId(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();

        topicoService.deletar(opt.get());
        return ResponseEntity.ok().build();
    }

    private TopicoResponseDto toDto(Topico t) {
        return new TopicoResponseDto(
                t.getId(),
                t.getTitle(),
                t.getMessage(),
                t.getCourse() != null ? t.getCourse().getName() : null,
                t.getAuthor() != null ? t.getAuthor().getName() : null,
                t.getCreatedAt()
        );
    }
}