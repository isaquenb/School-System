// [MODIFICADO] Agora também implementa a interface Relatorio
public class Aluno extends Usuario implements Autenticavel, Relatorio {
    private String matricula;
    private String curso;

    public Aluno(String nome, String login, String senha, String matricula, String curso) {
        super(nome, login, senha);
        if (matricula == null || matricula.trim().isEmpty()) {
            System.out.println("Aviso: Matrícula inválida!");
            this.matricula = "000000";
        } else {
            this.matricula = matricula;
        }
        if (curso == null || curso.trim().isEmpty()) {
            this.curso = "Sem curso definido";
        } else {
            this.curso = curso;
        }
    }

    public Aluno(String nome, String matricula, String curso) {
        this(nome, matricula, "1234", matricula, curso);
    }

    public String getMatricula() {
        return this.matricula;
    }

    public String getCurso() {
        return this.curso;
    }

    @Override
    public boolean autenticar(String login, String senha) {
        boolean acessoLiberado = this.login.equals(login) && this.senha.equals(senha);
        if (acessoLiberado) {
            System.out.println("[ALUNO] Bem-vindo ao Portal do Aluno, " + this.nome + "!");
        } else {
            System.out.println("[ALUNO] Login ou senha incorretos para: " + login);
        }
        return acessoLiberado;
    }

    @Override
    public void exibirDados() {
        System.out.println("Aluno: " + this.nome + " | Matrícula: " + this.matricula + " | Curso: " + this.curso);
    }

    // [NOVO - POLIMORFISMO] Relatório personalizado com dados acadêmicos e de acesso do aluno
    @Override
    public void gerarRelatorio() {
        System.out.println("[RELATÓRIO ALUNO] Nome: " + this.nome + " | Matrícula: " + this.matricula + " | Curso: " + this.curso + " | Login: " + this.login);
    }
}