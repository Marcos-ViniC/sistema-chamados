package com.marc.sistema_chamados.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.marc.sistema_chamados.model.Chamado;
import com.marc.sistema_chamados.service.ChamadoService;

@RestController
@RequestMapping("/chamados")
public class Controller {

    private final ChamadoService service;

    public Controller(ChamadoService service) {
        this.service = service;
    }

    
    @GetMapping
    public List<Chamado> listar() {
        return service.listar();
    }

    
    @PostMapping
    public ResponseEntity<?> criar(@RequestBody Chamado chamado) {
        try {
            return ResponseEntity.ok(service.criar(chamado));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    
    @PutMapping("/{id}/fechar")
    public void fechar(@PathVariable Long id) {
        service.fechar(id);
    }
}
