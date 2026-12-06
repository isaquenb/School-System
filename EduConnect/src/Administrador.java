// [NOVO - HERANÇA E INTERFACE] Herda atributos de Usuario e implementa o contrato Autenticavel
public class Administrador extends Usuario implements Autenticavel {
    private String setor;

    public Administrador(String nome, String login, String senha, String setor) {
        super(nome, login, senha); // Envia os atributos comuns para o construtor de Usuario
        this.setor = (setor == null || setor.trim().isEmpty()) ? "Administração Geral" : setor;
    }

    public String getSetor() {
        return this.setor;
    }

    // [NOVO] Regra de autenticação específica do perfil Administrador
    @Override
    public boolean autenticar(String login, String senha) {
        boolean acessoLiberado = this.login.equals(login) && this.senha.equals(senha);
        if (acessoLiberado) {
            System.out.println("[ADMIN] Acesso total liberado para " + this.nome + " (Setor: " + this.setor + ").");
        } else {
            System.out.println("[ADMIN] Falha na autenticação para o login: " + login);
        }
        return acessoLiberado;
    }

    @Override
    public void exibirDados() {
        System.out.println("Administrador: " + this.nome + " | Setor: " + this.setor + " | Login: " + this.login);
    }
}