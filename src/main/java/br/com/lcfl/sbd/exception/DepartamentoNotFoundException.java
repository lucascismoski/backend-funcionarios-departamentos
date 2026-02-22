package br.com.lcfl.sbd.exception;

public class DepartamentoNotFoundException extends AppException {
    public DepartamentoNotFoundException() {
        super("Departamento não encontrado");
    }
}
