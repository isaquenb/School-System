// [NOVO - CLASSE ABSTRATA] Generaliza os atributos comuns de todos os perfis do sistema
public abstract class Usuario {
    protected String nome;
    protected String login;
    protected String senha;

    public Usuario(String nome, String login, String senha) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Aviso: Nome inválido!");
            this.nome = "Não informado";
        } else {
            this.nome = nome;
        }
        this.login = (login == null || login.trim().isEmpty()) ? "sem_login" : login;
        this.senha = (senha == null || senha.trim().isEmpty()) ? "1234" : senha;
    }

    public String getNome() {
        return this.nome;
    }

    public String getLogin() {
        return this.login;
    }

    // Método abstrato: obriga cada subclasse a implementar sua própria exibição de dados
    public abstract void exibirDados();
}