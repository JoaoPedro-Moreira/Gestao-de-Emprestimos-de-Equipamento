import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        CentrodeRecursos centro = new CentrodeRecursos();

        int opcao = -1, tipo = 0, subOpcao = 0, minutos = 0, prazo = 0, novoLimite = 0, diasAtrasados = 0, contador = 0;
        String nome = "", matricula = "", codigo = "", codigoPatrimonio = "", marca = "", modelo = "", novoDepartamento = "", entradaCarga = "";
        float nivelCarga = 0, nivelCargaBateria = 0, percentualCarga = 0;
        Float cargaDevolucao = null;
        boolean hdmiDisponivel = false, cartaoMemoria = false, precisaReparo = false;
        LocalDate dataCadastro = null, dataAlteracao = null, dataRetirada = null, devolucaoEfetiva = null;
        Emprestimo emp = null;

        while (opcao != 0) {
            System.out.println();
            System.out.println("MENU PRINCIPAL");
            System.out.println("1 -  Cadastrar Usuário");
            System.out.println("2 -  Cadastrar Equipamento");
            System.out.println("3 -  Cadastrar Bateria Portátil");
            System.out.println("4 -  Alterar Situação do Usuário");
            System.out.println("5 -  Atualizar Departamento de Professor");
            System.out.println("6 -  Registrar Retirada");
            System.out.println("7 -  Registrar Devolução");
            System.out.println("8 -  Encerrar Manutenção");
            System.out.println("9 -  Operações de Carga / Bateria");
            System.out.println("10 - Consultar Empréstimos");
            System.out.println("11 - Prazos e Limites");
            System.out.println("0 -  Sair");

            try {
                System.out.print("Opção: ");
                opcao = Integer.parseInt(teclado.nextLine());

                switch (opcao) {
                    case 1:
                        System.out.println();
                        System.out.println("Cadastrar Usuário");
                        System.out.println("1 - Estudante");
                        System.out.println("2 - Professor");
                        System.out.print("Tipo: ");
                        tipo = Integer.parseInt(teclado.nextLine());

                        System.out.print("Nome: ");
                        nome = teclado.nextLine();
                        System.out.print("Matrícula: ");
                        matricula = teclado.nextLine();
                        System.out.print("Data de cadastro (dd/MM/yyyy): ");
                        dataCadastro = LocalDate.parse(teclado.nextLine(), formato);

                        if (tipo == 1) {
                            centro.cadastrarEstudante(nome, matricula, dataCadastro);
                            System.out.println("Estudante cadastrado com sucesso!");
                        } else if (tipo == 2) {
                            centro.cadastrarProfessor(nome, matricula, dataCadastro);
                            System.out.println("Professor cadastrado com sucesso!");
                        } else {
                            System.out.println("Tipo inválido.");
                        }
                        break;

                    case 2:
                        System.out.println();
                        System.out.println("Cadastrar Equipamento");
                        System.out.println("1 - Notebook");
                        System.out.println("2 - Projetor");
                        System.out.println("3 - Câmera Digital");
                        System.out.print("Tipo: ");
                        tipo = Integer.parseInt(teclado.nextLine());

                        System.out.print("Código de patrimônio: ");
                        codigoPatrimonio = teclado.nextLine();
                        System.out.print("Nome: ");
                        nome = teclado.nextLine();
                        System.out.print("Marca: ");
                        marca = teclado.nextLine();
                        System.out.print("Modelo: ");
                        modelo = teclado.nextLine();

                        if (tipo == 1) {
                            System.out.print("Carga inicial (0% a 100%): ");
                            nivelCargaBateria = Float.parseFloat(teclado.nextLine());
                            centro.cadastrarNotebook(codigoPatrimonio, nome, marca, modelo, nivelCargaBateria);
                            System.out.println("Notebook cadastrado com sucesso!");
                        } else if (tipo == 2) {
                            System.out.print("Possui cabo HDMI? (S/N): ");
                            hdmiDisponivel = teclado.nextLine().equalsIgnoreCase("S");
                            centro.cadastrarProjetor(codigoPatrimonio, nome, marca, modelo, hdmiDisponivel);
                            System.out.println("Projetor cadastrado com sucesso!");
                        } else if (tipo == 3) {
                            System.out.print("Carga inicial (0% a 100%): ");
                            nivelCargaBateria = Float.parseFloat(teclado.nextLine());
                            System.out.print("Possui cartão de memória? (S/N): ");
                            cartaoMemoria = teclado.nextLine().equalsIgnoreCase("S");
                            centro.cadastrarCamera(codigoPatrimonio, nome, marca, modelo, nivelCargaBateria, cartaoMemoria);
                            System.out.println("Câmera cadastrada com sucesso!");
                        } else {
                            System.out.println("Tipo inválido.");
                        }
                        break;

                    case 3:
                        System.out.println();
                        System.out.println("Cadastrar Bateria Portátil");
                        System.out.print("Código da bateria: ");
                        codigo = teclado.nextLine();
                        System.out.print("Nível de carga inicial (0% a 100%): ");
                        nivelCarga = Float.parseFloat(teclado.nextLine());

                        centro.cadastrarBateria(codigo, nivelCarga);
                        System.out.println("Bateria cadastrada com sucesso!");
                        break;

                    case 4:
                        System.out.println();
                        System.out.println("Alterar Situação do Usuário");
                        System.out.print("Matrícula do usuário: ");
                        matricula = teclado.nextLine();
                        System.out.print("Data da alteração (dd/MM/yyyy): ");
                        dataAlteracao = LocalDate.parse(teclado.nextLine(), formato);

                        centro.alternarSituacaoUsuario(matricula, dataAlteracao);
                        System.out.println("Situação alterada com sucesso!");
                        break;

                    case 5:
                        System.out.println();
                        System.out.println("Atualizar Departamento de Professor");
                        System.out.print("Matrícula do professor: ");
                        matricula = teclado.nextLine();
                        System.out.print("Novo departamento: ");
                        novoDepartamento = teclado.nextLine();

                        centro.atualizarDepartamento(matricula, novoDepartamento);
                        System.out.println("Departamento atualizado com sucesso!");
                        break;

                    case 6:
                        System.out.println();
                        System.out.println("Registrar Retirada");
                        System.out.println("1 - Empréstimo");
                        System.out.println("2 - Manutenção");
                        System.out.print("Tipo: ");
                        tipo = Integer.parseInt(teclado.nextLine());

                        System.out.print("Código do equipamento: ");
                        codigoPatrimonio = teclado.nextLine();

                        if (tipo == 1) {
                            System.out.print("Matrícula do usuário: ");
                            matricula = teclado.nextLine();
                            System.out.print("Data de retirada (dd/MM/yyyy): ");
                            dataRetirada = LocalDate.parse(teclado.nextLine(), formato);

                            centro.retirada(1, matricula, codigoPatrimonio, dataRetirada);
                            System.out.println("Empréstimo registrado com sucesso!");
                        } else if (tipo == 2) {
                            centro.retirada(2, null, codigoPatrimonio, null);
                            System.out.println("Equipamento enviado para manutenção!");
                        } else {
                            System.out.println("Tipo inválido.");
                        }
                        break;

                    case 7:
                        System.out.println();
                        System.out.println("Registrar Devolução");
                        System.out.print("Código do equipamento: ");
                        codigoPatrimonio = teclado.nextLine();
                        System.out.print("Data da devolução (dd/MM/yyyy): ");
                        devolucaoEfetiva = LocalDate.parse(teclado.nextLine(), formato);
                        System.out.print("O equipamento precisa de reparo? (S/N): ");
                        precisaReparo = teclado.nextLine().equalsIgnoreCase("S");
                        System.out.print("Percentual de carga na devolução (deixe em branco se for projetor): ");
                        entradaCarga = teclado.nextLine();
                        if (entradaCarga.trim().isEmpty()) {
                            cargaDevolucao = null;
                        } else {
                            cargaDevolucao = Float.parseFloat(entradaCarga);
                        }

                        diasAtrasados = centro.devolucao(codigoPatrimonio, devolucaoEfetiva, precisaReparo, cargaDevolucao);
                        if (diasAtrasados > 0) {
                            System.out.println("Devolução registrada com atraso de " + diasAtrasados + " dia(s).");
                        } else {
                            System.out.println("Devolução registrada dentro do prazo!");
                        }
                        break;

                    case 8:
                        System.out.println();
                        System.out.println("Encerrar Manutenção");
                        System.out.print("Código do equipamento: ");
                        codigoPatrimonio = teclado.nextLine();

                        centro.encerrarManutencao(codigoPatrimonio);
                        System.out.println("Manutenção encerrada! Equipamento disponível.");
                        break;

                    case 9:
                        System.out.println();
                        System.out.println("Operações de Carga / Bateria");
                        System.out.println("1 - Consultar carga atual");
                        System.out.println("2 - Atualizar carga atual");
                        System.out.println("3 - Consultar tempo mínimo de carregamento");
                        System.out.println("4 - Carregar por tempo (minutos)");
                        System.out.print("Sub-opção: ");
                        subOpcao = Integer.parseInt(teclado.nextLine());

                        System.out.print("Código do equipamento ou bateria: ");
                        codigo = teclado.nextLine();

                        if (subOpcao == 1) {
                            System.out.println("Carga atual: " + centro.consultarCarga(codigo) + "%");
                        } else if (subOpcao == 2) {
                            System.out.print("Novo percentual de carga (0 a 100): ");
                            percentualCarga = Float.parseFloat(teclado.nextLine());
                            centro.carregarPorPercentual(codigo, percentualCarga);
                            System.out.println("Carga atualizada com sucesso!");
                        } else if (subOpcao == 3) {
                            System.out.println("Tempo mínimo para 100%: " + centro.consultarTempoMinimo(codigo) + " minutos");
                        } else if (subOpcao == 4) {
                            System.out.print("Tempo de carregamento (minutos): ");
                            minutos = Integer.parseInt(teclado.nextLine());
                            centro.carregarPorTempo(codigo, minutos);
                            System.out.println("Carregamento registrado com sucesso!");
                        } else {
                            System.out.println("Sub-opção inválida.");
                        }
                        break;

                    case 10:
                        System.out.println();
                        System.out.println("Consultar Empréstimos");
                        System.out.println("1 - Contar empréstimos em aberto por usuário");
                        System.out.println("2 - Buscar empréstimo em aberto (usuário e equipamento)");
                        System.out.print("Sub-opção: ");
                        subOpcao = Integer.parseInt(teclado.nextLine());

                        if (subOpcao == 1) {
                            System.out.print("Matrícula do usuário: ");
                            matricula = teclado.nextLine();
                            contador = centro.contarEmprestimosAbertos(matricula);
                            System.out.println("Empréstimos em aberto: " + contador);
                        } else if (subOpcao == 2) {
                            System.out.print("Matrícula do usuário: ");
                            matricula = teclado.nextLine();
                            System.out.print("Código do equipamento: ");
                            codigoPatrimonio = teclado.nextLine();
                            emp = centro.buscarEmprestimoAberto(matricula, codigoPatrimonio);
                            System.out.println("Usuário: " + emp.getUsuario().getNome());
                            System.out.println("Equipamento: " + emp.getEquipamento().getNome());
                            System.out.println("Data retirada: " + emp.getDataRetirada().format(formato));
                            System.out.println("Devolução prevista: " + emp.getDataPrevistaDevolucao().format(formato));
                        } else {
                            System.out.println("Sub-opção inválida.");
                        }
                        break;

                    case 11:
                        System.out.println();
                        System.out.println("Prazos e Limites");
                        System.out.println("1 - Consultar prazos e limites atuais");
                        System.out.println("2 - Alterar prazo de Notebook");
                        System.out.println("3 - Alterar prazo de Projetor");
                        System.out.println("4 - Alterar prazo de Câmera Digital");
                        System.out.println("5 - Alterar limite de Estudante");
                        System.out.println("6 - Alterar limite de Professor");
                        System.out.print("Sub-opção: ");
                        subOpcao = Integer.parseInt(teclado.nextLine());

                        if (subOpcao == 1) {
                            System.out.println("Prazo Notebook: " + Notebook.getPrazoEmprestimo() + " dias");
                            System.out.println("Prazo Projetor: " + Projetor.getPrazoEmprestimo() + " dias");
                            System.out.println("Prazo Câmera Digital: " + CameraDigital.getPrazoEmprestimo() + " dias");
                            System.out.println("Limite Estudante: " + Estudante.getLimiteEstudante() + " equipamentos");
                            System.out.println("Limite Professor: " + Professor.getLimiteProfessor() + " equipamentos");
                        } else if (subOpcao == 2) {
                            System.out.print("Novo prazo para Notebook (dias): ");
                            prazo = Integer.parseInt(teclado.nextLine());
                            Notebook.setPrazoEmprestimo(prazo);
                            System.out.println("Prazo atualizado!");
                        } else if (subOpcao == 3) {
                            System.out.print("Novo prazo para Projetor (dias): ");
                            prazo = Integer.parseInt(teclado.nextLine());
                            Projetor.setPrazoEmprestimo(prazo);
                            System.out.println("Prazo atualizado!");
                        } else if (subOpcao == 4) {
                            System.out.print("Novo prazo para Câmera Digital (dias): ");
                            prazo = Integer.parseInt(teclado.nextLine());
                            CameraDigital.setPrazoEmprestimo(prazo);
                            System.out.println("Prazo atualizado!");
                        } else if (subOpcao == 5) {
                            System.out.print("Novo limite para Estudante: ");
                            novoLimite = Integer.parseInt(teclado.nextLine());
                            Estudante.alterarLimiteEmprestimos(novoLimite);
                            System.out.println("Limite atualizado!");
                        } else if (subOpcao == 6) {
                            System.out.print("Novo limite para Professor: ");
                            novoLimite = Integer.parseInt(teclado.nextLine());
                            Professor.aumentarLimite(novoLimite);
                            System.out.println("Limite atualizado!");
                        } else {
                            System.out.println("Sub-opção inválida.");
                        }
                        break;

                    case 0:
                        System.out.println("Encerrando o sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (DadosInvalidos e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Erro: digite apenas números.");
            } catch (DateTimeParseException e) {
                System.out.println("Erro: data inválida. Use dd/MM/yyyy.");
            }
        }
    }
}
