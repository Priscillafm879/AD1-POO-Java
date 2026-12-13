public class Dispositivo {

    private String nome;
    private double consumoPorHora;
    private boolean ligado;
    private double horasUsoDia;
    private Comodo comodo;  

    
    public Dispositivo(String nome, double consumoPorHora) {
        this.nome = nome;
        this.consumoPorHora = consumoPorHora;
        this.ligado = false;
        this.horasUsoDia = 0;
        this.comodo = null;  
    }

    
    public String getNome() {
        return nome;
    }

    public boolean isLigado() {
        return ligado;
    }

    public double getHorasUsoDia() {
        return horasUsoDia;
    }

    public Comodo getComodo() {  
        return comodo;
    }

    public void setComodo(Comodo comodo) {  
        this.comodo = comodo;
    }

    
    public void ligar() {
        ligado = true;
    }

    public void desligar() {
        ligado = false;
    }

    public boolean registrarUso(double horas) {
        if (!ligado || horas <= 0) {
            return false;
        }
        horasUsoDia += horas;
        return true;
    }

    public double calcularConsumoDiario() {
        return horasUsoDia * consumoPorHora;
    }
}
