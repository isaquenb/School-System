// package repository;
import java.util.ArrayList;

// [NOVO - CAMADA REPOSITORY] Responsável apenas por armazenar e buscar dados em memória
public class EduConnectRepository {
    private ArrayList<Aluno> alunos = new ArrayList<>();
    private ArrayList<Professor> professores = new ArrayList<>();
    private ArrayList<Curso> cursos = new ArrayList<>();
    private ArrayList<Turma> turmas = new ArrayList<>();

    public void salvarAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    public void salvarProfessor(Professor professor) {
        professores.add(professor);
    }

    public void salvarCurso(Curso curso) {
        cursos.add(curso);
    }

    public void salvarTurma(Turma turma) {
        turmas.add(turma);
    }

    public Aluno buscarAlunoPorMatricula(String matricula) {
        for (Aluno a : alunos) {
            if (a.getMatricula().equalsIgnoreCase(matricula)) {
                return a;
            }
        }
        return null;
    }

    public Professor buscarProfessorPorRegistro(String registro) {
        for (Professor p : professores) {
            if (p.getRegistro().equalsIgnoreCase(registro)) {
                return p;
            }
        }
        return null;
    }

    public Curso buscarCursoPorCodigo(String codigo) {
        for (Curso c : cursos) {
            if (c.getCodigo().equalsIgnoreCase(codigo)) {
                return c;
            }
        }
        return null;
    }

    public Turma buscarTurmaPorCodigo(String codigo) {
        for (Turma t : turmas) {
            if (t.getCodigo().equalsIgnoreCase(codigo)) {
                return t;
            }
        }
        return null;
    }

    public ArrayList<Aluno> listarAlunos() { return alunos; }
    public ArrayList<Professor> listarProfessores() { return professores; }
    public ArrayList<Curso> listarCursos() { return cursos; }
    public ArrayList<Turma> listarTurmas() { return turmas; }
}