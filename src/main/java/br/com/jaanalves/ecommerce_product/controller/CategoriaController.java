package br.com.jaanalves.ecommerce_product.controller;

import br.com.jaanalves.ecommerce_product.dto.CategoriaRequestDTO;
import br.com.jaanalves.ecommerce_product.dto.CategoriaResponseDTO;
import br.com.jaanalves.ecommerce_product.repository.CategoriaRepository;
import br.com.jaanalves.ecommerce_product.services.CategoriaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
@Tag(name = "Categorias", description = "Gerenciamento de categorias de produtos")
public class CategoriaController {

    @Autowired
    CategoriaService categoriaService;

    @Autowired
    CategoriaRepository categoriaRepository;

    @Operation(summary = "Cadastro de categorias", description = "Realiza cadastros de categorias e salva no banco.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Categoria cadastrado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos ou categoria já existente")
    })

    @PostMapping
    public ResponseEntity cadastrarCategoria(@Valid @RequestBody CategoriaRequestDTO categoriadto) {
        categoriaService.cadastrarCategoria(categoriadto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Categoria Cadastrado com Sucesso.");
    }

    @Operation(summary = "Lista categorias cadastradas", description = "Lista as categorias cadastradas.")

    @GetMapping
    public ResponseEntity<List<CategoriaResponseDTO>> listarCategoria() {
        List<CategoriaResponseDTO> listarCategorias = categoriaService.listarCategoria();
        return ResponseEntity.ok().body(listarCategorias);
    }

}
