package br.edu.ifsp.scl.rede_museu.service;

import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import br.edu.ifsp.scl.rede_museu.model.dao.ObraDAO;
import br.edu.ifsp.scl.rede_museu.model.dao.ExposicaoDAO;
import br.edu.ifsp.scl.rede_museu.model.domain.Obra;

@Service
public class ObraService {
    @Autowired
    private ObraDAO dao;

    @Autowired
    private ExposicaoDAO exposicaoDAO;

    private final List<String> designacoes = Arrays.asList("Pintura", "Escultura", "Audiovisual", "Ambiente", "Gravura");

    public ResponseEntity<?> listar() {
        if (dao.findAll().isEmpty()){
            return ResponseEntity.status(200).body("Nenhuma obra cadastrada");
        }
        return ResponseEntity.status(200).body(dao.findAll());
    }

    public ResponseEntity<?> buscar(Long id) {
        if (!dao.existsById(id)){
            return ResponseEntity.status(404).body("Obra não encontrada");
        }
        return ResponseEntity.status(200).body(dao.findById(id).get());
    }

    private String validar(Obra x) {
        if (x == null || x.getTitulo() == null || x.getMovimento() == null || x.getDesignacao() == null || x.getArtista() == null){
            return "Parâmetros inválidos: título, movimento, designação, artista e dados dimensionais são obrigatórios";
        }
        if (x.getTitulo().trim().isEmpty() || x.getTitulo().length() > 255){
            return "Título da obra inválido";
        }
        if (x.getAno() < 0){
            return "Ano da obra inválido";
        }
        if (x.getMovimento().trim().isEmpty() || x.getMovimento().length() > 120){
            return "Movimento artístico inválido";
        }
        if (!designacoes.contains(x.getDesignacao())){
            return "Designação inválida. Valores aceitos: Pintura, Escultura, Audiovisual, Ambiente ou Gravura";
        }
        if (x.getArtista().trim().isEmpty() || x.getArtista().length() > 150){
            return "Nome do artista inválido";
        }
        if (x.getAltura() <= 0 || x.getComprimento() <= 0 || (x.getProfundidade() != null && x.getProfundidade() <= 0)){
            return "Dimensões inválidas: altura e comprimento devem ser positivos e profundidade, quando informada, também";
        }
        if (x.getExposicao() == null || x.getExposicao().getId() == null){
            return "Informe o ID da exposição à qual a obra pertence";
        }
        if (!exposicaoDAO.existsById(x.getExposicao().getId())){
            return "Exposição informada não encontrada";
        }
        x.setExposicao(exposicaoDAO.findById(x.getExposicao().getId()).get());
        return null;
    }

    public ResponseEntity<String> criar(Obra x) {
        String erro = validar(x);
        if (erro != null){
            return ResponseEntity.status(400).body(erro);
        }
        dao.save(x);
        return ResponseEntity.status(201).body("Obra cadastrada com sucesso");
    }

    public ResponseEntity<String> editar(Long id, Obra x) {
        if (!dao.existsById(id)){
            return ResponseEntity.status(404).body("Obra não encontrada");
        }
        String erro = validar(x);
        if (erro != null){
            return ResponseEntity.status(400).body(erro);
        }
        Obra a = dao.findById(id).get();
        a.setTitulo(x.getTitulo());
        a.setAno(x.getAno());
        a.setMovimento(x.getMovimento());
        a.setDesignacao(x.getDesignacao());
        a.setAltura(x.getAltura());
        a.setComprimento(x.getComprimento());
        a.setProfundidade(x.getProfundidade());
        a.setArtista(x.getArtista());
        a.setExposicao(x.getExposicao());
        dao.save(a);
        return ResponseEntity.status(200).body("Obra editada com sucesso");
    }

    public ResponseEntity<String> deletar(Long id) {
        if (!dao.existsById(id)){
            return ResponseEntity.status(404).body("Obra não encontrada");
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
