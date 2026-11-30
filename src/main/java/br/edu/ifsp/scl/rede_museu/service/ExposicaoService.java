package br.edu.ifsp.scl.rede_museu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import br.edu.ifsp.scl.rede_museu.model.dao.*;
import br.edu.ifsp.scl.rede_museu.model.domain.*;

@Service
public class ExposicaoService {
    @Autowired
    private ExposicaoDAO dao;

    @Autowired
    private MuseuDAO museuDAO;

    @Autowired
    private CuradorDAO curadorDAO;

    @Autowired
    private ObraDAO obraDAO;

    @Autowired
    private PremioDAO premioDAO;

    public ResponseEntity<?> listar() {
        if (dao.findAll().isEmpty()){  
            return ResponseEntity.status(200).body("Nenhuma exposição cadastrada");
        }
        return ResponseEntity.status(200).body(dao.findAll());
    }

    public ResponseEntity<?> buscar(Long id) {
        if (!dao.existsById(id)){
            return ResponseEntity.status(404).body("Exposição não encontrada");
        }
        return ResponseEntity.status(200).body(dao.findById(id).get());
    }

    private String validar(Exposicao x) {
        if (x == null || x.getTitulo() == null || x.getData_inicio() == null || x.getData_termino() == null){
            return "Parâmetros inválidos: título, data de início e data de término são obrigatórios";
        }
        if (x.getTitulo().trim().length() < 2 || x.getTitulo().length() > 200){
            return "Título da exposição inválido: deve conter de 2 a 200 caracteres";
        }
        if (x.getData_termino().isBefore(x.getData_inicio())){
            return "Período inválido: a data de término deve ser igual ou posterior à data de início";
        }
        if (x.getMuseu() == null || x.getMuseu().getId() == null){
            return "Informe o ID do museu responsável pela exposição";
        }
        if (!museuDAO.existsById(x.getMuseu().getId())){
            return "Museu informado não encontrado";
        }
        if (x.getCurador() == null || x.getCurador().getId() == null){
            return "Informe o ID do curador responsável pela exposição";
        }
        if (!curadorDAO.existsById(x.getCurador().getId())){
            return "Curador informado não encontrado";
        }

        x.setMuseu(museuDAO.findById(x.getMuseu().getId()).get());
        x.setCurador(curadorDAO.findById(x.getCurador().getId()).get());
        return null;
    }

    public ResponseEntity<String> criar(Exposicao x) {
        String erro = validar(x);
        if (erro != null){
            return ResponseEntity.status(400).body(erro);
        }
        dao.save(x);
        return ResponseEntity.status(201).body("Exposição cadastrada com sucesso");
    }

    public ResponseEntity<String> editar(Long id, Exposicao x) {
        if (!dao.existsById(id)){
            return ResponseEntity.status(404).body("Exposição não encontrada");
        }
        String erro = validar(x);
        if (erro != null){
            return ResponseEntity.status(400).body(erro);
        }
        Exposicao a = dao.findById(id).get();
        a.setTitulo(x.getTitulo());
        a.setDescricao(x.getDescricao());
        a.setData_inicio(x.getData_inicio());
        a.setData_termino(x.getData_termino());
        a.setMuseu(x.getMuseu());
        a.setCurador(x.getCurador());
        dao.save(a);

        return ResponseEntity.status(200).body("Exposição editada com sucesso");
    }

    public ResponseEntity<String> deletar(Long id) {
        if (!dao.existsById(id)){
            return ResponseEntity.status(404).body("Exposição não encontrada");
        }
        if (obraDAO.existsByExposicao_Id(id)){
            return ResponseEntity.status(409).body("Exposição possui obras vinculadas e não pode ser removida");
        }
        if (premioDAO.existsByExposicao_Id(id)){
            return ResponseEntity.status(409).body("Exposição possui prêmios vinculados e não pode ser removida");
        }
        dao.deleteById(id);
        return ResponseEntity.status(204).build();
    }

    public ResponseEntity<?> listarPorMuseu(Long id) {
        if (!museuDAO.existsById(id)){
            return ResponseEntity.status(404).body("Museu não encontrado");
        }
        return ResponseEntity.status(200).body(dao.findByMuseu_Id(id));
    }
}
