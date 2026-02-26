package com.escola.escola.controllers;

import com.escola.escola.models.Estudante;

import com.escola.escola.services.EstudanteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudantes")
public class EstudanteController {

    private final EstudanteService service;

    public EstudanteController(EstudanteService service) {
        this.service = service;
    }

    @PostMapping
    public Estudante salvar(@RequestBody Estudante estudante) {
        return service.salvar(estudante);
    }

    @GetMapping
    public List<Estudante> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Estudante buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Estudante atualizar(@PathVariable Long id,
                               @RequestBody Estudante estudante) {
        return service.atualizar(id, estudante);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}