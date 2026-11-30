package br.edu.ifsp.scl.rede_museu.model.dao;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.ifsp.scl.rede_museu.model.domain.Obra;

public interface ObraDAO extends JpaRepository<Obra, Long> {
    List<Obra> findByExposicao_Id(Long idExposicao);

    boolean existsByExposicao_Id(Long idExposicao);
}
