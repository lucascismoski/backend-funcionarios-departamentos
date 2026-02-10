package br.com.lcfl.sbd.repository;

import br.com.lcfl.sbd.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {}