package br.edu.ifsp.scl.rede_museu.model.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.edu.ifsp.scl.rede_museu.model.domain.Obra;

public interface ObraDAO extends JpaRepository<Obra, Long> {

    @Query("SELECT o FROM Obra o JOIN o.exposicao e WHERE e.id = :idExposicao")
    List<Obra> findByExposicao_Id(@Param("idExposicao") Long idExposicao);

    boolean existsByExposicao_Id(Long idExposicao);
}