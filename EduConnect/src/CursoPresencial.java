// [NOVO - HERANÇA] Subclasse que herda atributos e métodos de Curso
public class CursoPresencial extends Curso {
    private String salaDeAula;

    public CursoPresencial(String nome, String codigo, int cargaHoraria, String salaDeAula) {
        super(nome, codigo, cargaHoraria); // Chama o construtor da superclasse Curso
        if (salaDeAula == null || salaDeAula.trim().isEmpty()) {
            this.salaDeAula = "Sala a definir";
        } else {
            this.salaDeAula = salaDeAula;
        }
    }

    public String getSalaDeAula() {
        return this.salaDeAula;
    }

    // [NOVO - POLIMORFISMO] Sobrescreve o método da classe mãe exibindo a sala de aula
    @Override
    public void detalharCurso() {
        System.out.println("Curso Presencial: " + getNome() + " (" + getCodigo() + ") | Carga Horária: " + getCargaHoraria() + "h | Sala: " + this.salaDeAula);
    }
}