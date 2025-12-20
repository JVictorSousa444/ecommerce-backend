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
        Categoria categoria = new Categoria();
        categoria.setNome(dto.getNome());

        Categoria salva = categoriaRepository.save(categoria);

        CategoriaResponseDTO response = new CategoriaResponseDTO();
        response.setId(salva.getId()); // Aqui pegamos o ID gerado!
        response.setNome(salva.getNome());

        return response;
    }

    public List<CategoriaResponseDTO> listarTodas() {

        List<Categoria> categorias = categoriaRepository.findAll();

        if(categorias.isEmpty()){
            throw new RuntimeException("Nenhuma Categoria encontrada");
        }

        return categorias.stream()
                .map(this::converterParaResponse)
                .collect(Collectors.toList());
    }

    private CategoriaResponseDTO converterParaResponse(Categoria categoria) {
        CategoriaResponseDTO response = new CategoriaResponseDTO();
        response.setId(categoria.getId());
        response.setNome(categoria.getNome());
        return response;
    }
}