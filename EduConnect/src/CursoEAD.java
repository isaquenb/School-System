// [NOVO - HERANÇA] Subclasse que herda atributos e métodos de Curso
public class CursoEAD extends Curso {
    private String plataformaVirtual;

    public CursoEAD(String nome, String codigo, int cargaHoraria, String plataformaVirtual) {
        super(nome, codigo, cargaHoraria); // Chama o construtor da superclasse Curso
        if (plataformaVirtual == null || plataformaVirtual.trim().isEmpty()) {
            this.plataformaVirtual = "Ambiente Virtual Padrão";
        } else {
            this.plataformaVirtual = plataformaVirtual;
        }
    }

    public String getPlataformaVirtual() {
        return this.plataformaVirtual;
    }

    // [NOVO - POLIMORFISMO] Sobrescreve o método da classe mãe exibindo a plataforma virtual
    @Override
    public void detalharCurso() {
        System.out.println("Curso EAD: " + getNome() + " (" + getCodigo() + ") | Carga Horária: " + getCargaHoraria() + "h | Plataforma: " + this.plataformaVirtual);
    }
}