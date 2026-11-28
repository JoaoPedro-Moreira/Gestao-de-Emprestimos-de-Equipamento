import java.time.LocalDate;

public class Professor extends Usuario {

    private static int limiteEmprestimos = 3;

    private String departamento;

    public Professor(String nome, String matricula, LocalDate dataCadastro) throws DadosInvalidos {
        super(nome, matricula, dataCadastro);
        departamento = "Departamento de Ensino e Extensão";
    }

    public static int getLimiteProfessor() {
        return limiteEmprestimos;
    }

    public static void aumentarLimite(int novoLimite) throws DadosInvalidos {
        if (novoLimite <= limiteEmprestimos) {
            throw new DadosInvalidos("O novo limite tem que ser maior que o atual.");
        }
        limiteEmprestimos = novoLimite;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void atualizarDepartamento(String novoDepartamento) throws DadosInvalidos {
        if (novoDepartamento == null || novoDepartamento.trim().equals("")) {
            throw new DadosInvalidos("O departamento nao pode ficar vazio.");
        }
        departamento = novoDepartamento.trim();
    }

    @Override
    public int getLimiteEmprestimos() {
        return limiteEmprestimos;
    }
}
