package br.com.jaanalves.ecommerce_product.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public class CategoriaRequestDTO {
    @NotBlank
    @Schema(description = "Nome da Categoria", example = "Smartphones")
    private String nome;

    public CategoriaRequestDTO(String nome) {
        this.nome = nome;
    }

    public CategoriaRequestDTO() {}

    public String getNome() { return nome; }

    public void setNome(String nome) { this.nome = nome; }
}
