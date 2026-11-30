package br.edu.ifsp.scl.rede_museu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.edu.ifsp.scl.rede_museu.service.ExposicaoService;
import br.edu.ifsp.scl.rede_museu.model.domain.Exposicao;

@RestController
@RequestMapping("/exposicoes")
public class ExposicaoController {
    @Autowired
    private ExposicaoService service;

    @GetMapping("/listar")
    public ResponseEntity<?> listar() {
        return service.listar();
    }

    @GetMapping("/listar/{id}")
    public ResponseEntity<?> buscar(@PathVariable("id") Long id) {
        return service.buscar(id);
    }

    @PostMapping("/inserir/")
    public ResponseEntity<String> inserir(@RequestBody Exposicao exposicao) {
        return service.criar(exposicao);
    }

    @PutMapping("/alterar/{id}")
    public ResponseEntity<String> alterar(@PathVariable("id") Long id, @RequestBody Exposicao exposicao) {
        return service.editar(id, exposicao);
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<String> deletar(@PathVariable("id") Long id) {
        return service.deletar(id);
    }

    @GetMapping("/museu/{idMuseu}")
    public ResponseEntity<?> porMuseu(@PathVariable("idMuseu") Long idMuseu) {
        return service.listarPorMuseu(idMuseu);
    }
}
