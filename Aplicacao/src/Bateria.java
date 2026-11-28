public class Bateria implements Carga {

    private final String codigo;
    private float nivelCarga;

    public Bateria(String codigo, float nivelCarga)
            throws DadosInvalidos {

        if (codigo == null || codigo.trim().isEmpty()) {
            throw new DadosInvalidos(
                "O código da bateria não pode ser vazio."
            );
        }

        if (nivelCarga < 0 || nivelCarga > 100) {
            throw new DadosInvalidos(
                "A carga deve estar entre 0% e 100%."
            );
        }

        this.codigo = codigo;
        this.nivelCarga = nivelCarga;
    }

    public String getCodigo() {
        return codigo;
    }

    @Override
    public float consultarCarga() {
        return nivelCarga;
    }

    @Override
    public int tempoMinimoCarregamento() {

        float cargaFaltante = 100 - nivelCarga;

        int intervalos = (int) Math.ceil(cargaFaltante / 5);

        return intervalos * 2;
    }

    @Override
    public void carregamentoPorTempo(int minutos)
            throws DadosInvalidos {

        if (minutos <= 0) {
            throw new DadosInvalidos(
                "O tempo de carregamento deve ser positivo."
            );
        }

        int intervalos = minutos / 2;

        nivelCarga += intervalos * 5;

        if (nivelCarga > 100) {
            nivelCarga = 100;
        }
    }

    @Override
    public void atualizarCargaAtual(float percentualCarga)
            throws DadosInvalidos {

        if (percentualCarga < 0 || percentualCarga > 100) {
            throw new DadosInvalidos(
                "A carga deve estar entre 0% e 100%."
            );
        }

        if (percentualCarga > nivelCarga) {
            throw new DadosInvalidos(
                "O percentual informado não pode ser maior que a carga atual."
            );
        }

        if (percentualCarga == 100) {
            return;
        }

        int intervalos = (int) Math.ceil(
            (100 - percentualCarga) / 5
        );

        int minutos = intervalos * 2;

        carregamentoPorTempo(minutos);
    }
}
