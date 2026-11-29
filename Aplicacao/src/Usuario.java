import java.time.LocalDate; // LocalDate: trabalha com data de calendario (dia, mes e ano)

public abstract class Usuario {

    public static final String ativa = "ATIVA";
    public static final String inativa = "INATIVA";

    private final String nome;
    private final String matricula;
    private String situacao;
    private LocalDate dataUltimaAtualizacao; // LocalDate: guarda a data da ultima alteracao de situacao

    protected Usuario(String nome, String matricula, LocalDate dataCadastro) throws DadosInvalidos {
        if (nome == null || nome.trim().equals("")) { // .trim() tira espacos das pontas; .equals("") compara o conteudo do texto
            throw new DadosInvalidos("Faltou o nome do usuario.");
        }
        if (matricula == null || matricula.trim().equals("")) { // .trim() remove espacos nas pontas; .equals("") verifica texto vazio
            throw new DadosInvalidos("Faltou a matricula do usuario.");
        }
        if (dataCadastro == null) {
            throw new DadosInvalidos("Faltou a data de cadastro.");
        }

        this.nome = nome.trim(); // .trim() remove espacos iniciais e finais antes de salvar o nome
        this.matricula = matricula.trim(); // .trim() remove espacos iniciais e finais antes de salvar a matricula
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
        if (situacao.equals(ativa)) { // .equals() compara o conteudo exato das strings (considerando maiusculas/minusculas)
            return true;
        }
        return false;
    }

    public void alternaSituacaoAtual(LocalDate dataAlteracao) throws DadosInvalidos {
        if (dataAlteracao == null) {
            throw new DadosInvalidos("Faltou a data da alteracao.");
        }

        if (situacao.equals(ativa)) { // .equals() compara se a situacao atual e exatamente igual a ativa
            situacao = inativa;
        } else {
            situacao = ativa;
        }

        dataUltimaAtualizacao = dataAlteracao; // LocalDate: atualiza a data com o novo dia/mes/ano informado
    }

    public abstract int getLimiteEmprestimos();
}
