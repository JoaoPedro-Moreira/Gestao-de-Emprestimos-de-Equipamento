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
            return false; // o construtor de Usuario recusa matrícula nula depois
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


}


