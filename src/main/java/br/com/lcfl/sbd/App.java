package br.com.lcfl.sbd;

import br.com.lcfl.sbd.service.DepartamentoService;
import br.com.lcfl.sbd.service.FuncionarioService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@Slf4j
@SpringBootApplication
public class App {

	public static void main(String[] args) {
		SpringApplication.run(App.class, args);
	}

	@Bean
	public CommandLineRunner demo(DepartamentoService departamentoService, FuncionarioService funcionarioService) {
		return (args) -> {
//			log.info("Questão 1: {}", funcionarioService.listarPorNomeEQtdDepen("Ana Silva", (short) 1));
//			log.info("Questão 2: {}", funcionarioService.listarTodosPorDepartamento(1L));
//			log.info("Questão 3: {}", departamentoService.listarPrimeiro());
//			log.info("Questão 4: {}", funcionarioService.listarMaiorSalario());
//			log.info("Questão 5: {}", funcionarioService.listarTresMaioresSalarios());
//			log.info("Questão 6: {}", funcionarioService.listarSemDependentes());
//			log.info("Questão 7: {}", funcionarioService.listarSalariosMaioresQue(new BigDecimal("9000")));
//			log.info("Questão 8: {}", funcionarioService.listarSalariosMaioresQueNativo(new BigDecimal("9000")));
//			log.info("Questão 9: {}", funcionarioService.listarPorQtdDepenIgualA((short) 3));
//			log.info("Questão 10: {}", funcionarioService.listarPorNomeLike("%ei%"));


			log.info("Questão 1: {}", funcionarioService.listarTodosFuncionarios());
			funcionarioService.aumentarSalario(10);
			log.info("Questão 1: {}", funcionarioService.listarTodosFuncionarios());

			log.info("Questão 2: {}", funcionarioService.listarPorDepartamentoWhereDepenEquals0(1L));


			log.info("Questão 3: {}", funcionarioService.listarTodosPorDepartamento(2L));
			funcionarioService.moverFuncionarios(1L, 2L);
			log.info("Questão 3: {}", funcionarioService.listarTodosPorDepartamento(2L));

			funcionarioService.deletarTodosFuncionariosPorDepartamento(2L);
			log.info("Questão 4: {}", funcionarioService.listarTodosPorDepartamento(2L));

			log.info("Questão 5: {}", departamentoService.criarFuncionarioDepartamento());
		};
	}
}
