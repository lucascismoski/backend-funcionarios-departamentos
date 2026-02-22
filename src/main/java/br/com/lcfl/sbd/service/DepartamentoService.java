package br.com.lcfl.sbd.service;

import br.com.lcfl.sbd.entity.Departamento;
import br.com.lcfl.sbd.exception.DepartamentoNotFoundException;
import br.com.lcfl.sbd.repository.DepartamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartamentoService {
    private final DepartamentoRepository repository;

    public DepartamentoService(DepartamentoRepository repository) {
        this.repository = repository;
    }

    public List<Departamento> listarTodosDepartamentos() {
        return repository.findAll();
    }

    public Departamento listarPrimeiro() {
        return repository.findFirstBy()
                .orElseThrow(DepartamentoNotFoundException::new);
    }
}
