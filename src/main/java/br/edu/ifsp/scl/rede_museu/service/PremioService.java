package br.edu.ifsp.scl.rede_museu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import br.edu.ifsp.scl.rede_museu.model.dao.PremioDAO;
import br.edu.ifsp.scl.rede_museu.model.dao.ExposicaoDAO;
import br.edu.ifsp.scl.rede_museu.model.domain.Premio;

@Service
public class PremioService {
    @Autowired
    private PremioDAO dao;
    @Autowired
    private ExposicaoDAO exposicaoDAO;

    public ResponseEntity<?> listar() {
        if (dao.findAll().isEmpty()){
            return ResponseEntity.status(200).body("Nenhum prêmio cadastrado");
        }
        return ResponseEntity.status(200).body(dao.findAll());
    }

    public ResponseEntity<?> buscar(Long id) {
        if (!dao.existsById(id)){
            return ResponseEntity.status(404).body("Prêmio não encontrado");
        }
        return ResponseEntity.status(200).body(dao.findById(id).get());
    }

    private String validar(Premio x) {
        if (x == null || x.getTitulo() == null || x.getTitulo().trim().isEmpty()){
            return "Parâmetros inválidos: informe o título do prêmio";
        }
        if (x.getTitulo().trim().length() > 255){
            return "Título do prêmio inválido: máximo de 255 caracteres";
        }
        if (x.getAno() < 0){
            return "Ano do prêmio inválido";
        }
        if (x.getHonorifico() != null && x.getHonorifico().length() > 100){
            return "Descrição honorífica inválida: máximo de 100 caracteres";
        }
        if (x.getExposicao() == null || x.getExposicao().getId() == null){
            return "Informe o ID da exposição que recebeu o prêmio";
        }
        if (!exposicaoDAO.existsById(x.getExposicao().getId())){
            return "Exposição informada não encontrada";
        }
        x.setExposicao(exposicaoDAO.findById(x.getExposicao().getId()).get());
        return null;
    }

    public ResponseEntity<String> criar(Premio x) {
        String erro = validar(x);
        if (erro != null){
            return ResponseEntity.status(400).body(erro);
        }
        dao.save(x);
        return ResponseEntity.status(201).body("Prêmio cadastrado com sucesso");
    }

    public ResponseEntity<String> editar(Long id, Premio x) {
        if (!dao.existsById(id)){
            return ResponseEntity.status(404).body("Prêmio não encontrado");
        }
        String erro = validar(x);
        if (erro != null){
            return ResponseEntity.status(400).body(erro);
        }
        Premio a = dao.findById(id).get();
        a.setTitulo(x.getTitulo());
        a.setAno(x.getAno());
        a.setHonorifico(x.getHonorifico());
        a.setExposicao(x.getExposicao());
        dao.save(a);
        return ResponseEntity.status(200).body("Prêmio editado com sucesso");
    }

    public ResponseEntity<String> deletar(Long id) {
        if (!dao.existsById(id)){
            return ResponseEntity.status(404).body("Prêmio não encontrado");
        }
        dao.deleteById(id);
        return ResponseEntity.status(204).build();
    }

    public ResponseEntity<?> listarPorExposicao(Long id) {
        if (!exposicaoDAO.existsById(id)){
            return ResponseEntity.status(404).body("Exposição não encontrada");
        }
        return ResponseEntity.status(200).body(dao.findByExposicao_Id(id));
    }
}
