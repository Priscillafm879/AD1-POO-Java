public class Comodo {

    private String nome;
    private Dispositivo[] dispositivos;
    private int totalDispositivos;

    public Comodo(String nome, int capacidade) {
        this.nome = nome;
        dispositivos = new Dispositivo[capacidade];
        totalDispositivos = 0;
    }

    public String getNome() {
        return nome;
    }

        public Dispositivo buscarDispositivo(String nome) {

        nome = nome.trim(); // remove espaços extras

        for (int i = 0; i < totalDispositivos; i++) {
            if (dispositivos[i].getNome().equalsIgnoreCase(nome)) {
            return dispositivos[i];
        }
    }
        return null;
}
   

    public boolean adicionarDispositivo(Dispositivo d) {
        if (totalDispositivos >= dispositivos.length) return false;
        if (buscarDispositivo(d.getNome()) != null) return false;
        d.setComodo(this);  
        dispositivos[totalDispositivos++] = d;
        return true;
    }

    public double calcularConsumoTotal() {
        double total = 0;
        for (int i = 0; i < totalDispositivos; i++) {
            total += dispositivos[i].calcularConsumoDiario();
        }
        return total;
    }

    public Dispositivo[] getDispositivos() {
        return dispositivos;
    }

    public int getTotalDispositivos() {
        return totalDispositivos;
    }
}
