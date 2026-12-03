package siga;

import java.util.ArrayList;
import java.util.List;

public class AcervoLegadoAdapter implements FonteExemplares {

    private final AcervoLegadoWS legado;

    public AcervoLegadoAdapter(AcervoLegadoWS legado) {
        this.legado = legado;
    }

    @Override
    public List<Exemplar> listarTodos() {
        List<Exemplar> exemplares = new ArrayList<>();
        for (String[] linha : legado.consultarExemplares()) {
            Exemplar exemplar = new Exemplar(linha[0], linha[1]);
            exemplar.setDisponivel("D".equalsIgnoreCase(linha[2]));
            exemplares.add(exemplar);
        }
        return exemplares;
    }
}
