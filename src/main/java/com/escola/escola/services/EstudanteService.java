package com.escola.escola.services;

import com.escola.escola.models.Estudante;
import com.escola.escola.repositories.EstudanteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudanteService {

    private final EstudanteRepository repository;

    public EstudanteService(EstudanteRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public Estudante salvar(Estudante estudante) {
        return repository.save(estudante);
    }

    // READ ALL
    public List<Estudante> listarTodos() {
        return repository.findAll();
    }

    // READ BY ID
    public Estudante buscarPorId(Long id) {
        Optional<Estudante> estudante = repository.findById(id);
        return estudante.orElseThrow(() ->
                new RuntimeException("Estudante não encontrado"));
    }

    // UPDATE
    public Estudante atualizar(Long id, Estudante novoEstudante) {
        Estudante estudante = buscarPorId(id);

        estudante.setNome(novoEstudante.getNome());
        estudante.setEmail(novoEstudante.getEmail());
        estudante.setIdade(novoEstudante.getIdade());

        return repository.save(estudante);
    }

    // DELETE
    public void deletar(Long id) {
        Estudante estudante = buscarPorId(id);
        repository.delete(estudante);
    }
}