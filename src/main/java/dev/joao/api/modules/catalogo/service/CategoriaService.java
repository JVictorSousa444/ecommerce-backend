package dev.joao.api.modules.catalogo.service;

import dev.joao.api.modules.catalogo.dto.CategoriaRequestDTO;
import dev.joao.api.modules.catalogo.dto.CategoriaResponseDTO;
import dev.joao.api.modules.catalogo.model.Categoria;
import dev.joao.api.modules.catalogo.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public CategoriaResponseDTO criar(CategoriaRequestDTO dto) {
        // Transforma DTO em Entity para salvar no banco
        Categoria categoria = new Categoria();
        categoria.setNome(dto.getNome());

        // O banco gera o ID aqui
        Categoria salva = categoriaRepository.save(categoria);

        // Transforma a Entity (com ID) em ResponseDTO para devolver ao Controller
        CategoriaResponseDTO response = new CategoriaResponseDTO();
        response.setId(salva.getId()); // Aqui pegamos o ID gerado!
        response.setNome(salva.getNome());

        return response;
    }

    public List<CategoriaResponseDTO> listarTodas() {
        return categoriaRepository.findAll().stream()
                .map(categoria -> new CategoriaResponseDTO(
                        categoria.getId(),
                        categoria.getNome()
                ))
                .collect(Collectors.toList());
    }
}