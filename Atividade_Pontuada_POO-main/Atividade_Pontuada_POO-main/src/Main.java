import bateria.BateriaPortatil;
import bateria.Carregamento;
import centro.CentroDeRecursos;
import centro.Emprestimo;
import equipamentos.CameraDigital;
import equipamentos.Equipamentos;
import equipamentos.Notebook;
import equipamentos.Projetor;
import usuarios.Estudante;
import usuarios.Professor;
import usuarios.Usuario;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        CentroDeRecursos centro = new CentroDeRecursos();

        int opcao = -1,  tipo = 0, matricula = 0, diasAtraso = 0, opcaoConsulta = 0, matriculaEmprestimo = 0, quantidade = 0;
        double carga = 0;
        String nome = "", codigo = "", marca = "", modelo = "";
        boolean cartao = false, cabo = true, necessitaReparo = false;
        LocalDate data = null;
        String codigoDevolucao = "", codigoManutencao = "", codigoEncerramento = "", codigoEmprestimo = "";
        Equipamentos equipamentoDevolucao = null;
        LocalDate dataDevolucao = null, dataManutencao = null;
        Double percentualDevolucao = null;
        Emprestimo emprestimoEncontrado = null;

        do {
            exibirMenu();
            try {
                opcao = scan.nextInt();
                scan.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Erro: digite um número inteiro válido!");
                scan.nextLine();
                opcao = -1;
                continue;
            }

            switch (opcao) {

                case 1:

                        try {
                            System.out.println("\n--- Tipos de Usuário ---");
                            System.out.println("1 - Estudante");
                            System.out.println("2 - Professor");
                            System.out.print("Selecione o tipo de usuário desejado: ");
                            tipo = scan.nextInt();
                            scan.nextLine();
                        } catch (InputMismatchException e) {
                            System.out.println("Erro: digite um número inteiro válido!");
                            scan.nextLine();
                            continue;
                        }

                         System.out.print("Informe o nome do usuário que deseja cadastrar: ");
                         nome = scan.nextLine();

                        try {
                            System.out.print("Informe a matrícula do usuário que deseja cadastrar: ");
                            matricula = scan.nextInt();
                            scan.nextLine();
                        } catch (InputMismatchException e) {
                            System.out.println("Erro: digite um número inteiro válido!");
                            scan.nextLine();
                            continue;
                        }

                    try {
                        if (tipo == 1) {
                            centro.cadastrarUsuario(new Estudante(nome, matricula));
                        } else if (tipo == 2) {
                            centro.cadastrarUsuario(new Professor(nome, matricula));
                        } else {
                            throw new IllegalArgumentException("Tipo de usuário inválido!");
                        }
                        System.out.println("Usuário cadastrado com sucesso!");
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 2:

                        try {
                            System.out.println("\n---- Tipos de Equipamentos ----");
                            System.out.println("1 - Notebook");
                            System.out.println("2 - Projetor");
                            System.out.println("3 - Câmera digital");
                            System.out.print("Selecione o tipo de equipamento desejado: ");
                            tipo = scan.nextInt();
                            scan.nextLine();
                        } catch (InputMismatchException e) {
                            System.out.println("Erro: digite um número inteiro válido!");
                            scan.nextLine();
                            continue;
                        }


                    if (tipo < 1 || tipo > 3) {
                        System.out.println("Erro: tipo de equipamento inválido!");
                        break;
                    }

                    System.out.print("Informe o código de patrimônio: ");
                    codigo = scan.nextLine();
                    System.out.print("Informe o nome do equipamento: ");
                    nome = scan.nextLine();
                    System.out.print("Informe a marca do equipamento: ");
                    marca = scan.nextLine();
                    System.out.print("Informe o modelo do equipamento: ");
                    modelo = scan.nextLine();

                    if (tipo == 1 || tipo == 3) {
                            try {
                                System.out.print("Informe a Carga inicial (0 a 100): ");
                                carga = scan.nextDouble();scan.nextLine();

                            } catch (InputMismatchException e) {
                                System.out.println("Erro: digite um número válido!");
                                scan.nextLine();
                               continue;
                            }
                    }

                    if (tipo == 2) {
                        System.out.print("O cabo HDMI está disponível? (s/n): ");
                        cabo = scan.nextLine().equalsIgnoreCase("s");
                    }

                    if (tipo == 3) {
                        System.out.print("O Cartão de memória está instalado? (s/n): ");
                        cartao = scan.nextLine().equalsIgnoreCase("s");
                    }

                    try {
                        if (tipo == 1) {
                            centro.cadastrarEquipamento(new Notebook(codigo, nome, marca, modelo, carga));
                        } else if (tipo == 2) {
                            centro.cadastrarEquipamento(new Projetor(codigo, nome, marca, modelo, cabo));
                        } else {
                            centro.cadastrarEquipamento(new CameraDigital(codigo, nome, marca, modelo, carga, cartao));
                        }
                        System.out.println("Equipamento cadastrado com sucesso!");
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.print("\nInforme o código da bateria: ");
                    codigo = scan.nextLine();


                        try {
                            System.out.print("Informe a carga inicial (0 a 100): ");
                            carga = scan.nextDouble();
                            scan.nextLine();
                        } catch (InputMismatchException e) {
                            System.out.println("Erro: digite um número válido!");
                            scan.nextLine();
                            continue;
                        }


                    try {
                        centro.cadastrarBateria(new BateriaPortatil(codigo, carga));
                        System.out.println("Bateria cadastrada com sucesso!");
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 4:

                        try {
                            System.out.print("\n Informe a matrícula do usuário: ");
                            matricula = scan.nextInt();
                            scan.nextLine();

                        } catch (InputMismatchException e) {
                            System.out.println("Erro: digite um número inteiro válido!");
                            scan.nextLine();
                            continue;
                        }


                    System.out.print("Código do equipamento: ");
                    codigo = scan.nextLine();

                        try {
                            System.out.print("Informe a data da retirada, siga esse modelo: (aaaa-mm-dd): ");
                            data = LocalDate.parse(scan.nextLine());

                        } catch (DateTimeParseException e) {
                            System.out.println("Erro: data inválida! Use o formato aaaa-mm-dd.");
                            continue;
                        }


                    try {
                        centro.retiradaEquipamentos(1, matricula, codigo, data);
                        System.out.println("Empréstimo registrado com sucesso!");
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                    case 5:
                    System.out.print("\nInforme o código do equipamento: ");
                    codigoDevolucao = scan.nextLine();

                    equipamentoDevolucao = centro.localizarEquipamentos(codigoDevolucao);
                    if (equipamentoDevolucao == null) {
                        System.out.println("Erro: equipamento não localizado: " + codigoDevolucao);
                        break;
                    }

                    try {
                        System.out.print("Informe a data efetiva da devolução (aaaa-mm-dd): ");
                        dataDevolucao = LocalDate.parse(scan.nextLine());
                    } catch (DateTimeParseException e) {
                        System.out.println("Erro: data inválida! Use o formato aaaa-mm-dd.");
                        break;
                    }

                    System.out.print("O equipamento precisa de reparo? (s/n): ");
                    necessitaReparo = scan.nextLine().equalsIgnoreCase("s");

                    percentualDevolucao = null;
                    if (!(equipamentoDevolucao instanceof Projetor)) {
                        try {
                            System.out.print("Informe o percentual de carga observado (0 a 100): ");
                            percentualDevolucao = scan.nextDouble();
                            scan.nextLine();
                        } catch (InputMismatchException e) {
                            System.out.println("Erro: digite um número válido!");
                            scan.nextLine();
                            break;
                        }
                    }

                    try {
                        diasAtraso = centro.devolverEquipamento(codigoDevolucao, dataDevolucao,
                                necessitaReparo, percentualDevolucao);
                        System.out.println("Devolução registrada com sucesso!");
                        if (diasAtraso > 0) {
                            System.out.println("Devolução com atraso de " + diasAtraso + " dia(s).");
                        } else {
                            System.out.println("Devolução dentro do prazo.");
                        }
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 6:
                    System.out.print("\nInforme o código do equipamento: ");
                    codigoManutencao = scan.nextLine();

                    try {
                        System.out.print("Informe a data da retirada (aaaa-mm-dd): ");
                        dataManutencao = LocalDate.parse(scan.nextLine());
                    } catch (DateTimeParseException e) {
                        System.out.println("Erro: data inválida! Use o formato aaaa-mm-dd.");
                        break;
                    }

                    try {
                        centro.retiradaEquipamentos(2, null, codigoManutencao, dataManutencao);
                        System.out.println("Equipamento enviado para manutenção com sucesso!");
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 7:
                    System.out.print("\nInforme o código do equipamento: ");
                    codigoEncerramento = scan.nextLine();

                    try {
                        centro.encerrarManutencao(codigoEncerramento);
                        System.out.println("Manutenção encerrada com sucesso! O equipamento está disponível.");
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 8:
                    System.out.println("\n--- Consultar empréstimos ---");
                    System.out.println("1 - Quantidade de empréstimos em aberto de um usuário");
                    System.out.println("2 - Buscar empréstimo em aberto (usuário e equipamento)");
                    System.out.print("Escolha uma opção: ");
                    try {
                        opcaoConsulta = scan.nextInt();
                        scan.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Erro: digite um número inteiro válido!");
                        scan.nextLine();
                        break;
                    }

                    if (opcaoConsulta != 1 && opcaoConsulta != 2) {
                        System.out.println("Erro: opção inválida!");
                        break;
                    }

                    try {
                        System.out.print("Informe a matrícula do usuário: ");
                        matriculaEmprestimo = scan.nextInt();
                        scan.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Erro: digite um número inteiro válido!");
                        scan.nextLine();
                        break;
                    }

                    if (opcaoConsulta == 1) {
                        try {
                            quantidade = centro.consultarEmprestimosEmAberto(matriculaEmprestimo);
                            System.out.println("Empréstimos em aberto: " + quantidade);
                        } catch (IllegalArgumentException | IllegalStateException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                    } else {
                        System.out.print("Informe o código do equipamento: ");
                        codigoEmprestimo = scan.nextLine();

                        try {
                            emprestimoEncontrado = centro.buscarEmprestimoEmAberto(matriculaEmprestimo, codigoEmprestimo);
                            System.out.println("\n--- Empréstimo em aberto ---");
                            System.out.println("Usuário: " + emprestimoEncontrado.getUsuario().getNome());
                            System.out.println("Matrícula: " + emprestimoEncontrado.getUsuario().getMatricula());
                            System.out.println("Equipamento: " + emprestimoEncontrado.getEquipamento().getNome());
                            System.out.println("Código de patrimônio: " + emprestimoEncontrado.getEquipamento().getCodigoPatrimonio());
                            System.out.println("Data da retirada: " + emprestimoEncontrado.getDataRetirada());
                            System.out.println("Data prevista para devolução: " + emprestimoEncontrado.getDataPrevistaDevolucao());
                        } catch (IllegalArgumentException | IllegalStateException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                    }
                    break;
                case 9:
                    System.out.print("\nInforme o código do item (patrimônio ou código da bateria): ");
                    String codigoBateria = scan.nextLine();

                    Carregamento itemCarga;
                    try {
                        itemCarga = centro.localizarItemCarregavel(codigoBateria);
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        System.out.println("Erro: " + e.getMessage());
                        break;
                    }

                    int opcaoBateria = -1;
                    do {
                        System.out.println("\n--- Operações de bateria ---");
                        System.out.println("1 - Consultar percentual atual");
                        System.out.println("2 - Consultar tempo mínimo para atingir 100%");
                        System.out.println("3 - Carregar por tempo");
                        System.out.println("4 - Carregar por percentual");
                        System.out.println("0 - Voltar ao menu");
                        System.out.print("Escolha uma opção: ");
                        try {
                            opcaoBateria = scan.nextInt();
                            scan.nextLine();
                        } catch (InputMismatchException e) {
                            System.out.println("Erro: digite um número inteiro válido!");
                            scan.nextLine();
                            opcaoBateria = -1;
                            continue;
                        }

                        switch (opcaoBateria) {
                            case 1:
                                System.out.println("Carga atual: " + itemCarga.consultarCarga() + "%");
                                break;
                            case 2:
                                System.out.println("Tempo mínimo para atingir 100%: " + itemCarga.calcularTempoMinimoCarregamento() + " minuto(s)");
                                break;
                            case 3:
                                try {
                                    System.out.print("Informe o tempo de carregamento (minutos): ");
                                    int minutosCarga = scan.nextInt();
                                    scan.nextLine();
                                    itemCarga.atualizarCargaPorTempo(minutosCarga);
                                    System.out.println("Carga atual: " + itemCarga.consultarCarga() + "%");
                                } catch (InputMismatchException e) {
                                    System.out.println("Erro: digite um número inteiro válido!");
                                    scan.nextLine();
                                } catch (IllegalArgumentException | IllegalStateException e) {
                                    System.out.println("Erro: " + e.getMessage());
                                }
                                break;
                            case 4:
                                try {
                                    System.out.print("Informe o percentual (0 a 100): ");
                                    double percentualCarga = scan.nextDouble();
                                    scan.nextLine();
                                    itemCarga.atualizarCargaPorPercentual(percentualCarga);
                                    System.out.println("Carga atual: " + itemCarga.consultarCarga() + "%");
                                } catch (InputMismatchException e) {
                                    System.out.println("Erro: digite um número válido!");
                                    scan.nextLine();
                                } catch (IllegalArgumentException | IllegalStateException e) {
                                    System.out.println("Erro: " + e.getMessage());
                                }
                                break;
                            case 0:
                                break;
                            default:
                                System.out.println("Opção inválida!");
                        }
                    } while (opcaoBateria != 0);
                    break;
                case 10:
                    int matriculaProfessor;
                    try {
                        System.out.print("\nInforme a matrícula do usuário: ");
                        matriculaProfessor = scan.nextInt();
                        scan.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Erro: digite um número inteiro válido!");
                        scan.nextLine();
                        break;
                    }

                    Usuario usuarioDepartamento = centro.localizarUsuarios(matriculaProfessor);

                    if (usuarioDepartamento == null) {
                        System.out.println("Erro: usuário não localizado: " + matriculaProfessor);
                        break;
                    }

                    if (!(usuarioDepartamento instanceof Professor)) {
                        System.out.println("Erro: a operação não pode ser realizada, o cadastro pertence a um estudante.");
                        break;
                    }

                    Professor professorDepartamento = (Professor) usuarioDepartamento;
                    System.out.println("Departamento atual: " + professorDepartamento.getDepartamento());
                    System.out.print("Informe o novo departamento: ");
                    String novoDepartamento = scan.nextLine();

                    try {
                        professorDepartamento.atualizarDepartamento(novoDepartamento);
                        System.out.println("Departamento atualizado para: " + professorDepartamento.getDepartamento());
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                case 11:
                    int matriculaSituacao;
                    try {
                        System.out.print("\nInforme a matrícula do usuário: ");
                        matriculaSituacao = scan.nextInt();
                        scan.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Erro: digite um número inteiro válido!");
                        scan.nextLine();
                        break;
                    }

                    Usuario usuarioSituacao = centro.localizarUsuarios(matriculaSituacao);

                    if (usuarioSituacao == null) {
                        System.out.println("Erro: usuário não localizado: " + matriculaSituacao);
                        break;
                    }

                    System.out.println("Situação atual: " + usuarioSituacao.getSituacao());
                    usuarioSituacao.alterarStatus();
                    System.out.println("Nova situação: " + usuarioSituacao.getSituacao());
                    System.out.println("Data da alteração: " + usuarioSituacao.getDataUltimaAtualizacao());
                    break;
                case 12:
                    int acaoPrazo;
                    int tipoPrazo;

                    try {
                        System.out.println("\n--- Prazos de empréstimo ---");
                        System.out.println("1 - Consultar prazo");
                        System.out.println("2 - Alterar prazo");
                        System.out.print("Escolha uma opção: ");
                        acaoPrazo = scan.nextInt();
                        scan.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Erro: digite um número inteiro válido!");
                        scan.nextLine();
                        break;
                    }

                    if (acaoPrazo != 1 && acaoPrazo != 2) {
                        System.out.println("Erro: opção inválida!");
                        break;
                    }

                    try {
                        System.out.println("\n1 - Notebook");
                        System.out.println("2 - Projetor");
                        System.out.println("3 - Câmera digital");
                        System.out.print("Selecione o tipo de equipamento: ");
                        tipoPrazo = scan.nextInt();
                        scan.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Erro: digite um número inteiro válido!");
                        scan.nextLine();
                        break;
                    }

                    if (tipoPrazo < 1 || tipoPrazo > 3) {
                        System.out.println("Erro: tipo de equipamento inválido!");
                        break;
                    }

                    if (acaoPrazo == 2) {
                        int novoPrazo;
                        try {
                            System.out.print("Informe o novo prazo (dias corridos): ");
                            novoPrazo = scan.nextInt();
                            scan.nextLine();
                        } catch (InputMismatchException e) {
                            System.out.println("Erro: digite um número inteiro válido!");
                            scan.nextLine();
                            break;
                        }

                        try {
                            if (tipoPrazo == 1) {
                                Notebook.alterarPrazoEmprestimo(novoPrazo);
                            } else if (tipoPrazo == 2) {
                                Projetor.alterarPrazoEmprestimo(novoPrazo);
                            } else {
                                CameraDigital.alterarPrazoEmprestimo(novoPrazo);
                            }
                            System.out.println("Prazo alterado com sucesso!");
                        } catch (IllegalArgumentException e) {
                            System.out.println("Erro: " + e.getMessage());
                            break;
                        }
                    }

                    int prazoAtual;
                    if (tipoPrazo == 1) {
                        prazoAtual = Notebook.consultarPrazoPadrao();
                    } else if (tipoPrazo == 2) {
                        prazoAtual = Projetor.consultarPrazoPadrao();
                    } else {
                        prazoAtual = CameraDigital.consultarPrazoPadrao();
                    }
                    System.out.println("Prazo atual: " + prazoAtual + " dia(s) corridos");
                    break;
                case 13:
                    int tipoUsuario;
                    int opcaoLimite;

                    System.out.println("Limites de empréstimo");
                    System.out.println("1 - Estudante");
                    System.out.println("2 - Professor");
                    System.out.print("Selecione o tipo de usuário: ");
                    try {
                        tipoUsuario = scan.nextInt();
                        scan.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("digite a opcao correta!");
                        scan.nextLine();
                        break;
                    }

                    if (tipoUsuario != 1 && tipoUsuario != 2) {
                        System.out.println("tipo de usuário inválido!");
                        break;
                    }

                    System.out.println("1 - Consultar limite");
                    System.out.println("2 - Alterar limite");
                    System.out.print("Escolha uma opção: ");
                    try {
                        opcaoLimite = scan.nextInt();
                        scan.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("digite uma das opcoes!");
                        scan.nextLine();
                        break;
                    }

                    if (opcaoLimite == 1) {
                        if (tipoUsuario == 1) {
                            System.out.println("Limite atual dos estudantes: " + Estudante.consultarLimite());
                        } else {
                            System.out.println("Limite atual dos professores: " + Professor.consultarLimite());
                        }
                    } else if (opcaoLimite == 2) {
                        int novoLimite;

                        System.out.print("Informe o novo limite: ");
                        try {
                            novoLimite = scan.nextInt();
                            scan.nextLine();
                        } catch (InputMismatchException e) {
                            System.out.println("digite uma das opcoes!");
                            scan.nextLine();
                            break;
                        }

                        try {
                            if (tipoUsuario == 1) {
                                Estudante.alterarLimiteEmprestimos(novoLimite);
                            } else {
                                Professor.alterarLimiteEmprestimos(novoLimite);
                            }
                            System.out.println("Limite alterado com sucesso!");
                        } catch (IllegalArgumentException e) {
                            System.out.println("nao foi possivel" + e.getMessage());
                        }
                    } else {
                        System.out.println(" opção inválida!");
                    }

                    break;
                case 14:
                    System.out.print("Informe o código do equipamento: ");
                    String codigoConsulta = scan.nextLine();

                    Equipamentos equipamento = centro.localizarEquipamentos(codigoConsulta);

                    if (equipamento == null) {
                        System.out.println("equipamento nao localizado: " + codigoConsulta);
                    } else {
                        System.out.println("Dados do equipamento");
                        System.out.println("Codigo de patrimonio: " + equipamento.getCodigoPatrimonio());
                        System.out.println("Nome: " + equipamento.getNome());
                        System.out.println("Marca: " + equipamento.getMarca());
                        System.out.println("Modelo: " + equipamento.getModelo());
                        System.out.println("Situacao: " + equipamento.getSituacao());
                    }
                    break;
                case 15:
                    int matriculaConsulta;
                    System.out.print("por favor informe a matricula do usuario: ");
                    try {
                        matriculaConsulta = scan.nextInt();
                        scan.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println(" digite a matricula valida!");
                        scan.nextLine();
                        break;
                    }

                    Usuario usuario = centro.localizarUsuarios(matriculaConsulta);

                    if (usuario == null) {
                        System.out.println("usuário não localizado: " + matriculaConsulta);
                    } else {
                        System.out.println("Dados do usuário ");
                        usuario.exibirDados();
                        System.out.println("Empréstimos em aberto: " + centro.consultarEmprestimosEmAberto(matriculaConsulta));
                    }

                    break;
                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    public static void exibirMenu() {
        System.out.println();
        System.out.println("\n========== CENTRO DE RECURSOS ==========");
        System.out.println(" 1  - Cadastrar usuário");
        System.out.println(" 2  - Cadastrar equipamento");
        System.out.println(" 3  - Cadastrar bateria portátil");
        System.out.println(" 4  - Registrar empréstimo");
        System.out.println(" 5  - Registrar devolução");
        System.out.println(" 6  - Enviar equipamento para manutenção");
        System.out.println(" 7  - Encerrar manutenção");
        System.out.println(" 8  - Consultar empréstimos");
        System.out.println(" 9  - Operações de bateria");
        System.out.println(" 10 - Atualizar departamento de professor");
        System.out.println(" 11 - Ativar/inativar usuário");
        System.out.println(" 12 - Prazos de empréstimo");
        System.out.println(" 13 - Limites de empréstimo");
        System.out.println(" 14 - Consultar equipamento");
        System.out.println(" 15 - Consultar usuário");
        System.out.println(" 0  - Sair");
        System.out.println("========================================");
        System.out.print("Escolha uma opção: ");
    }
}
