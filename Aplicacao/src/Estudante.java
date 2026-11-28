import java.time.LocalDate;

public class Estudante extends Usuario {

    private static int limiteEmprestimos = 2;

    public Estudante(String nome, String matricula,
            LocalDate dataCadastro) throws DadosInvalidos {

        super(nome, matricula, dataCadastro);
    }

    public static int getLimiteEstudante() {
        return limiteEmprestimos;
    }

    public static void alterarLimiteEmprestimos(int novoLimite)
            throws DadosInvalidos {

        if (novoLimite <= limiteEmprestimos) {
            throw new DadosInvalidos(
                "O novo limite deve ser maior que o limite atual."
            );
        }

        limiteEmprestimos = novoLimite;
    }

    @Override
    public int getLimiteEmprestimos() {
        return limiteEmprestimos;
    }
}

