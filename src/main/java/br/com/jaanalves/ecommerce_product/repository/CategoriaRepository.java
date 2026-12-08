package br.com.jaanalves.ecommerce_product.repository;

import br.com.jaanalves.ecommerce_product.entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    boolean existsByNomeIgnoreCase(String nome);
}
