package br.com.lcfl.sbd.repository;

import br.com.lcfl.sbd.entity.Departamento;
import br.com.lcfl.sbd.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
    Optional<Funcionario> findByNomeAndQtdDepen(String nome, Short qtdDepen);

    @Query("select f from Funcionario f where f.departamento.id = :idDepartamento")
    List<Funcionario> findByDepartamento(Long idDepartamento);

    Optional<Funcionario> findFirstByOrderBySalarioDesc();

    List<Funcionario> findFirst3ByOrderBySalarioDesc();

    @Query("select f from Funcionario f where f.qtdDepen = 0 order by f.nome")
    List<Funcionario> findSemDependentes();

    @Query("select f from Funcionario f where f.salario > :salarioIsGreaterThan")
    List<Funcionario> findBySalarioGreaterThan(BigDecimal salarioIsGreaterThan);

    @Query(value = "select * from funcionario f where f.salario > :salarioIsGreaterThan", nativeQuery = true)
    List<Funcionario> findBySalarioGreaterThanNativo(BigDecimal salarioIsGreaterThan);

    @Query(name = "Funcionario.qtdDepenIgualA")
    List<Funcionario> findByQtdDepenIgualA(Short qtdDepen);

    @Query(name = "Funcionario.nomeLike")
    List<Funcionario> findByNomeLike(String nome);

    @Procedure("proc_increase_salary")
    void increaseSalary(Integer percent);

    @Query("select f from Funcionario f where f.qtdDepen = 0 and f.departamento.id = :idDep")
    List<Funcionario> findByDepartamentoWhereDepenEquals0(@Param("idDep") Long idDep);

    @Modifying
    @Query("update Funcionario f set f.departamento = :depTo where f.departamento = :depFrom")
    void updateFromDepartmentToDepartment(Departamento depFrom, Departamento depTo);

    @Modifying
    @Query("delete from Funcionario f where f.departamento = :department")
    void deleteAllFromDepartment(Departamento department);
}