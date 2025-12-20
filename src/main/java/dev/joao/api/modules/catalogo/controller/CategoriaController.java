package dev.joao.api.modules.catalogo.controller;

import dev.joao.api.modules.catalogo.dto.CategoriaRequestDTO;
import dev.joao.api.modules.catalogo.dto.CategoriaResponseDTO;
import dev.joao.api.modules.catalogo.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias/")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @PostMapping("criar")
    public ResponseEntity<CategoriaResponseDTO> salvar(@Valid  @RequestBody CategoriaRequestDTO dto) {
        CategoriaResponseDTO response = categoriaService.criar(dto);
        return ResponseEntity.status(201).body(response);
    }

    @GetMapping("listar-todos")
    public ResponseEntity<List<CategoriaResponseDTO>> listar() {
        List<CategoriaResponseDTO> categorias = categoriaService.listarTodas();
        return ResponseEntity.ok(categorias);
    }


}