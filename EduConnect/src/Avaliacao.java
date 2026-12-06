public class Avaliacao {
    private double nota;
    private String descricao;

    // Inicia a avaliação com descrição e nota zerada por segurança
    public Avaliacao(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            this.descricao = "Avaliação sem título";
        } else {
            this.descricao = descricao;
        }
        this.nota = 0.0;
    }

    // Única forma de alterar a nota, validando o intervalo de 0 a 10
    public void atribuirNota(double valor) {
        if (valor >= 0.0 && valor <= 10.0) {
            this.nota = valor;
        } else {
            System.out.println("Erro: Nota " + valor + " inválida para '" + this.descricao + "'. Use valores entre 0 e 10.");
        }
    }

    public double getNota() {
        return this.nota;
    }

    public String getDescricao() {
        return this.descricao;
    }
}