
public class Notebook extends Equipamento implements Carga {

    private float nivelCargaBateria;
    private static int prazoEmprestimo = 7;

    public Notebook(String codigoPatrimonio, String nome,
            String marca, String modelo, float nivelCargaBateria)
            throws DadosInvalidos {

        super(codigoPatrimonio, nome, marca, modelo);

        if (nivelCargaBateria < 0 || nivelCargaBateria > 100) {
            throw new DadosInvalidos(
                "A carga do notebook deve estar entre 0% e 100%."
            );
        }

        this.nivelCargaBateria = nivelCargaBateria;
    }

    public float getNivelCargaBateria() {
        return nivelCargaBateria;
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
        return nivelCargaBateria >= 40;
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

        return (int) Math.ceil(cargaFaltante) * 2;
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

        nivelCargaBateria += intervalos;

        if (nivelCargaBateria > 100) {
            nivelCargaBateria = 100;
        }
    }
}

