package dev.joao.api.modules.catalogo.controller;

import dev.joao.api.modules.catalogo.dto.ProdutoRequestDTO;
import dev.joao.api.modules.catalogo.dto.ProdutoResponseDTO;
import dev.joao.api.modules.catalogo.service.ProdutoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/produtos/")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping("criar")
    public ResponseEntity<ProdutoResponseDTO> salvar(@RequestBody ProdutoRequestDTO dto) {
        ProdutoResponseDTO response = produtoService.criar(dto);
        return ResponseEntity.ok(response);
    }
}