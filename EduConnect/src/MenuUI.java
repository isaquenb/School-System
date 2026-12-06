// package ui;
import java.util.Scanner;

public class MenuUI {
    private EduConnectService service;
    private Scanner scanner;

    public MenuUI(EduConnectService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n==========================================");
            System.out.println("   EDUCONNECT - SISTEMA EDUCACIONAL SGE   ");
            System.out.println("==========================================");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Cadastrar Professor");
            System.out.println("3 - Cadastrar Curso (Presencial / EAD)");
            System.out.println("4 - Criar Turma");
            System.out.println("5 - Matricular Aluno em Turma");
            System.out.println("6 - Registrar Avaliação / Nota");
            System.out.println("7 - Gerar Relatórios Gerais");
            System.out.println("8 - Executar Bateria de Testes (Sucesso/Falha)");
            System.out.println("9 - Ajuda (Como usar o sistema)"); // [NOVO] Exibe a 9ª opção no menu
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            // [MODIFICADO] Leitura segura para evitar NoSuchElementException na aba I/O
            if (!scanner.hasNextLine()) {
                System.out.println("\n[Aviso] Fim da entrada na aba I/O. Encerrando sistema.");
                break;
            }

            String entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) {
                continue;
            }

            try {
                opcao = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida! Digite um número entre 0 e 9.");
                continue;
            }
            System.out.println(opcao);

            switch (opcao) {
                case 1:
                    System.out.print("Nome do Aluno: ");
                    String nomeAluno = scanner.nextLine();
                    System.out.print("Login: ");
                    String loginAluno = scanner.nextLine();
                    System.out.print("Senha: ");
                    String senhaAluno = scanner.nextLine();
                    System.out.print("Matrícula: ");
                    String matricula = scanner.nextLine();
                    System.out.print("Curso: ");
                    String cursoAluno = scanner.nextLine();
                    service.cadastrarAluno(nomeAluno, loginAluno, senhaAluno, matricula, cursoAluno);
                    break;

                case 2:
                    System.out.print("Nome do Professor: ");
                    String nomeProf = scanner.nextLine();
                    System.out.print("Login: ");
                    String loginProf = scanner.nextLine();
                    System.out.print("Senha: ");
                    String senhaProf = scanner.nextLine();
                    System.out.print("Especialidade: ");
                    String esp = scanner.nextLine();
                    System.out.print("Registro: ");
                    String reg = scanner.nextLine();
                    service.cadastrarProfessor(nomeProf, loginProf, senhaProf, esp, reg);
                    break;

                case 3:
                    System.out.print("Nome do Curso: ");
                    String nomeCurso = scanner.nextLine();
                    System.out.print("Código do Curso: ");
                    String codCurso = scanner.nextLine();
                    System.out.print("Carga Horária (horas): ");
                    int ch = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Modalidade (1 - Presencial | 2 - EAD): ");
                    int mod = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print(mod == 1 ? "Sala de Aula: " : "Plataforma Virtual: ");
                    String detalhe = scanner.nextLine();
                    service.cadastrarCurso(nomeCurso, codCurso, ch, mod, detalhe);
                    break;

                case 4:
                    System.out.print("Código da Nova Turma: ");
                    String codTurma = scanner.nextLine();
                    System.out.print("Registro do Professor: ");
                    String regProfTurma = scanner.nextLine();
                    System.out.print("Código do Curso: ");
                    String codCursoTurma = scanner.nextLine();
                    service.criarTurma(codTurma, regProfTurma, codCursoTurma);
                    break;

                case 5:
                    System.out.print("Código da Turma: ");
                    String tCod = scanner.nextLine();
                    System.out.print("Matrícula do Aluno: ");
                    String aMat = scanner.nextLine();
                    service.matricularAlunoNaTurma(tCod, aMat);
                    break;

                case 6:
                    System.out.print("Código da Turma: ");
                    String turmaNota = scanner.nextLine();
                    System.out.print("Matrícula do Aluno: ");
                    String alunoNota = scanner.nextLine();
                    System.out.print("Descrição da Avaliação: ");
                    String descAv = scanner.nextLine();
                    System.out.print("Nota (0 a 10): ");
                    double valorNota = Double.parseDouble(scanner.nextLine().trim());
                    service.registrarNota(turmaNota, alunoNota, descAv, valorNota);
                    break;

                case 7:
                    service.gerarRelatoriosGerais();
                    break;

                case 8:
                    service.executarTestesSucessoEFalha();
                    break;

                case 9: // [NOVO] Chama o método que imprime o guia de uso do sistema
                    exibirAjuda();
                    break;

                case 0:
                    System.out.println("Encerrando EduConnect SGE. Até logo!");
                    break;

                default: // [MODIFICADO] Atualiza o intervalo válido para 0 a 9
                    System.out.println("Opção inválida! Escolha entre 0 e 9.");
            }
        }
        scanner.close();
    }

    // [NOVO] Método dedicado para explicar passo a passo como operar o sistema
    private void exibirAjuda() {
        System.out.println("\n=======================================================");
        System.out.println("        CENTRAL DE AJUDA - EDUCONNECT SGE v1.0         ");
        System.out.println("=======================================================");
        System.out.println("1. ORDEM RECOMENDADA PARA CADASTRO MANUAL:");
        System.out.println("   - Passo 1 (Opções 1, 2 e 3): Cadastre primeiro os Alunos,");
        System.out.println("     Professores e Cursos. Guarde bem a Matrícula, o Registro");
        System.out.println("     e o Código do Curso.");
        System.out.println("   - Passo 2 (Opção 4): Crie uma Turma informando o Registro");
        System.out.println("     de um professor e o Código de um curso já cadastrados.");
        System.out.println("   - Passo 3 (Opção 5): Matricule os alunos na turma usando");
        System.out.println("     o Código da Turma e a Matrícula do Aluno.");
        System.out.println("   - Passo 4 (Opção 6): Lance as avaliações e notas (apenas");
        System.out.println("     valores entre 0.0 e 10.0 são aceitos pelo sistema).");
        System.out.println("   - Passo 5 (Opção 7): Gere o Relatório Geral para visualizar");
        System.out.println("     todos os cadastros, resumos de turmas e boletins.");
        System.out.println("\n2. TESTE RÁPIDO AUTOMÁTICO:");
        System.out.println("   - Use a Opção 8 para preencher o sistema automaticamente");
        System.out.println("     e validar cenários de sucesso, bloqueios e login.");
        System.out.println("\n3. DICA PARA O ONECOMPILER WEB (ABA I/O):");
        System.out.println("   - Digite todas as respostas na aba 'I/O' antes de clicar");
        System.out.println("     em 'Run', uma por linha, e finalize sempre com '0'.");
        System.out.println("=======================================================");
    }
}