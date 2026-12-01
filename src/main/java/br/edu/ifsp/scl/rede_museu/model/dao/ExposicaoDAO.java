package br.edu.ifsp.scl.rede_museu.model.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.edu.ifsp.scl.rede_museu.model.domain.Exposicao;

public interface ExposicaoDAO extends JpaRepository<Exposicao, Long> {

    @Query("SELECT e FROM Exposicao e JOIN e.museu m WHERE m.id = :idMuseu")
    List<Exposicao> findByMuseu_Id(@Param("idMuseu") Long idMuseu);

    boolean existsByMuseu_Id(Long idMuseu);

    boolean existsByCurador_Id(Long idCurador);
}