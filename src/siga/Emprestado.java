package siga;

class Emprestado extends EstadoEmprestimo {

    @Override
    String getSituacao() {
        return "EMPRESTADO";
    }

    @Override
    EstadoEmprestimo restituir() {
        return new Encerrado();
    }
}
