/*
 * Classe abstrata Usuario:
 * Serve como base para os tipos de usuarios do sistema (como Estudante e Professor).
 * Guarda os dados principais (nome, matricula, situacao e dataUltimaAtualizacao),
 * valida os campos obrigatorios, permite alternar entre ATIVA e INATIVA atualizando a data
 * e obriga as subclasses a definirem seu proprio limite de emprestimos.
 */

import java.time.LocalDate; // Trabalha com datas de calendario (ano, mes e dia)

public abstract class Usuario {

    // Constantes que padronizam os dois estados possiveis de um usuario
    public static final String ativa = "ATIVA";
    public static final String inativa = "INATIVA";

    // Atributos basicos do usuario (nome e matricula nao mudam apos o cadastro)
    private final String nome;
    private final String matricula;
    private String situacao;
    private LocalDate dataUltimaAtualizacao; // Guarda a data da ultima mudanca de situacao

    // Construtor protegido para ser chamado pelas subclasses (Estudante e Professor)
    protected Usuario(String nome, String matricula, LocalDate dataCadastro) throws DadosInvalidos {
        // Impede nome nulo, vazio ou formado apenas por espacos em branco
        if (nome == null || nome.trim().equals("")) {
            throw new DadosInvalidos("Faltou o nome do usuario.");
        }
        // Impede matricula nula, vazia ou formada apenas por espacos em branco
        if (matricula == null || matricula.trim().equals("")) {
            throw new DadosInvalidos("Faltou a matricula do usuario.");
        }
        // Exige uma data de cadastro valida
        if (dataCadastro == null) {
            throw new DadosInvalidos("Faltou a data de cadastro.");
        }

        // Remove espacos extras nas pontas antes de salvar e define situacao inicial como ATIVA
        this.nome = nome.trim();
        this.matricula = matricula.trim();
        this.situacao = ativa;
        this.dataUltimaAtualizacao = dataCadastro;
    }

    // Metodos de consulta (getters) para acessar os dados do usuario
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

    // Verifica se o usuario esta com a situacao ATIVA
    public boolean estaAtivo() {
        if (situacao.equals(ativa)) {
            return true;
        }
        return false;
    }

    // Alterna a situacao entre ATIVA e INATIVA e registra a data dessa alteracao
    public void alternaSituacaoAtual(LocalDate dataAlteracao) throws DadosInvalidos {
        if (dataAlteracao == null) {
            throw new DadosInvalidos("Faltou a data da alteracao.");
        }

        if (situacao.equals(ativa)) {
            situacao = inativa;
        } else {
            situacao = ativa;
        }

        dataUltimaAtualizacao = dataAlteracao;
    }

    // Cada tipo de usuario (Estudante, Professor) implementa seu proprio limite de emprestimos
    public abstract int getLimiteEmprestimos();
}
