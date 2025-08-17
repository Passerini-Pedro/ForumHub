package com.alura.forumhub.controller;

import com.alura.forumhub.dto.*;
import com.alura.forumhub.model.Usuario;
import com.alura.forumhub.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public Page<UsuarioResponseDto> listar(@RequestParam(defaultValue = "0") int page,
                                           @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return usuarioService.listar(pageable).map(this::toDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDto> buscar(@PathVariable Long id) {
        return usuarioService.buscarPorId(id)
                .map(u -> ResponseEntity.ok(toDto(u)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody @Valid UsuarioRequestDto dto) {
        if (usuarioService.existeDuplicado(dto.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Usuário duplicado");
        }

        Usuario usuario = new Usuario();
        usuario.setName(dto.getName());
        usuario.setEmail(dto.getEmail());
        // set outros campos do dto se houverem...

        Usuario salvo = usuarioService.salvar(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(salvo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody @Valid UsuarioUpdateDto dto) {
        Optional<Usuario> opt = usuarioService.buscarPorId(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        Usuario usuario = opt.get();

        usuario.setName(dto.getName());
        usuario.setEmail(dto.getEmail());
        // atualizar outros campos se necessário...

        Usuario atualizado = usuarioService.salvar(usuario);
        return ResponseEntity.ok(toDto(atualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        Optional<Usuario> opt = usuarioService.buscarPorId(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();

        usuarioService.deletar(opt.get());
        return ResponseEntity.ok().build();
    }

    private UsuarioResponseDto toDto(Usuario u) {
        return new UsuarioResponseDto(
                u.getId(),
                u.getName(),
                u.getEmail(),
                u.getCreatedAt()
        );
    }
}