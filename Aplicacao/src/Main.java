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
                // nextLine() le a linha digitada; parseInt converte para número (se não for número, lança NumberFormatException).
                opcao = Integer.parseInt(teclado.nextLine());

                
                switch (opcao) {
                    // CASE 1 - Cadastrar usuário: pede tipo, nome, matrícula e data.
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
                            //  valida e adiciona na lista de usuários.
                            centro.cadastrarEstudante(nome, matricula, dataCadastro);
                            System.out.println("Estudante cadastrado com sucesso!");
                        } else if (tipo == 2) {
                            
                            centro.cadastrarProfessor(nome, matricula, dataCadastro);
                            System.out.println("Professor cadastrado com sucesso!");
                        } else {
                            System.out.println("Tipo inválido.");
                        }
                        break;

                    // CASE 2 - Cadastrar equipamento: dados comuns (código, nome, marca, modelo) + dados específicos de cada tipo.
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
                            // Puxa cadastrarNotebook() -> new Notebook(...) -> super(...) em Equipamento valida os dados comuns.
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

                    // CASE 3 - Cadastrar bateria portátil.
                    case 3:
                        System.out.println();
                        System.out.println("Cadastrar Bateria Portátil");
                        System.out.print("Código da bateria: ");
                        codigo = teclado.nextLine();
                        System.out.print("Nível de carga inicial (0% a 100%): ");
                        nivelCarga = Float.parseFloat(teclado.nextLine());

                        // Puxa cadastrarBateria(): cria a Bateria e guarda na lista de baterias.
                        centro.cadastrarBateria(codigo, nivelCarga);
                        System.out.println("Bateria cadastrada com sucesso!");
                        break;

                    // CASE 4 - Alternar a situação do usuário (ATIVA <-> INATIVA).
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

                    // CASE 5 - Atualizar departamento (só professor).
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

                    // CASE 6 - Registrar retirada: 1 = empréstimo, 2 = manutenção.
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

                            //  valida disponibilidade, condição do equipamento, usuário ativo e limite; então cria o Emprestimo.
                            centro.retirada(1, matricula, codigoPatrimonio, dataRetirada);
                            System.out.println("Empréstimo registrado com sucesso!");
                        } else if (tipo == 2) {
                            // Para manutenção, matrícula e data não são necessárias (null).
                            centro.retirada(2, null, codigoPatrimonio, null);
                            System.out.println("Equipamento enviado para manutenção!");
                        } else {
                            System.out.println("Tipo inválido.");
                        }
                        break;

                    // CASE 7 - Registrar devolução.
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
                        // Lê a carga como texto; em branco = projetor (sem bateria).
                        entradaCarga = teclado.nextLine();
                        // Se o texto estiver vazio, a carga fica null (Float é objeto, aceita null); senão é convertida para número com parseFloat.
                        if (entradaCarga.trim().isEmpty()) {
                            cargaDevolucao = null;
                        } else {
                            cargaDevolucao = Float.parseFloat(entradaCarga);
                        }

                        // fecha o empréstimo, atualiza a carga, libera (ou manda para manutenção) e RETORNA os dias de atraso.
                        diasAtrasados = centro.devolucao(codigoPatrimonio, devolucaoEfetiva, precisaReparo, cargaDevolucao);
                        // Mostra a mensagem de atraso ou de devolução dentro do prazo.
                        if (diasAtrasados > 0) {
                            System.out.println("Devolução registrada com atraso de " + diasAtrasados + " dia(s).");
                        } else {
                            System.out.println("Devolução registrada dentro do prazo!");
                        }
                        break;

                    // CASE 8 - Encerrar manutenção.
                    case 8:
                        System.out.println();
                        System.out.println("Encerrar Manutenção");
                        System.out.print("Código do equipamento: ");
                        codigoPatrimonio = teclado.nextLine();

                        // só funciona se o equipamento estiver 'em Manutenção'.
                        centro.encerrarManutencao(codigoPatrimonio);
                        System.out.println("Manutenção encerrada! Equipamento disponível.");
                        break;

                    // CASE 9 - Operações de carga: o 'código' pode ser de um equipamento (notebook/câmera) ou de uma bateria portátil.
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

                    // CASE 10 - Consultas de empréstimos.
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
                            // Puxa buscarEmprestimoAberto(): devolve o objeto Emprestimo (ou lança DadosInvalidos se não houver).
                            emp = centro.buscarEmprestimoAberto(matricula, codigoPatrimonio);
                            // Encadeamento de getters: Emprestimo -> Usuario -> nome.
                            System.out.println("Usuário: " + emp.getUsuario().getNome());
                            System.out.println("Equipamento: " + emp.getEquipamento().getNome());
                            
                            System.out.println("Data retirada: " + emp.getDataRetirada().format(formato));
                            System.out.println("Devolução prevista: " + emp.getDataPrevistaDevolucao().format(formato));
                        } else {
                            System.out.println("Sub-opção inválida.");
                        }
                        break;

                    // CASE 11 - Prazos e limites (todos static: valem para a classe inteira).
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
                            // Chamada static: direto na classe, sem criar objeto.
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
                            // Só aceita limite maior que o atual.
                            Estudante.alterarLimiteEmprestimos(novoLimite);
                            System.out.println("Limite atualizado!");
                        } else if (subOpcao == 6) {
                            System.out.print("Novo limite para Professor: ");
                            novoLimite = Integer.parseInt(teclado.nextLine());
                            // 
                            Professor.aumentarLimite(novoLimite);
                            System.out.println("Limite atualizado!");
                        } else {
                            System.out.println("Sub-opção inválida.");
                        }
                        break;

                    // CASE 0 - Sair: o laço termina porque opcao == 0.
                    case 0:
                        System.out.println("Encerrando o sistema...");
                        break;

                    // Qualquer outro número.
                    default:
                        System.out.println("Opção inválida.");
                }
            // Erro de regra de negócio, lançado em qualquer classe; e.getMessage() é o texto passado ao construtor da exceção.
            } catch (DadosInvalidos e) {
                System.out.println("Erro: " + e.getMessage());
            // Digitou letra onde precisava de número (parseInt/parseFloat).
            } catch (NumberFormatException e) {
                System.out.println("Erro: digite apenas números.");
            // Data fora do formato dd/MM/yyyy.
            } catch (DateTimeParseException e) {
                System.out.println("Erro: data inválida. Use dd/MM/yyyy.");
            }
        }
    }
}
