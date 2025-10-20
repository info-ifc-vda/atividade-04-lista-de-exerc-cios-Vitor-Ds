package Exemplo1;
public class MainTempo {
    public static void main(String[] args) {
        // Criando objetos Tempo com diferentes construtores
        Tempo t1 = new Tempo(); // 00:00:00
        Tempo t2 = new Tempo(10); // 10:00:00
        Tempo t3 = new Tempo(10, 30); // 10:30:00
        Tempo t4 = new Tempo(10, 30, 45); // 10:30:45
        Tempo t5 = new Tempo(25, 30, 45); // Inválido, deve ser 00:00:00

        // Imprimindo os tempos criados
        System.out.println("t1: " + t1);
        System.out.println("t2: " + t2);
        System.out.println("t3: " + t3);
        System.out.println("t4: " + t4);
        System.out.println("t5 (inválido): " + t5);

        // Testando alteração de valores
        boolean alterouHora = t4.setHora(12);
        boolean alterouMinuto = t4.setMinuto(15);
        boolean alterouSegundo = t4.setSegundo(30);
        System.out.println("Alteração de hora em t4: " + (alterouHora ? "Sucesso" : "Falhou"));
        System.out.println("Alteração de minuto em t4: " + (alterouMinuto ? "Sucesso" : "Falhou"));
        System.out.println("Alteração de segundo em t4: " + (alterouSegundo ? "Sucesso" : "Falhou"));
        System.out.println("t4 após alterações: " + t4);

        // Testando conversão para segundos
        System.out.println("t4 em segundos: " + t4.getTempoEmSegundos());

        // Testando diferença entre tempos
        long diferenca = t4.diferenca(t3);
        System.out.println("Diferença t4 - t3: " + diferenca + " segundos");

        // Teste com valores inválidos nos setters
        Tempo t6 = new Tempo(5, 5, 5);
        System.out.println("t6 antes: " + t6);
        t6.setHora(25); // Deve falhar
        t6.setMinuto(60); // Deve falhar
        t6.setSegundo(61); // Deve falhar
        System.out.println("t6 após tentativas inválidas: " + t6);
    }
}
