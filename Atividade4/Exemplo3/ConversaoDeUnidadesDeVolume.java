package Exemplo3;

public class ConversaoDeUnidadesDeVolume {
    // Constantes para as conversões (baseadas nas equivalências fornecidas)
    private static final double LITRO_PARA_CM3 = 1000.0;
    private static final double M3_PARA_LITRO = 1000.0;
    private static final double M3_PARA_PE3 = 35.32;
    private static final double GALAO_AMERICANO_PARA_POL3 = 231.0;
    private static final double GALAO_AMERICANO_PARA_LITRO = 3.785;

    // 1 litro = 1000 centímetros cúbicos
    public static double litroParaCentimetroCubico(double litro) {
        return litro * LITRO_PARA_CM3;
    }

    public static double centimetroCubicoParaLitro(double cm3) {
        return cm3 / LITRO_PARA_CM3;
    }

    // 1 metro cúbico = 1000 litros
    public static double metroCubicoParaLitro(double m3) {
        return m3 * M3_PARA_LITRO;
    }

    public static double litroParaMetroCubico(double litro) {
        return litro / M3_PARA_LITRO;
    }

    // 1 metro cúbico = 35.32 pés cúbicos
    public static double metroCubicoParaPeCubico(double m3) {
        return m3 * M3_PARA_PE3;
    }

    public static double peCubicoParaMetroCubico(double pe3) {
        return pe3 / M3_PARA_PE3;
    }

    // 1 galão americano = 231 polegadas cúbicas
    public static double galaoAmericanoParaPolegadaCubica(double galao) {
        return galao * GALAO_AMERICANO_PARA_POL3;
    }

    public static double polegadaCubicaParaGalaoAmericano(double pol3) {
        return pol3 / GALAO_AMERICANO_PARA_POL3;
    }

    // 1 galão americano = 3.785 litros
    public static double galaoAmericanoParaLitro(double galao) {
        return galao * GALAO_AMERICANO_PARA_LITRO;
    }

    public static double litroParaGalaoAmericano(double litro) {
        return litro / GALAO_AMERICANO_PARA_LITRO;
    }

    // Main para testar a classe ConversaoDeUnidadesDeVolume
    public static void main(String[] args) {
        // Exemplos de conversões
        double litro = 1.0;
        System.out.println(litro + " litro(s) = " + litroParaCentimetroCubico(litro) + " centímetros cúbicos");
        System.out.println(litro + " litro(s) = " + litroParaGalaoAmericano(litro) + " galão(ões) americano(s)");

        double m3 = 1.0;
        System.out.println(m3 + " metro(s) cúbico(s) = " + metroCubicoParaLitro(m3) + " litro(s)");
        System.out.println(m3 + " metro(s) cúbico(s) = " + metroCubicoParaPeCubico(m3) + " pé(s) cúbico(s)");

        double galao = 1.0;
        System.out.println(galao + " galão(ões) americano(s) = " + galaoAmericanoParaLitro(galao) + " litro(s)");
        System.out.println(galao + " galão(ões) americano(s) = " + galaoAmericanoParaPolegadaCubica(galao) + " polegada(s) cúbica(s)");

        // Teste de conversão inversa (exemplo: cm³ para litro)
        double cm3 = 2000.0;
        System.out.println(cm3 + " centímetros cúbicos = " + centimetroCubicoParaLitro(cm3) + " litro(s)");
    }
}
