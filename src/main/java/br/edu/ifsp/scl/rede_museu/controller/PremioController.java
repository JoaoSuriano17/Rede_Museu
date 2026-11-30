package br.edu.ifsp.scl.rede_museu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.edu.ifsp.scl.rede_museu.service.PremioService;
import br.edu.ifsp.scl.rede_museu.model.domain.Premio;

@RestController
@RequestMapping("/premios")
public class PremioController {
    @Autowired
    private PremioService service;

    @GetMapping("/listar")
    public ResponseEntity<?> listar() {
        return service.listar();
    }

    @GetMapping("/listar/{id}")
    public ResponseEntity<?> buscar(@PathVariable("id") Long id) {
        return service.buscar(id);
    }

    @PostMapping("/inserir/")
    public ResponseEntity<String> inserir(@RequestBody Premio premio) {
        return service.criar(premio);
    }

    @PutMapping("/alterar/{id}")
    public ResponseEntity<String> alterar(@PathVariable("id") Long id, @RequestBody Premio premio) {
        return service.editar(id, premio);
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
