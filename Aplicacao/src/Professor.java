/*
 * Classe Professor:
 * Representa um usuario do tipo professor no sistema, herdando os dados e regras da classe Usuario.
 * Define o limite padrao de 3 emprestimos (permitindo aumentar esse limite),
 * gerencia o departamento do professor (com valor inicial padrao e validacao para nao ficar vazio)
 * e implementa o metodo getLimiteEmprestimos().
 */

import java.time.LocalDate; // Trabalha com datas de calendario (ano, mes e dia)

public class Professor extends Usuario {

    // Limite padrao de emprestimos compartilhado por todos os professores
    private static int limiteEmprestimos = 3;

    // Departamento ao qual o professor pertence
    private String departamento;

    // Construtor que repassa os dados basicos para Usuario e define o departamento inicial padrao
    public Professor(String nome, String matricula, LocalDate dataCadastro) throws DadosInvalidos {
        super(nome, matricula, dataCadastro);
        departamento = "Departamento de Ensino e Extensão";
    }

    // Retorna o limite atual de emprestimos definido para professores
    public static int getLimiteProfessor() {
        return limiteEmprestimos;
    }

    // Permite aumentar o limite de emprestimos dos professores, desde que seja maior que o atual
    public static void aumentarLimite(int novoLimite) throws DadosInvalidos {
        if (novoLimite <= limiteEmprestimos) {
            throw new DadosInvalidos("O novo limite tem que ser maior que o atual.");
        }
        limiteEmprestimos = novoLimite;
    }

    // Retorna o departamento atual do professor
    public String getDepartamento() {
        return departamento;
    }

    // Atualiza o departamento, impedindo valor nulo, vazio ou composto apenas por espacos em branco
    public void atualizarDepartamento(String novoDepartamento) throws DadosInvalidos {
        if (novoDepartamento == null || novoDepartamento.trim().equals("")) {
            throw new DadosInvalidos("O departamento nao pode ficar vazio.");
        }
        departamento = novoDepartamento.trim(); // Remove espacos extras nas pontas antes de salvar
    }

    // Implementacao obrigatoria herdada de Usuario retornando o limite de emprestimos do professor
    @Override
    public int getLimiteEmprestimos() {
        return limiteEmprestimos;
    }
}
