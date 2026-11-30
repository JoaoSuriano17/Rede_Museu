package br.edu.ifsp.scl.rede_museu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import br.edu.ifsp.scl.rede_museu.model.dao.MuseuDAO;
import br.edu.ifsp.scl.rede_museu.model.dao.ExposicaoDAO;
import br.edu.ifsp.scl.rede_museu.model.domain.Museu;

@Service
public class MuseuService {
    @Autowired
    private MuseuDAO dao;

    @Autowired
    private ExposicaoDAO exposicaoDAO;

    public ResponseEntity<?> listar() {
        if (dao.findAll().isEmpty()){
            return ResponseEntity.status(200).body("Nenhum museu cadastrado");
        }
        return ResponseEntity.status(200).body(dao.findAll());
    }

    public ResponseEntity<?> buscar(Long id) {
        if (!dao.existsById(id)){
            return ResponseEntity.status(404).body("Museu não encontrado");
        }
        return ResponseEntity.status(200).body(dao.findById(id).get());
    }

    public ResponseEntity<String> criar(Museu x) {
        if (x == null || x.getNome() == null || x.getLogradouro() == null || x.getCep() == null){
            return ResponseEntity.status(400).body("Parâmetros obrigatórios: nome, logradouro, número e CEP");
        }
        if (x.getNome().trim().length() < 2 || x.getNome().length() > 175){
            return ResponseEntity.status(400).body("Nome do museu inválido: deve conter de 2 a 175 caracteres");
        }
        if (x.getLogradouro().trim().isEmpty()){
            return ResponseEntity.status(400).body("Logradouro inválido");
        }
        if (x.getNumero() <= 0){
            return ResponseEntity.status(400).body("Número do endereço inválido");
        }
        if (!x.getCep().matches("\\d{8}")){
            return ResponseEntity.status(400).body("CEP inválido: informe 8 dígitos, sem hífen");
        }
        dao.save(x);
        return ResponseEntity.status(201).body("Museu cadastrado com sucesso");
    }

    public ResponseEntity<String> editar(Long id, Museu x) {
        if (!dao.existsById(id)){
            return ResponseEntity.status(404).body("Museu não encontrado");
        }
        if (x == null || x.getNome() == null || x.getLogradouro() == null || x.getCep() == null){
            return ResponseEntity.status(400).body("Parâmetros obrigatórios: nome, logradouro, número e CEP");
        }
        if (x.getNome().trim().length() < 2 || x.getNome().length() > 175){
            return ResponseEntity.status(400).body("Nome do museu inválido: deve conter de 2 a 175 caracteres");
        }
        if (x.getLogradouro().trim().isEmpty()){
            return ResponseEntity.status(400).body("Logradouro inválido");
        }
        if (x.getNumero() <= 0){
            return ResponseEntity.status(400).body("Número do endereço inválido");
        }
        if (!x.getCep().matches("\\d{8}")){
            return ResponseEntity.status(400).body("CEP inválido: informe 8 dígitos, sem hífen");
        }

        Museu atual = dao.findById(id).get();
        atual.setNome(x.getNome());
        atual.setLogradouro(x.getLogradouro());
        atual.setNumero(x.getNumero());
        atual.setCep(x.getCep());
        atual.setDescricao(x.getDescricao());
        dao.save(atual);
        return ResponseEntity.status(200).body("Museu editado com sucesso");
    }

    public ResponseEntity<String> deletar(Long id) {
        if (!dao.existsById(id)){
            return ResponseEntity.status(404).body("Museu não encontrado");
        }
        if (exposicaoDAO.existsByMuseu_Id(id)){
            return ResponseEntity.status(409).body("Museu possui exposições vinculadas e não pode ser removido");
        }
        dao.deleteById(id);
        return ResponseEntity.status(204).build();
    }
}
