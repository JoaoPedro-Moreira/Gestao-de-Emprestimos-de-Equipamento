import java.time.LocalDate;

public abstract class Usuario {

    public static final String ativa = "ATIVA";
    public static final String inativa = "INATIVA";

    private final String nome;
    private final String matricula;
    private String situacao;
    private LocalDate dataUltimaAtualizacao;

    protected Usuario(String nome, String matricula, LocalDate dataCadastro) throws RegraUsuarioException {
        if (nome == null || nome.trim().equals("")) {
            throw new RegraUsuarioException("Faltou o nome do usuario.");
        }
        if (matricula == null || matricula.trim().equals("")) {
            throw new RegraUsuarioException("Faltou a matricula do usuario.");
        }
        if (dataCadastro == null) {
            throw new RegraUsuarioException("Faltou a data de cadastro.");
        }

        this.nome = nome.trim();
        this.matricula = matricula.trim();
        this.situacao = ativa;
        this.dataUltimaAtualizacao = dataCadastro;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getSituacao() {
        return situacao;
    }

    public LocalDate getDataUltimaAtualizacao() {
        return dataUltimaAtualizacao;
    }

    public boolean estaAtivo() {
        if (situacao.equals(ativa)) {
            return true;
        }
        return false;
    }

    public void alterarSituacao(LocalDate dataAlteracao) throws RegraUsuarioException {
        if (dataAlteracao == null) {
            throw new RegraUsuarioException("Faltou a data da alteracao.");
        }

        if (situacao.equals(ativa)) {
            situacao = inativa;
        } else {
            situacao = ativa;
        }

        dataUltimaAtualizacao = dataAlteracao;
    }

    public abstract int getLimiteEmprestimos();
}