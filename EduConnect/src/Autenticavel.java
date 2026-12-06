// [NOVO - INTERFACE] Contrato que obriga as classes a implementarem a verificação de login e senha
public interface Autenticavel {
    boolean autenticar(String login, String senha);
}