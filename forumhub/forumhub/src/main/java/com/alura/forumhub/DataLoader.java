package com.alura.forumhub;

import com.alura.forumhub.model.Curso;
import com.alura.forumhub.model.Usuario;
import com.alura.forumhub.repository.CursoRepository;
import com.alura.forumhub.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner init(UsuarioRepository usuarioRepository,
                                  CursoRepository cursoRepository,
                                  PasswordEncoder passwordEncoder) {
        return args -> {
            // --- criar usuário admin se não existir
            String adminEmail = "admin@example.com";
            if (usuarioRepository.findByEmail(adminEmail).isEmpty()) {
                Usuario admin = Usuario.builder()
                        .name("Administrador")
                        .email(adminEmail)
                        .password(passwordEncoder.encode("admin123")) // senha: admin123
                        .role("ROLE_ADMIN")
                        .build();
                usuarioRepository.save(admin);
                System.out.println("Usuário admin criado (email=admin@example.com, senha=admin123)");
            } else {
                System.out.println("Usuário admin já existe (email=" + adminEmail + ")");
            }

            // --- criar um curso exemplo se não existir
            if (cursoRepository.count() == 0) {
                Curso curso = Curso.builder()
                        .name("Java")
                        .build();
                cursoRepository.save(curso);
                System.out.println("Curso exemplo criado: Java");
            } else {
                System.out.println("Já existem cursos no banco");
            }
        };
    }
}