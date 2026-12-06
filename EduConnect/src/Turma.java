// package model;
import java.util.ArrayList;
import java.util.HashMap;

public class Turma {
    private String codigo;
    private Professor professor;
    private Curso curso;
    private ArrayList<Aluno> listaAlunos;
    private HashMap<Aluno, ArrayList<Avaliacao>> avaliacoesAlunos;

    public Turma(String codigo, Professor professor, Curso curso) {
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
        this.listaAlunos = new ArrayList<>();
        this.avaliacoesAlunos = new HashMap<>();
    }

    // [NOVO] Getters necessários para consulta na camada Service
    public String getCodigo() {
        return this.codigo;
    }

    public ArrayList<Aluno> getListaAlunos() {
        return this.listaAlunos;
    }

    public void adicionarAluno(Aluno aluno) {
        if (aluno != null && !this.listaAlunos.contains(aluno)) {
            this.listaAlunos.add(aluno);
            this.avaliacoesAlunos.put(aluno, new ArrayList<>());
            System.out.println("Aluno " + aluno.getNome() + " adicionado à turma " + this.codigo + ".");
        } else {
            System.out.println("Aviso: Aluno inválido ou já matriculado nesta turma.");
        }
    }

    public void removerAluno(Aluno aluno) {
        if (this.listaAlunos.remove(aluno)) {
            this.avaliacoesAlunos.remove(aluno);
            System.out.println("Aluno " + aluno.getNome() + " removido da turma " + this.codigo + ".");
        } else {
            System.out.println("Aviso: Aluno não encontrado na turma " + this.codigo + ".");
        }
    }

    public void registrarAvaliacao(Aluno aluno, Avaliacao avaliacao) {
        if (this.listaAlunos.contains(aluno) && avaliacao != null) {
            this.avaliacoesAlunos.get(aluno).add(avaliacao);
            System.out.println("Avaliação '" + avaliacao.getDescricao() + "' (Nota: " + avaliacao.getNota() + ") registrada para " + aluno.getNome() + ".");
        } else {
            System.out.println("Aviso: Não foi possível registrar avaliação (aluno não matriculado ou avaliação inválida).");
        }
    }

    public void exibirBoletim() {
        System.out.println("\n=== BOLETIM DA TURMA: " + this.codigo + " ===");
        for (Aluno aluno : this.listaAlunos) {
            System.out.println("Aluno: " + aluno.getNome());
            ArrayList<Avaliacao> notas = this.avaliacoesAlunos.get(aluno);
            if (notas.isEmpty()) {
                System.out.println("  - Nenhuma avaliação registrada.");
            } else {
                for (Avaliacao av : notas) {
                    System.out.println("  - " + av.getDescricao() + ": " + av.getNota());
                }
            }
        }
    }

    public void mostrarResumo() {
        System.out.println("\n=== RESUMO DA TURMA: " + this.codigo + " ===");
        System.out.println("Curso: " + this.curso.getNome() + " (" + this.curso.getCodigo() + ")");
        System.out.println("Professor: " + this.professor.getNome() + " | Especialidade: " + this.professor.getEspecialidade());
        System.out.println("Quantidade de alunos matriculados: " + this.listaAlunos.size());
    }
}