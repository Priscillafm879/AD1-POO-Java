public class Residencia {

    private Comodo[] comodos;
    private int totalComodos;

    public static final double TARIFA_KWH = 1.20;

    public Residencia(int capacidade) {
        comodos = new Comodo[capacidade];
        totalComodos = 0;
    }

    public boolean adicionarComodo(String nome) {
        if (totalComodos >= comodos.length) return false;
        if (buscarComodo(nome) != null) return false;

        comodos[totalComodos++] = new Comodo(nome, 10);
        return true;
    }

    public Comodo buscarComodo(String nome) {
        for (int i = 0; i < totalComodos; i++) {
            if (comodos[i].getNome().equalsIgnoreCase(nome)) {
                return comodos[i];
            }
        }
        return null;
    }

    public double calcularConsumoTotal() {
        double total = 0;
        for (int i = 0; i < totalComodos; i++) {
            total += comodos[i].calcularConsumoTotal();
        }
        return total;
    }

    public double calcularCustoTotal() {
        return calcularConsumoTotal() * TARIFA_KWH;
    }

    public Dispositivo[] listarDispositivosOrdenados() {
        Dispositivo[] lista = new Dispositivo[50];
        int qtd = 0;

        for (int i = 0; i < totalComodos; i++) {
            Comodo c = comodos[i];
            for (int j = 0; j < c.getTotalDispositivos(); j++) {
                lista[qtd++] = c.getDispositivos()[j];
            }
        }

        // Bubble Sort
        for (int i = 0; i < qtd - 1; i++) {
            for (int j = 0; j < qtd - 1 - i; j++) {
                if (lista[j].calcularConsumoDiario() < lista[j + 1].calcularConsumoDiario()) {
                    Dispositivo temp = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = temp;
                }
            }
        }
        return lista;
    }
    public Comodo[] getComodos() {
    return comodos;
}

public int getTotalComodos() {
    return totalComodos;
}

}
