package br.com.lcfl.sbd.repository;

import br.com.lcfl.sbd.entity.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartamentoRepository extends JpaRepository<Departamento, Long> {}