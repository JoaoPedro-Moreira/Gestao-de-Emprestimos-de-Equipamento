
public class CameraDigital extends Equipamento implements Carga {

    private float nivelCargaBateria;
    private boolean cartaoMemoria;
    private static int prazoEmprestimo = 3;

    public CameraDigital(String codigoPatrimonio, String nome,
            String marca, String modelo, float nivelCargaBateria,
            boolean cartaoMemoria) throws DadosInvalidos {

        super(codigoPatrimonio, nome, marca, modelo);

        if (nivelCargaBateria < 0 || nivelCargaBateria > 100) {
            throw new DadosInvalidos(
                "A carga da câmera deve estar entre 0% e 100%."
            );
        }

        this.nivelCargaBateria = nivelCargaBateria;
        this.cartaoMemoria = cartaoMemoria;
    }

    public float getNivelCargaBateria() {
        return nivelCargaBateria;
    }

    public boolean getCartaoMemoria() {
        return cartaoMemoria;
    }

    public static int getPrazoEmprestimo() {
        return prazoEmprestimo;
    }

    public static void setPrazoEmprestimo(int prazo)
            throws DadosInvalidos {

        if (prazo <= 0) {
            throw new DadosInvalidos(
                "O prazo de empréstimo deve ser maior que zero."
            );
        }

        prazoEmprestimo = prazo;
    }

    @Override
    public boolean analiseCondicaoEmprestimo() {
        return nivelCargaBateria >= 60 && cartaoMemoria;
    }

    @Override
    public int consultarPrazoEmprestimo() {
        return prazoEmprestimo;
    }

    @Override
    public float consultarCarga() {
        return nivelCargaBateria;
    }

    @Override
    public void atualizarCargaAtual(float percentualCarga)
            throws DadosInvalidos {

        if (percentualCarga < 0 || percentualCarga > 100) {
            throw new DadosInvalidos(
                "A carga deve estar entre 0% e 100%."
            );
        }

        nivelCargaBateria = percentualCarga;
    }

    @Override
    public int tempoMinimoCarregamento() {

        float cargaFaltante = 100 - nivelCargaBateria;

        int intervalos = (int) Math.ceil(cargaFaltante / 3);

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

        nivelCargaBateria += intervalos * 3;

        if (nivelCargaBateria > 100) {
            nivelCargaBateria = 100;
        }
    }
}
