package dev.joao.api.security.usuario.controller;


import dev.joao.api.security.usuario.dto.UsuarioRequestDTO;
import dev.joao.api.security.usuario.dto.UsuarioResponseDTO;
import dev.joao.api.security.usuario.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/usuarios/") // Simplifiquei a rota para /usuarios
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("criar")
    public ResponseEntity<UsuarioResponseDTO> criarUsuario(@RequestBody UsuarioRequestDTO dto) {
        // O Controller agora é apenas uma linha de execução
        UsuarioResponseDTO response = usuarioService.registrarNovoUsuario(dto);
        return ResponseEntity.status(201).body(response);
    }

    @GetMapping("listar")
    public ResponseEntity<List<UsuarioResponseDTO>> listarUsuarios() {
        List<UsuarioResponseDTO> usuarios = usuarioService.listarUsuarios();
        return ResponseEntity.ok(usuarios);
    }
}