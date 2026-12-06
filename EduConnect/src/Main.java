// package app;

public class Main {
    public static void main(String[] args) {
        // Instancia as camadas respeitando a separação de responsabilidades
        EduConnectRepository repository = new EduConnectRepository();
        EduConnectService service = new EduConnectService(repository);
        MenuUI menu = new MenuUI(service);

        // Inicia o sistema interativo diretamente no menu
        menu.iniciar();
    }
}