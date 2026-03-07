package br.com.lcfl.sbd.service;

import br.com.lcfl.sbd.entity.Departamento;
import br.com.lcfl.sbd.entity.Funcionario;
import br.com.lcfl.sbd.exception.DepartamentoNotFoundException;
import br.com.lcfl.sbd.repository.DepartamentoRepository;
import br.com.lcfl.sbd.repository.FuncionarioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
@Transactional(readOnly = true)
public class DepartamentoService {
    private final DepartamentoRepository repository;
    private final FuncionarioRepository funcionarioRepository;

    public DepartamentoService(DepartamentoRepository repository, FuncionarioRepository funcionarioRepository) {
        this.repository = repository;
        this.funcionarioRepository = funcionarioRepository;
    }

    public List<Departamento> listarTodosDepartamentos() {
        return repository.findAll();
    }

    public Departamento listarPrimeiro() {
        return repository.findFirstBy()
                .orElseThrow(DepartamentoNotFoundException::new);
    }

    @Transactional
    public Funcionario criarFuncionarioDepartamento(){
        Departamento departamento = new Departamento();
        departamento.setNome("A very cool department");
        departamento = repository.save(departamento);

        Funcionario funcionario = new Funcionario();
        funcionario.setNome("Employee 1");
        funcionario.setQtdDepen(Short.parseShort("3"));
        funcionario.setSalario(new BigDecimal(23452));
        funcionario.setCargo("Analyst");
        funcionario.setDepartamento(departamento);
        funcionario = funcionarioRepository.save(funcionario);

        return funcionario;
    }
}
