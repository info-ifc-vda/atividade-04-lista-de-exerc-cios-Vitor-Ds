package Exemplo1;
public class Tempo {
    private int hora;
    private int minuto;
    private int segundo;

    // Construtor sem parâmetros: 00:00:00
    public Tempo() {
        this.hora = 0;
        this.minuto = 0;
        this.segundo = 0;
    }

    // Construtor com hora
    public Tempo(int hora) {
        if (hora >= 0 && hora <= 23) {
            this.hora = hora;
            this.minuto = 0;
            this.segundo = 0;
        } else {
            this.hora = 0;
            this.minuto = 0;
            this.segundo = 0;
        }
    }

    // Construtor com hora e minuto
    public Tempo(int hora, int minuto) {
        if (hora >= 0 && hora <= 23 && minuto >= 0 && minuto <= 59) {
            this.hora = hora;
            this.minuto = minuto;
            this.segundo = 0;
        } else {
            this.hora = 0;
            this.minuto = 0;
            this.segundo = 0;
        }
    }

    // Construtor com hora, minuto e segundo
    public Tempo(int hora, int minuto, int segundo) {
        if (hora >= 0 && hora <= 23 && minuto >= 0 && minuto <= 59 && segundo >= 0 && segundo <= 59) {
            this.hora = hora;
            this.minuto = minuto;
            this.segundo = segundo;
        } else {
            this.hora = 0;
            this.minuto = 0;
            this.segundo = 0;
        }
    }

    // Método toString
    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }

    // Método para alterar hora
    public boolean setHora(int hora) {
        if (hora >= 0 && hora <= 23) {
            this.hora = hora;
            return true;
        }
        return false;
    }

    // Método para alterar minuto
    public boolean setMinuto(int minuto) {
        if (minuto >= 0 && minuto <= 59) {
            this.minuto = minuto;
            return true;
        }
        return false;
    }

    // Método para alterar segundo
    public boolean setSegundo(int segundo) {
        if (segundo >= 0 && segundo <= 59) {
            this.segundo = segundo;
            return true;
        }
        return false;
    }

    // Método que retorna tempo em segundos
    public long getTempoEmSegundos() {
        return hora * 3600L + minuto * 60L + segundo;
    }

    // Método que retorna diferença em segundos com outro Tempo
    public long diferenca(Tempo outro) {
        return this.getTempoEmSegundos() - outro.getTempoEmSegundos();
    }

    // Main para testar a classe Tempo
    public static void main(String[] args) {
        Tempo t1 = new Tempo(); // 00:00:00
        Tempo t2 = new Tempo(10); // 10:00:00
        Tempo t3 = new Tempo(10, 30); // 10:30:00
        Tempo t4 = new Tempo(10, 30, 45); // 10:30:45
        Tempo t5 = new Tempo(25, 30, 45); // Inválido, deve ser 00:00:00

        System.out.println("t1: " + t1);
        System.out.println("t2: " + t2);
        System.out.println("t3: " + t3);
        System.out.println("t4: " + t4);
        System.out.println("t5 (inválido): " + t5);

        t4.setHora(12);
        t4.setMinuto(15);
        t4.setSegundo(30);
        System.out.println("t4 após alterações: " + t4);

        System.out.println("t4 em segundos: " + t4.getTempoEmSegundos());
        System.out.println("Diferença t4 - t3: " + t4.diferenca(t3) + " segundos");
    }
}
