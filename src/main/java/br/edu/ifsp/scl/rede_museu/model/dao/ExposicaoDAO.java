package br.edu.ifsp.scl.rede_museu.model.dao;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.ifsp.scl.rede_museu.model.domain.Exposicao;

public interface ExposicaoDAO extends JpaRepository<Exposicao, Long> {
    List<Exposicao> findByMuseu_Id(Long idMuseu);

    boolean existsByMuseu_Id(Long idMuseu);

    boolean existsByCurador_Id(Long idCurador);
}
