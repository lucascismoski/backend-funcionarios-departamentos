package br.com.lcfl.sbd.exception;

public class FuncionarioNotFoundException extends AppException {
    public FuncionarioNotFoundException() {
        super("Funcionário não encontrado");
    }
}
