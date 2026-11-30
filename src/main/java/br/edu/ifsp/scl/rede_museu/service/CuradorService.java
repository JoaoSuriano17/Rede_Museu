package br.edu.ifsp.scl.rede_museu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import br.edu.ifsp.scl.rede_museu.model.dao.CuradorDAO;
import br.edu.ifsp.scl.rede_museu.model.dao.ExposicaoDAO;
import br.edu.ifsp.scl.rede_museu.model.domain.Curador;

@Service
public class CuradorService {
    @Autowired
    private CuradorDAO dao;

    @Autowired
    private ExposicaoDAO exposicaoDAO;

    public ResponseEntity<?> listar() {
        if (dao.findAll().isEmpty()){
            return ResponseEntity.status(200).body("Nenhum curador cadastrado");
        }
        return ResponseEntity.status(200).body(dao.findAll());
    }

    public ResponseEntity<?> buscar(Long id) {
        if (!dao.existsById(id)){
            return ResponseEntity.status(404).body("Curador não encontrado");
        }
        return ResponseEntity.status(200).body(dao.findById(id).get());
    }

    private String validar(Curador x) {
        if (x == null || x.getNome() == null || x.getNome().trim().isEmpty()){
            return "Parâmetros inválidos: informe o nome do curador";
        }
        if (x.getNome().trim().length() < 2 || x.getNome().length() > 255){
            return "Nome do curador inválido";
        }
        if (x.getSalario() < 1000){
            return "Salário inválido: o valor deve ser igual ou superior a R$ 1.000";
        }
        return null;
    }

    public ResponseEntity<String> criar(Curador x) {
        String erro = validar(x);
        if (erro != null){
            return ResponseEntity.status(400).body(erro);
        }
        dao.save(x);
        return ResponseEntity.status(201).body("Curador cadastrado com sucesso");
    }

    public ResponseEntity<String> editar(Long id, Curador x) {
        if (!dao.existsById(id)){
            return ResponseEntity.status(404).body("Curador não encontrado");
        }
        String erro = validar(x);
        if (erro != null){
            return ResponseEntity.status(400).body(erro);
        }
        Curador a = dao.findById(id).get();
        a.setNome(x.getNome());
        a.setSalario(x.getSalario());
        a.setFormacao(x.getFormacao());
        dao.save(a);
        return ResponseEntity.status(200).body("Curador editado com sucesso");
    }

    public ResponseEntity<String> deletar(Long id) {
        if (!dao.existsById(id)){
            return ResponseEntity.status(404).body("Curador não encontrado");
        }
        if (exposicaoDAO.existsByCurador_Id(id)){
            return ResponseEntity.status(409).body("Curador possui exposições vinculadas e não pode ser removido");
        }
        dao.deleteById(id);
        return ResponseEntity.status(204).build();
    }
}
