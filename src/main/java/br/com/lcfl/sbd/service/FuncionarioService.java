package br.com.lcfl.sbd.service;

import br.com.lcfl.sbd.entity.Departamento;
import br.com.lcfl.sbd.entity.Funcionario;
import br.com.lcfl.sbd.exception.FuncionarioNotFoundException;
import br.com.lcfl.sbd.repository.DepartamentoRepository;
import br.com.lcfl.sbd.repository.FuncionarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class FuncionarioService {
    private final FuncionarioRepository repository;
    private final DepartamentoRepository departamentoRepository;

    public FuncionarioService(FuncionarioRepository repository, DepartamentoRepository departamentoRepository) {
        this.repository = repository;
        this.departamentoRepository = departamentoRepository;
    }

    public List<Funcionario> listarTodosFuncionarios() {
        return repository.findAll();
    }

    public Funcionario listarPorNomeEQtdDepen(String nome, Short qtdDepen) {
        return repository.findByNomeAndQtdDepen(nome, qtdDepen)
                .orElseThrow(FuncionarioNotFoundException::new);
    }

    public List<Funcionario> listarTodosPorDepartamento(Long idDepartamento) {
        return repository.findByDepartamento(idDepartamento);
    }

    public Funcionario listarMaiorSalario() {
        return repository.findFirstByOrderBySalarioDesc()
                .orElseThrow(FuncionarioNotFoundException::new);
    }

    public List<Funcionario> listarTresMaioresSalarios() {
        return repository.findFirst3ByOrderBySalarioDesc();
    }

    public List<Funcionario> listarSemDependentes() {
        return repository.findSemDependentes();
    }

    public List<Funcionario> listarSalariosMaioresQue(BigDecimal salarioIsGreaterThan) {
        return repository.findBySalarioGreaterThan(salarioIsGreaterThan);
    }

    public List<Funcionario> listarSalariosMaioresQueNativo(BigDecimal salarioIsGreaterThan) {
        return repository.findBySalarioGreaterThanNativo(salarioIsGreaterThan);
    }

    public List<Funcionario> listarPorQtdDepenIgualA(Short qtdDepen) {
        return repository.findByQtdDepenIgualA(qtdDepen);
    }

    public List<Funcionario> listarPorNomeLike(String nome) {
        return repository.findByNomeLike(nome);
    }

    @Transactional
    public void aumentarSalario(Integer percent) {
        repository.increaseSalary(percent);
    }

    public List<Funcionario> listarPorDepartamentoWhereDepenEquals0(Long idDep) {
        return repository.findByDepartamentoWhereDepenEquals0(idDep);
    }

    @Transactional
    public void moverFuncionarios(Long depAtualId, Long novoDepId) {
        Departamento atual = departamentoRepository.getReferenceById(depAtualId);
        Departamento novo = departamentoRepository.getReferenceById(novoDepId);

        repository.updateFromDepartmentToDepartment(atual, novo);
    }

    @Transactional
    public void deletarTodosFuncionariosPorDepartamento(Long depId) {
        Departamento atual = departamentoRepository.getReferenceById(depId);

        repository.deleteAllFromDepartment(atual);
    }
}
