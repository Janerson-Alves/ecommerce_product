package br.com.jaanalves.ecommerce_product.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public class CategoriaResponseDTO {
    private Long id;
    @Schema(description = "Nome da Categoria", example = "Smartphones")
    private String nome;

    public CategoriaResponseDTO(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }

    public void setNome(String nome) { this.nome = nome; }
}
