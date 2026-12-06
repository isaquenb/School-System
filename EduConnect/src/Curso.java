// [MODIFICADO] Implementa Relatorio (CursoPresencial e CursoEAD herdam automaticamente)
public class Curso implements Relatorio {
    private String nome;
    private String codigo;
    private int cargaHoraria;

    public Curso(String nome, String codigo, int cargaHoraria) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Aviso: Nome do curso inválido!");
            this.nome = "Curso sem nome";
        } else {
            this.nome = nome;
        }
        if (codigo == null || codigo.trim().isEmpty()) {
            this.codigo = "COD-000";
        } else {
            this.codigo = codigo;
        }
        if (cargaHoraria <= 0) {
            System.out.println("Aviso: Carga horária deve ser maior que zero! Ajustada para 40h.");
            this.cargaHoraria = 40;
        } else {
            this.cargaHoraria = cargaHoraria;
        }
    }

    public String getNome() {
        return this.nome;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public int getCargaHoraria() {
        return this.cargaHoraria;
    }

    public void exibirDados() {
        System.out.println("Curso: " + this.nome + " | Código: " + this.codigo + " | Carga Horária: " + this.cargaHoraria + "h");
    }

    public void detalharCurso() {
        this.exibirDados();
    }

    // [NOVO - POLIMORFISMO] Gera o relatório usando detalharCurso() (respeita Presencial e EAD)
    @Override
    public void gerarRelatorio() {
        System.out.print("[RELATÓRIO CURSO] ");
        this.detalharCurso();
    }
}