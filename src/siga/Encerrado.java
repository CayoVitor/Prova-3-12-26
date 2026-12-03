package siga;

class Encerrado extends EstadoEmprestimo {

    @Override
    String getSituacao() {
        return "ENCERRADO";
    }
}
