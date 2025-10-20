package Exemplo2;

public class TesteQuadradoMagico {
    public static void main(String[] args) {
        // Exemplo de quadrado mágico válido (do enunciado)
        int[][] quadradoMagico = {
            {2, 7, 6},
            {9, 5, 1},
            {4, 3, 8}
        };

        // Exemplo de matriz não mágica (somas das linhas/colunas diferentes)
        int[][] naoMagicoSomas = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Exemplo de matriz com elementos repetidos
        int[][] naoMagicoRepetido = {
            {2, 7, 6},
            {9, 5, 1},
            {4, 3, 2}  // 2 repetido
        };

        // Exemplo de matriz não quadrada
        int[][] naoQuadrada = {
            {1, 2, 3},
            {4, 5, 6}
        };

        // Exemplo de quadrado mágico 4x4 (para teste adicional)
        int[][] quadradoMagico4x4 = {
            {16, 3, 2, 13},
            {5, 10, 11, 8},
            {9, 6, 7, 12},
            {4, 15, 14, 1}
        };

        // Testes
        System.out.println("Teste 1 - Quadrado mágico 3x3 (válido): " + QuadradoMagico.ehQuadradoMagico(quadradoMagico)); // true
        System.out.println("Teste 2 - Não mágico (somas diferentes): " + QuadradoMagico.ehQuadradoMagico(naoMagicoSomas)); // false
        System.out.println("Teste 3 - Não mágico (elementos repetidos): " + QuadradoMagico.ehQuadradoMagico(naoMagicoRepetido)); // false
        System.out.println("Teste 4 - Não quadrada: " + QuadradoMagico.ehQuadradoMagico(naoQuadrada)); // false
        System.out.println("Teste 5 - Quadrado mágico 4x4 (válido): " + QuadradoMagico.ehQuadradoMagico(quadradoMagico4x4)); // true

        // Teste com matriz nula
        System.out.println("Teste 6 - Matriz nula: " + QuadradoMagico.ehQuadradoMagico(null)); // false
    }
}
