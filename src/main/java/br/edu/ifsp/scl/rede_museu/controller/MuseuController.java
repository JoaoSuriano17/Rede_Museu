package br.edu.ifsp.scl.rede_museu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.edu.ifsp.scl.rede_museu.service.MuseuService;
import br.edu.ifsp.scl.rede_museu.model.domain.Museu;

@RestController
@RequestMapping("/museus")
public class MuseuController {
    @Autowired
    private MuseuService service;

    @GetMapping("/listar")
    public ResponseEntity<?> listar() {
        return service.listar();
    }

    @GetMapping("/listar/{id}")
    public ResponseEntity<?> buscar(@PathVariable("id") Long id) {
        return service.buscar(id);
    }

    @PostMapping("/inserir/")
    public ResponseEntity<String> inserir(@RequestBody Museu museu) {
        return service.criar(museu);
    }

    @PutMapping("/alterar/{id}")
    public ResponseEntity<String> alterar(@PathVariable("id") Long id, @RequestBody Museu museu) {
        return service.editar(id, museu);
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<String> deletar(@PathVariable("id") Long id) {
        return service.deletar(id);
    }
}
