package br.edu.ifsp.scl.rede_museu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.edu.ifsp.scl.rede_museu.service.ObraService;
import br.edu.ifsp.scl.rede_museu.model.domain.Obra;

@RestController
@RequestMapping("/obras")
public class ObraController {
    @Autowired
    private ObraService service;

    @GetMapping("/listar")
    public ResponseEntity<?> listar() {
        return service.listar();
    }

    @GetMapping("/listar/{id}")
    public ResponseEntity<?> buscar(@PathVariable("id") Long id) {
        return service.buscar(id);
    }

    @PostMapping("/inserir/")
    public ResponseEntity<String> inserir(@RequestBody Obra obra) {
        return service.criar(obra);
    }

    @PutMapping("/alterar/{id}")
    public ResponseEntity<String> alterar(@PathVariable("id") Long id, @RequestBody Obra obra) {
        return service.editar(id, obra);
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<String> deletar(@PathVariable("id") Long id) {
        return service.deletar(id);
    }

    @GetMapping("/exposicao/{idExposicao}")
    public ResponseEntity<?> porExposicao(@PathVariable("idExposicao") Long idExposicao) {
        return service.listarPorExposicao(idExposicao);
    }
}
