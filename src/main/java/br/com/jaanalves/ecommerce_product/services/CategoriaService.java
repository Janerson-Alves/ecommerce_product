package br.com.jaanalves.ecommerce_product.services;

import br.com.jaanalves.ecommerce_product.dto.CategoriaRequestDTO;
import br.com.jaanalves.ecommerce_product.dto.CategoriaResponseDTO;
import br.com.jaanalves.ecommerce_product.entities.Categoria;
import br.com.jaanalves.ecommerce_product.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    CategoriaRepository categoriaRepository;
    // Cadastro de Categorias
    public CategoriaResponseDTO cadastrarCategoria(CategoriaRequestDTO dto) {
        // Verfica se ja existe a categoria cadastrada
        if (categoriaRepository.existsByNomeIgnoreCase(dto.getNome())) {
            throw new IllegalArgumentException("Esta Categoria já existe. Favor cadastrar uma Categoria nova.");
        }
        // Converte um DTO para entities
        Categoria categoria = new Categoria();
        categoria.setNome(dto.getNome());
        // Salva a categoria no banco
        Categoria categoriaSalva = categoriaRepository.save(categoria);
        // Converte Entites para DTO
        return new CategoriaResponseDTO(
                categoriaSalva.getId(),
                categoriaSalva.getNome()
        );
    }

    // Listar categorias
    public List<CategoriaResponseDTO> listarCategoria() {
        List<Categoria> listaCategoria = categoriaRepository.findAll();

        return listaCategoria
                .stream()
                .map(t -> new CategoriaResponseDTO(t.getId(), t.getNome()))
                .toList();

    }



}
