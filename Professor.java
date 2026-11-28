import java.time.LocalDate;

public class Professor extends Usuario {

    public static final String DEPARTAMENTO_INICIAL = "Departamento de Ensino e Extensão";
    private static int limiteEmprestimos = 3;

    private String departamento;

    public Professor(String nome, String matricula, LocalDate dataCadastro) throws RegraUsuarioException {
        super(nome, matricula, dataCadastro);
        departamento = DEPARTAMENTO_INICIAL;
    }

    public static int getLimiteProfessor() {
        return limiteEmprestimos;
    }

    public static void aumentarLimite(int novoLimite) throws RegraUsuarioException {
        if (novoLimite <= limiteEmprestimos) {
            throw new RegraUsuarioException("O novo limite tem que ser maior que o atual.");
        }
        limiteEmprestimos = novoLimite;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void alterarDepartamento(String novoDepartamento) throws RegraUsuarioException {
        if (novoDepartamento == null || novoDepartamento.trim().equals("")) {
            throw new RegraUsuarioException("O departamento nao pode ficar vazio.");
        }
        departamento = novoDepartamento.trim();
    }

    @Override
    public int getLimiteEmprestimos() {
        return limiteEmprestimos;
    }
}