package dev.joao.api.modules.catalogo.controller;

import dev.joao.api.modules.catalogo.dto.ProdutoRequestDTO;
import dev.joao.api.modules.catalogo.dto.ProdutoResponseDTO;
import dev.joao.api.modules.catalogo.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
//@CrossOrigin(origins = "http://localhost:4200")
@CrossOrigin(origins = "http://10.0.0.222:4200")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping("criar")
    public ResponseEntity<ProdutoResponseDTO> salvar(@Valid @RequestBody ProdutoRequestDTO dto) {
        ProdutoResponseDTO produtoResponse = produtoService.criar(dto);
        return ResponseEntity.ok(produtoResponse);
    }

    @GetMapping("/listar-todos")
    public ResponseEntity<List<ProdutoResponseDTO>> listarTodosProdutos() {
        List<ProdutoResponseDTO> produtosResponse = produtoService.listarTodosProdutos();
        return ResponseEntity.ok(produtosResponse);
    }
}