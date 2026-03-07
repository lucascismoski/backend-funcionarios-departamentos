package br.com.lcfl.sbd.repository;

import br.com.lcfl.sbd.entity.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartamentoRepository extends JpaRepository<Departamento, Long> {
    Optional<Departamento> findFirstBy();


}