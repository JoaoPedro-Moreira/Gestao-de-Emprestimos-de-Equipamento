import java.time.LocalDate;
import java.util.ArrayList;

public class CentrodeRecursos {

    private ArrayList<Equipamento> equipamentos = new ArrayList<Equipamento>();
    private ArrayList<Usuario> usuarios = new ArrayList<Usuario>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<Emprestimo>();
    private ArrayList<Bateria> baterias = new ArrayList<Bateria>();



    private Equipamento buscarEquipamento(String codigo) throws DadosInvalidos {

        if (codigo == null || codigo.trim().isEmpty()) {
            throw new DadosInvalidos("O código do equipamento deve ser informado.");
        }

        int i = 0;
        while (i < equipamentos.size()) {

            Equipamento atual = equipamentos.get(i);

            if (atual.getCodigoPatrimonio().equals(codigo)) {
                return atual;
            }

            i++;
        }

        throw new DadosInvalidos("Equipamento não encontrado com o código: " + codigo);
    }

    private Usuario buscarUsuario(String matricula) throws DadosInvalidos {

        if (matricula == null || matricula.trim().isEmpty()) {
            throw new DadosInvalidos("A matrícula deve ser informada.");
        }

        String limpa = matricula.trim();

        int i = 0;
        while (i < usuarios.size()) {

            Usuario atual = usuarios.get(i);

            if (atual.getMatricula().equals(limpa)) {
                return atual;
            }

            i++;
        }

        throw new DadosInvalidos("Usuário não encontrado com a matrícula: " + matricula);
    }

    private Bateria procurarBateria(String codigo) {

        int i = 0;
        while (i < baterias.size()) {

            Bateria atual = baterias.get(i);

            if (atual.getCodigo().equals(codigo)) {
                return atual;
            }

            i++;
        }

        return null;
    }

    private Emprestimo buscarEmprestimoAbertoDoEquipamento(Equipamento eq)
            throws DadosInvalidos {

        int i = 0;
        while (i < emprestimos.size()) {

            Emprestimo atual = emprestimos.get(i);

            if (atual.getEquipamento().getCodigoPatrimonio().equals(eq.getCodigoPatrimonio())
                    && emprestimoEmAberto(atual)) {
                return atual;
            }

            i++;
        }

        throw new DadosInvalidos("Não há empréstimo em aberto para o equipamento: " + eq.getCodigoPatrimonio());
    }


    private boolean emprestimoEmAberto(Emprestimo e) {
        return e.getDataDevolucaoReal() == null;
    }

    private boolean estaDisponivel(Equipamento eq) {
        return eq.getSituacao().equals("Disponível");
    }

    private boolean estaEmprestado(Equipamento eq) {
        return eq.getSituacao().equals("Emprestado");
    }

    private boolean estaEmManutencao(Equipamento eq) {
        return eq.getSituacao().equals("em Manutenção");
    }


    private boolean codigoEmUso(String codigo) {

        int i = 0;
        while (i < equipamentos.size()) {

            if (equipamentos.get(i).getCodigoPatrimonio().equals(codigo)) {
                return true;
            }

            i++;
        }

        if (procurarBateria(codigo) != null) {
            return true;
        }

        return false;
    }

    private boolean matriculaEmUso(String matricula) {

        if (matricula == null) {
            return false;
        }

        String limpa = matricula.trim();

        int i = 0;
        while (i < usuarios.size()) {

            if (usuarios.get(i).getMatricula().equals(limpa)) {
                return true;
            }

            i++;
        }

        return false;
    }



    public void cadastrarEstudante(String nome, String matricula, LocalDate dataCadastro) throws DadosInvalidos {

        if (matriculaEmUso(matricula)) {
            throw new DadosInvalidos("Já existe um usuário com a matrícula: " + matricula);
        }

        Estudante novo = new Estudante(nome, matricula, dataCadastro);

        usuarios.add(novo);
    }

    public void cadastrarProfessor(String nome, String matricula, LocalDate dataCadastro) throws DadosInvalidos {

        if (matriculaEmUso(matricula)) {
            throw new DadosInvalidos("Já existe um usuário com a matrícula: " + matricula);
        }

        Professor novo = new Professor(nome, matricula, dataCadastro);

        usuarios.add(novo);
    }

    public void cadastrarNotebook(String codigo, String nome, String marca, String modelo, float nivelCarga) throws DadosInvalidos {

        if (codigoEmUso(codigo)) {
            throw new DadosInvalidos("O código já está em uso: " + codigo);
        }

        Notebook novo = new Notebook(codigo, nome, marca, modelo, nivelCarga);

        equipamentos.add(novo);
    }

    public void cadastrarProjetor(String codigo, String nome, String marca, String modelo, Boolean hdmiDisponivel) throws DadosInvalidos {

        if (codigoEmUso(codigo)) {
            throw new DadosInvalidos("O código já está em uso: " + codigo);
        }

        Projetor novo = new Projetor(codigo, nome, marca, modelo, hdmiDisponivel);

        equipamentos.add(novo);
    }

    public void cadastrarCamera(String codigo, String nome, String marca, String modelo, float nivelCargaBateria, boolean cartaoMemoria) throws DadosInvalidos {

        if (codigoEmUso(codigo)) {
            throw new DadosInvalidos("O código já está em uso: " + codigo);
        }

        CameraDigital novo = new CameraDigital(codigo, nome, marca, modelo, nivelCargaBateria, cartaoMemoria);

        equipamentos.add(novo);
    }

    public void cadastrarBateria(String codigo, float nivelCarga) throws DadosInvalidos {

        if (codigoEmUso(codigo)) {
            throw new DadosInvalidos("O código já está em uso: " + codigo);
        }

        Bateria novo = new Bateria(codigo, nivelCarga);

        baterias.add(novo);
    }




    public void retirada(int tipo, String matricula, String codigo, LocalDate data) throws DadosInvalidos {

        Equipamento eq = buscarEquipamento(codigo);

        if (tipo == 2) {
            if (estaEmprestado(eq)) {
                throw new DadosInvalidos("Não é possível enviar para manutenção: o equipamento está emprestado.");
            }
            if (estaEmManutencao(eq)) {
                throw new DadosInvalidos("Não é possível enviar para manutenção: o equipamento já está em manutenção.");
            }
            eq.retiradaManutencao();
            return;
        }

        if (tipo != 1) {
            throw new DadosInvalidos("Tipo de retirada inválido. Use 1 (empréstimo) ou 2 (manutenção).");
        }


        Usuario u = buscarUsuario(matricula);

        if (!estaDisponivel(eq)) {
            throw new DadosInvalidos("Equipamento indisponível. Situação atual: " + eq.getSituacao());
        }

        if (!eq.analiseCondicaoEmprestimo()) {
            throw new DadosInvalidos("Equipamento sem o preparo necessário para retirada.");
        }

        if (!u.estaAtivo()) {
            throw new DadosInvalidos("Cadastro do usuário está inativo.");
        }

        int abertos = contarEmprestimosAbertos(matricula);
        if (abertos >= u.getLimiteEmprestimos()) {
            throw new DadosInvalidos("Limite de empréstimos atingido (" + abertos + " de " + u.getLimiteEmprestimos() + ").");
        }


        Emprestimo novo = new Emprestimo(u, eq, data);
        eq.retiradaEmprestimo();
        emprestimos.add(novo);
    }




    public int devolucao(String codigo, LocalDate data, boolean precisaReparo, Float percentual) throws DadosInvalidos {


        Equipamento eq = buscarEquipamento(codigo);
        Emprestimo emp = buscarEmprestimoAbertoDoEquipamento(eq);

        if (data == null) {
            throw new DadosInvalidos("A data da devolução deve ser informada.");
        }

        if (data.isBefore(emp.getDataRetirada())) {
            throw new DadosInvalidos("A data da devolução não pode ser anterior à data da retirada.");
        }

        if (eq instanceof Carga) {
            if (percentual == null) {
                throw new DadosInvalidos("Informe o percentual de carga observado na devolução.");
            }
            if (percentual < 0 || percentual > 100) {
                throw new DadosInvalidos("A carga deve estar entre 0% e 100%.");
            }
        }


        emp.registrarDevolucao(data);

        if (eq instanceof Carga) {
            Carga item = (Carga) eq;
            item.atualizarCargaAtual(percentual);
        }

        eq.devolucao();
        if (precisaReparo) {
            eq.retiradaManutencao();
        }

        return emp.consultarAtraso();
    }



    public void encerrarManutencao(String codigo) throws DadosInvalidos {

        Equipamento eq = buscarEquipamento(codigo);

        if (!estaEmManutencao(eq)) {
            throw new DadosInvalidos("O equipamento não está em manutenção. Situação atual: " + eq.getSituacao());
        }

        eq.encerramentoManutencao();
    }



    public int contarEmprestimosAbertos(String matricula) throws DadosInvalidos {

        Usuario u = buscarUsuario(matricula);

        int contador = 0;
        int i = 0;
        while (i < emprestimos.size()) {

            Emprestimo atual = emprestimos.get(i);

            if (atual.getUsuario().getMatricula().equals(u.getMatricula()) && emprestimoEmAberto(atual)) {
                contador++;
            }

            i++;
        }

        return contador;
    }

    public Emprestimo buscarEmprestimoAberto(String matricula, String codigo)
            throws DadosInvalidos {

        if (matricula == null) {
            throw new DadosInvalidos("A matrícula não pode ser nula.");
        }

        if (codigo == null) {
            throw new DadosInvalidos("O código do equipamento não pode ser nulo.");
        }

        Usuario u = buscarUsuario(matricula);
        Equipamento eq = buscarEquipamento(codigo);

        int i = 0;
        while (i < emprestimos.size()) {

            Emprestimo atual = emprestimos.get(i);

            if (atual.getUsuario().getMatricula().equals(u.getMatricula()) && atual.getEquipamento().getCodigoPatrimonio().equals(eq.getCodigoPatrimonio()) && emprestimoEmAberto(atual)) {
                return atual;
            }

            i++;
        }

        throw new DadosInvalidos("Não há empréstimo em aberto do usuário " + u.getMatricula() + " para o equipamento " + eq.getCodigoPatrimonio() + ".");
    }



   public void atualizarDepartamento(String matricula, String departamento)
            throws DadosInvalidos {

        Usuario u = buscarUsuario(matricula);

        if (!(u instanceof Professor)) {
            throw new DadosInvalidos("Operação não permitida: o usuário " + u.getMatricula() + " é estudante e não possui departamento.");
        }

        Professor p = (Professor) u;
        p.atualizarDepartamento(departamento);
    }

    public void alternarSituacaoUsuario(String matricula, LocalDate dataAlteracao) throws DadosInvalidos {
        Usuario u = buscarUsuario(matricula);
        u.alternaSituacaoAtual(dataAlteracao);
    }



    private Carga localizarItemDeCarga(String codigo) throws DadosInvalidos {

        if (codigo == null || codigo.trim().isEmpty()) {
            throw new DadosInvalidos("O código do item deve ser informado.");
        }

        int i = 0;
        while (i < equipamentos.size()) {

            Equipamento atual = equipamentos.get(i);

            if (atual.getCodigoPatrimonio().equals(codigo)) {
                if (atual instanceof Carga) {
                    return (Carga) atual;
                }
                throw new DadosInvalidos("O equipamento " + codigo + " não possui bateria. Operação de bateria não permitida.");
            }

            i++;
        }

        Bateria b = procurarBateria(codigo);
        if (b != null) {
            return b;
        }

        throw new DadosInvalidos("Nenhum equipamento ou bateria encontrado com o código: " + codigo);
    }

    public float consultarCarga(String codigo) throws DadosInvalidos {
        Carga item = localizarItemDeCarga(codigo);
        return item.consultarCarga();
    }

    public int consultarTempoMinimo(String codigo) throws DadosInvalidos {
        Carga item = localizarItemDeCarga(codigo);
        return item.tempoMinimoCarregamento();
    }

    public void carregarPorTempo(String codigo, int minutos) throws DadosInvalidos {
        Carga item = localizarItemDeCarga(codigo);
        item.carregamentoPorTempo(minutos);
    }

    public void carregarPorPercentual(String codigo, float percentual) throws DadosInvalidos {
        Carga item = localizarItemDeCarga(codigo);
        item.atualizarCargaAtual(percentual);
    }
}
