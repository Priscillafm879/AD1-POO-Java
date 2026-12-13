public class Main {

    public static void main(String[] args) {

        // Cria a residência com capacidade de 10 cômodos
        Residencia residencia = new Residencia(10);

        // Inicia o menu do sistema
        Menu menu = new Menu(residencia);
        menu.iniciar();
    }
}

