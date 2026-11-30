package br.edu.ifsp.scl.rede_museu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.edu.ifsp.scl.rede_museu.service.CuradorService;
import br.edu.ifsp.scl.rede_museu.model.domain.Curador;

@RestController
@RequestMapping("/curadores")
public class CuradorController {
    @Autowired
    private CuradorService service;

    @GetMapping("/listar")
    public ResponseEntity<?> listar() {
        return service.listar();
    }

    @GetMapping("/listar/{id}")
    public ResponseEntity<?> buscar(@PathVariable("id") Long id) {
        return service.buscar(id);
    }

    @PostMapping("/inserir/")
    public ResponseEntity<String> inserir(@RequestBody Curador curador) {
        return service.criar(curador);
    }

    @PutMapping("/alterar/{id}")
    public ResponseEntity<String> alterar(@PathVariable("id") Long id, @RequestBody Curador curador) {
        return service.editar(id, curador);
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<String> deletar(@PathVariable("id") Long id) {
        return service.deletar(id);
    }
}
