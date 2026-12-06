// [MODIFICADO] Agora também implementa a interface Relatorio
public class Professor extends Usuario implements Autenticavel, Relatorio {
    private String especialidade;
    private String registro;

    public Professor(String nome, String login, String senha, String especialidade, String registro) {
        super(nome, login, senha);
        if (especialidade == null || especialidade.trim().isEmpty()) {
            this.especialidade = "Geral";
        } else {
            this.especialidade = especialidade;
        }
        if (registro == null || registro.trim().isEmpty()) {
            System.out.println("Aviso: Registro do professor inválido!");
            this.registro = "REG-000";
        } else {
            this.registro = registro;
        }
    }

    public Professor(String nome, String especialidade, String registro) {
        this(nome, registro, "prof123", especialidade, registro);
    }

    public String getEspecialidade() {
        return this.especialidade;
    }

    public String getRegistro() {
        return this.registro;
    }

    @Override
    public boolean autenticar(String login, String senha) {
        boolean acessoLiberado = this.login.equals(login) && this.senha.equals(senha);
        if (acessoLiberado) {
            System.out.println("[PROFESSOR] Acesso ao Diário de Classe liberado para Prof. " + this.nome + ".");
        } else {
            System.out.println("[PROFESSOR] Credenciais inválidas para: " + login);
        }
        return acessoLiberado;
    }

    @Override
    public void exibirDados() {
        System.out.println("Professor: " + this.nome + " | Especialidade: " + this.especialidade + " | Registro: " + this.registro);
    }

    // [NOVO - POLIMORFISMO] Relatório personalizado com dados docentes do professor
    @Override
    public void gerarRelatorio() {
        System.out.println("[RELATÓRIO PROFESSOR] Docente: " + this.nome + " | Registro: " + this.registro + " | Especialidade: " + this.especialidade);
    }
}