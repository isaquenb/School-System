// package service;
import java.util.ArrayList;

// [NOVO - CAMADA SERVICE] Contém todas as regras de negócio, validações e integração com o Repository
public class EduConnectService {
    private EduConnectRepository repository;

    public EduConnectService(EduConnectRepository repository) {
        this.repository = repository;
    }

    public boolean cadastrarAluno(String nome, String login, String senha, String matricula, String curso) {
        if (repository.buscarAlunoPorMatricula(matricula) != null) {
            System.out.println("[ERRO] Já existe um aluno com a matrícula: " + matricula);
            return false;
        }
        Aluno novoAluno = new Aluno(nome, login, senha, matricula, curso);
        repository.salvarAluno(novoAluno);
        System.out.println("[SUCESSO] Aluno '" + novoAluno.getNome() + "' cadastrado!");
        return true;
    }

    public boolean cadastrarProfessor(String nome, String login, String senha, String especialidade, String registro) {
        if (repository.buscarProfessorPorRegistro(registro) != null) {
            System.out.println("[ERRO] Já existe um professor com o registro: " + registro);
            return false;
        }
        Professor novoProf = new Professor(nome, login, senha, especialidade, registro);
        repository.salvarProfessor(novoProf);
        System.out.println("[SUCESSO] Professor '" + novoProf.getNome() + "' cadastrado!");
        return true;
    }

    public boolean cadastrarCurso(String nome, String codigo, int cargaHoraria, int tipoModalidade, String detalheModalidade) {
        if (repository.buscarCursoPorCodigo(codigo) != null) {
            System.out.println("[ERRO] Já existe um curso com o código: " + codigo);
            return false;
        }
        Curso novoCurso;
        if (tipoModalidade == 1) {
            novoCurso = new CursoPresencial(nome, codigo, cargaHoraria, detalheModalidade);
        } else {
            novoCurso = new CursoEAD(nome, codigo, cargaHoraria, detalheModalidade);
        }
        repository.salvarCurso(novoCurso);
        System.out.println("[SUCESSO] Curso '" + novoCurso.getNome() + "' cadastrado!");
        return true;
    }

    public boolean criarTurma(String codigoTurma, String registroProf, String codigoCurso) {
        if (repository.buscarTurmaPorCodigo(codigoTurma) != null) {
            System.out.println("[ERRO] Já existe uma turma com o código: " + codigoTurma);
            return false;
        }
        Professor prof = repository.buscarProfessorPorRegistro(registroProf);
        Curso curso = repository.buscarCursoPorCodigo(codigoCurso);

        if (prof == null) {
            System.out.println("[ERRO] Professor não encontrado (Registro: " + registroProf + ").");
            return false;
        }
        if (curso == null) {
            System.out.println("[ERRO] Curso não encontrado (Código: " + codigoCurso + ").");
            return false;
        }

        Turma novaTurma = new Turma(codigoTurma, prof, curso);
        repository.salvarTurma(novaTurma);
        System.out.println("[SUCESSO] Turma '" + codigoTurma + "' criada!");
        return true;
    }

    public boolean matricularAlunoNaTurma(String codigoTurma, String matriculaAluno) {
        Turma turma = repository.buscarTurmaPorCodigo(codigoTurma);
        Aluno aluno = repository.buscarAlunoPorMatricula(matriculaAluno);

        if (turma == null) {
            System.out.println("[ERRO] Turma '" + codigoTurma + "' não encontrada.");
            return false;
        }
        if (aluno == null) {
            System.out.println("[ERRO] Aluno com matrícula '" + matriculaAluno + "' não encontrado.");
            return false;
        }
        turma.adicionarAluno(aluno);
        return true;
    }

    public boolean registrarNota(String codigoTurma, String matriculaAluno, String descricaoAvaliacao, double nota) {
        Turma turma = repository.buscarTurmaPorCodigo(codigoTurma);
        Aluno aluno = repository.buscarAlunoPorMatricula(matriculaAluno);

        if (turma == null || aluno == null) {
            System.out.println("[ERRO] Turma ou Aluno não encontrado para lançamento de nota.");
            return false;
        }
        if (nota < 0.0 || nota > 10.0) {
            System.out.println("[ERRO] Nota " + nota + " inválida! Deve estar entre 0 e 10.");
            return false;
        }

        Avaliacao avaliacao = new Avaliacao(descricaoAvaliacao);
        avaliacao.atribuirNota(nota);
        turma.registrarAvaliacao(aluno, avaliacao);
        return true;
    }

    public void gerarRelatoriosGerais() {
        ArrayList<Relatorio> todos = new ArrayList<>();
        todos.addAll(repository.listarAlunos());
        todos.addAll(repository.listarProfessores());
        todos.addAll(repository.listarCursos());

        System.out.println("\n=== RELATÓRIO GERAL CONSOLIDADO EDUCONNECT (" + todos.size() + " entidades) ===");
        for (Relatorio item : todos) {
            item.gerarRelatorio();
        }

        System.out.println("\n=== RESUMO E BOLETINS DAS TURMAS ===");
        for (Turma t : repository.listarTurmas()) {
            t.mostrarResumo();
            t.exibirBoletim();
        }
    }

    // [NOVO - FASE FINAL] Bateria automatizada de testes de sucesso e falha para demonstração
    public void executarTestesSucessoEFalha() {
        System.out.println("\n=======================================================");
        System.out.println("  EXECUTANDO CENÁRIOS DE TESTE (SUCESSO E FALHA)");
        System.out.println("=======================================================");

        System.out.println("\n--- 1. Cenários de Sucesso ---");
        cadastrarAluno("Aluno X1", "user.x1", "senha123", "MAT-X1", "Curso X"); // [MODIFICADO]
        cadastrarAluno("Aluno X2", "user.x2", "senha456", "MAT-X2", "Curso X"); // [MODIFICADO]
        cadastrarProfessor("Professor X1", "prof.x1", "prof2026", "Disciplina X", "REG-X1"); // [MODIFICADO]
        cadastrarCurso("Curso EAD X", "CUR-EAD-X", 2000, 2, "Plataforma X"); // [MODIFICADO]
        cadastrarCurso("Curso Presencial X", "CUR-PRES-X", 3200, 1, "Sala X"); // [MODIFICADO]
        criarTurma("TURMA-X1", "REG-X1", "CUR-EAD-X"); // [MODIFICADO]
        matricularAlunoNaTurma("TURMA-X1", "MAT-X1"); // [MODIFICADO]
        matricularAlunoNaTurma("TURMA-X1", "MAT-X2"); // [MODIFICADO]
        registrarNota("TURMA-X1", "MAT-X1", "Avaliação X1", 9.5); // [MODIFICADO]
        registrarNota("TURMA-X1", "MAT-X2", "Avaliação X2", 8.8); // [MODIFICADO]

        System.out.println("\n--- 2. Cenários de Falha (Validações e Bloqueios) ---");
        cadastrarAluno("Aluno X Duplicado", "dup.x", "123", "MAT-X1", "Curso X"); // [MODIFICADO] Falha: matrícula duplicada
        criarTurma("TURMA-ERRADA", "REG-X999", "CUR-EAD-X");                       // [MODIFICADO] Falha: professor inexistente
        matricularAlunoNaTurma("TURMA-X1", "MAT-X999");                             // [MODIFICADO] Falha: aluno inexistente
        registrarNota("TURMA-X1", "MAT-X1", "Avaliação X3", 14.0);                  // [MODIFICADO] Falha: nota > 10
        registrarNota("TURMA-X1", "MAT-X1", "Avaliação X3", -3.0);                  // [MODIFICADO] Falha: nota < 0

        System.out.println("\n--- 3. Teste de Autenticação (Interface Autenticavel) ---");
        Aluno a = repository.buscarAlunoPorMatricula("MAT-X1"); // [MODIFICADO]
        if (a != null) {
            a.autenticar("user.x1", "senha_errada"); // [MODIFICADO] Falha
            a.autenticar("user.x1", "senha123");     // [MODIFICADO] Sucesso
        }
    }
}
