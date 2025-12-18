package dev.joao.api.security.usuario.service;


import dev.joao.api.security.usuario.dto.UsuarioRequestDTO;
import dev.joao.api.security.usuario.dto.UsuarioResponseDTO;
import dev.joao.api.security.usuario.model.Role;
import dev.joao.api.security.usuario.model.Usuario;
import dev.joao.api.security.usuario.repository.RoleRepository;
import dev.joao.api.security.usuario.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UsuarioResponseDTO registrarNovoUsuario(UsuarioRequestDTO dto) {
        // 1. Lógica de busca de Roles movida para cá
        Set<Role> roles = dto.getRoles().stream()
                .map(nome -> roleRepository.findByNome(nome)
                        .orElseThrow(() -> new RuntimeException("Role não encontrada: " + nome)))
                .collect(Collectors.toSet());

        // 2. Criação da entidade
        Usuario usuario = new Usuario();
        usuario.setUsername(dto.getUsername());
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
        usuario.setRoles(roles);
        usuario.setEnabled(true);

        Usuario salvo = usuarioRepository.save(usuario);

        // 3. Conversão para o DTO de saída
        return new UsuarioResponseDTO(
                salvo.getId(),
                salvo.getUsername(),
                salvo.getRoles().stream().map(Role::getNome).collect(Collectors.toSet())
        );
    }

    public List<UsuarioResponseDTO> listarUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(usuario -> new UsuarioResponseDTO(
                        usuario.getId(),
                        usuario.getUsername(),
                        usuario.getRoles().stream().map(Role::getNome).collect(Collectors.toSet())
                ))
                .collect(Collectors.toList());
    }
}