package br.edu.ifsp.scl.rede_museu.model.dao;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import br.edu.ifsp.scl.rede_museu.model.domain.Premio;

public interface PremioDAO extends JpaRepository<Premio, Long> {

    @Query("SELECT p FROM Premio p WHERE p.exposicao.id = :idExposicao")
    List<Premio> findByExposicao_Id(@Param("idExposicao") Long idExposicao);

    boolean existsByExposicao_Id(Long idExposicao);
}