
import java.util.Scanner;

public class Menu {

    private Scanner scanner;
    private Residencia residencia;

    public Menu(Residencia residencia) {
        this.residencia = residencia;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {

        int opcao;

        do {

            exibirMenu();

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1: cadastrarComodo(); break;
                    case 2: cadastrarDispositivo(); break;
                    case 3: ligarDispositivo(); break;
                    case 4: desligarDispositivo(); break;
                    case 5: registrarUso(); break;
                    case 6: exibirResumo(); break;
                    case 7: listarMaioresConsumidores(); break;
                    case 0:
                        System.out.println("Encerrando sistema...");
                        scanner.close();
                        break;
                    default:
                        System.out.println("Opção inválida.");
}


            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite apenas números.");
                opcao = -1;
            }

        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println("\n=== Sistema de Monitoramento de Energia Residencial ===");
        System.out.println("1 - Cadastrar cômodo");
        System.out.println("2 - Cadastrar dispositivo em um cômodo");
        System.out.println("3 - Ligar dispositivo");
        System.out.println("4 - Desligar dispositivo");
        System.out.println("5 - Registrar tempo de uso");
        System.out.println("6 - Exibir resumo do dia");
        System.out.println("7 - Listar maiores consumidores");
        System.out.println("0 - Encerrar");
        System.out.print("Opção: ");
    }

    private void cadastrarComodo() {

        System.out.print("Nome do cômodo: ");
        String nome = scanner.nextLine().trim();

        if (residencia.adicionarComodo(nome)) {
            System.out.println("Cômodo '" + nome + "' cadastrado com sucesso.");
        } else {
            System.out.println("Erro: cômodo já existe ou limite atingido.");
        }
    }

    private void cadastrarDispositivo() {

        System.out.print("Nome do cômodo: ");
        String nomeComodo = scanner.nextLine().trim();

        Comodo comodo = residencia.buscarComodo(nomeComodo);

        if (comodo == null) {
            System.out.println("Cômodo não encontrado.");
            return;
        }

        System.out.print("Nome do dispositivo: ");
        String nomeDispositivo = scanner.nextLine().trim();

        System.out.print("Consumo por hora (kWh): ");

        try {
            double consumo = Double.parseDouble(
                    scanner.nextLine().replace(",", "."));

            Dispositivo d = new Dispositivo(nomeDispositivo, consumo);

            if (comodo.adicionarDispositivo(d)) {
                System.out.println("Dispositivo cadastrado no cômodo \"" + nomeComodo + "\".");
            } else {
                System.out.println("Erro: dispositivo já existe ou limite atingido.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Valor de consumo inválido.");
        }
    }

    private void ligarDispositivo() {
        Dispositivo d = buscarDispositivoMenu();
        if (d != null) {
            d.ligar();
            System.out.println("Dispositivo ligado com sucesso.");
        }
    }

    private void desligarDispositivo() {
        Dispositivo d = buscarDispositivoMenu();
        if (d != null) {
            d.desligar();
            System.out.println("Dispositivo desligado.");
        }
    }

    private void registrarUso() {

    Dispositivo d = buscarDispositivoMenu();
    if (d == null) return;

    System.out.print("Informe o tempo de uso (horas): ");

    try {
        double horas = Double.parseDouble(scanner.nextLine().replace(",", "."));

        if (horas <= 0) {
            System.out.println("Erro: tempo de uso deve ser maior que zero.");
            return;
        }

        if (!d.isLigado()) {
            System.out.println("Operação não realizada: dispositivo desligado.");
            return;
        }

        if (d.registrarUso(horas)) {
            System.out.println("Tempo de uso registrado com sucesso.");
        }

    } catch (NumberFormatException e) {
        System.out.println("Valor inválido.");
    }
}

    private Dispositivo buscarDispositivoMenu() {

        System.out.print("Informe o nome do cômodo: ");
        String nomeComodo = scanner.nextLine().trim();

        Comodo comodo = residencia.buscarComodo(nomeComodo);

        if (comodo == null) {
            System.out.println("Cômodo não encontrado.");
            return null;
        }

        System.out.print("Informe o nome do dispositivo: ");
        String nomeDispositivo = scanner.nextLine().trim();

        Dispositivo d = comodo.buscarDispositivo(nomeDispositivo);

        if (d == null) {
            System.out.println("Dispositivo não encontrado.");
            return null;
        }

        return d;
    }

    private void exibirResumo() {

        System.out.println("\n===== RESUMO DO DIA =====");

        Comodo[] comodos = residencia.getComodos();
        int totalComodos = residencia.getTotalComodos();

        for (int i = 0; i < totalComodos; i++) {

            Comodo c = comodos[i];
            System.out.println("\nCômodo: " + c.getNome());

            Dispositivo[] dispositivos = c.getDispositivos();
            int totalDisp = c.getTotalDispositivos();

            for (int j = 0; j < totalDisp; j++) {

                Dispositivo d = dispositivos[j];

                System.out.println("  Dispositivo: " + d.getNome());
                System.out.println("    Estado: " + (d.isLigado() ? "Ligado" : "Desligado"));
                System.out.println("    Horas usadas: " + d.getHorasUsoDia());
                System.out.println("    Consumo diário: " + d.calcularConsumoDiario() + " kWh");
            }

            System.out.println("  >> Consumo total do cômodo: "
                    + c.calcularConsumoTotal() + " kWh");
        }

        System.out.println("\nConsumo total da residência: "
                + residencia.calcularConsumoTotal() + " kWh");

        System.out.printf("Custo total do dia: R$ %.2f%n", residencia.calcularCustoTotal());
    }
    private void listarMaioresConsumidores() {
    System.out.println("\n===== MAIORES CONSUMIDORES =====");

    Dispositivo[] lista = residencia.listarDispositivosOrdenados();

    for (int i = 0; i < lista.length; i++) {
        if (lista[i] == null) {
            break;
        }
            
        System.out.println((i + 1) + " - "
            + lista[i].getNome()
            + " (" + lista[i].getComodo().getNome() + ")"
            + " | Consumo: "
            + lista[i].calcularConsumoDiario()
            + " kWh");
    }
}
    
}
