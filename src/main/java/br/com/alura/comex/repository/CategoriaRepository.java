package br.com.alura.comex.repository;

import br.com.alura.comex.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Set;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    boolean existsByNome(String nome);

    @Query("SELECT count(e) FROM Categoria e WHERE e.id IN :listaDeIds AND e.ativo = true")
    long contarAtivosComIdsEspecificos(@Param("listaDeIds") Collection<Long> listaDeIds);

    List<Categoria> findByAtivoTrue();

}
