package com.generation.projeto_final_bloco_02.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.generation.projeto_final_bloco_02.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    
    // Método para busca textual por nome exigido no escopo
    List<Produto> findAllByNomeContainingIgnoreCase(String nome);
}