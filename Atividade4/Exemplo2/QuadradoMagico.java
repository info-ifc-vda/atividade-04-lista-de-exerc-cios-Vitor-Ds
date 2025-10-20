package Exemplo2;

import java.util.HashSet;
import java.util.Set;

public class QuadradoMagico {
    /**
     * Método estático que verifica se uma matriz representa um quadrado mágico.
     * Um quadrado mágico deve ser quadrado, ter somas iguais em linhas, colunas e diagonais,
     * e não conter elementos repetidos.
     * 
     * @param matriz A matriz a ser verificada.
     * @return true se for um quadrado mágico, false caso contrário.
     */
    public static boolean ehQuadradoMagico(int[][] matriz) {
        // Verificar se a matriz é quadrada e não nula/vazia
        if (matriz == null || matriz.length == 0 || matriz.length != matriz[0].length) {
            return false;
        }

        int n = matriz.length;
        int somaMagica = 0;

        // Calcular a soma da primeira linha como referência
        for (int j = 0; j < n; j++) {
            somaMagica += matriz[0][j];
        }

        // Verificar somas das linhas
        for (int i = 1; i < n; i++) {
            int somaLinha = 0;
            for (int j = 0; j < n; j++) {
                somaLinha += matriz[i][j];
            }
            if (somaLinha != somaMagica) {
                return false;
            }
        }

        // Verificar somas das colunas
        for (int j = 0; j < n; j++) {
            int somaColuna = 0;
            for (int i = 0; i < n; i++) {
                somaColuna += matriz[i][j];
            }
            if (somaColuna != somaMagica) {
                return false;
            }
        }

        // Verificar soma da diagonal principal
        int somaDiagonalPrincipal = 0;
        for (int i = 0; i < n; i++) {
            somaDiagonalPrincipal += matriz[i][i];
        }
        if (somaDiagonalPrincipal != somaMagica) {
            return false;
        }

        // Verificar soma da diagonal secundária
        int somaDiagonalSecundaria = 0;
        for (int i = 0; i < n; i++) {
            somaDiagonalSecundaria += matriz[i][n - 1 - i];
        }
        if (somaDiagonalSecundaria != somaMagica) {
            return false;
        }

        // Verificar se não há elementos repetidos (usando um Set)
        Set<Integer> elementos = new HashSet<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (!elementos.add(matriz[i][j])) {
                    return false; // Elemento repetido encontrado
                }
            }
        }

        return true;
    }

    // Main para testar a classe QuadradoMagico
    public static void main(String[] args) {
        // Exemplo de quadrado mágico (3x3)
        int[][] quadradoMagico = {
            {2, 7, 6},
            {9, 5, 1},
            {4, 3, 8}
        };

        // Exemplo de matriz que não é quadrado mágico (somas diferentes)
        int[][] naoMagico1 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Exemplo de matriz com elementos repetidos
        int[][] naoMagico2 = {
            {2, 7, 6},
            {9, 5, 1},
            {4, 3, 2}  // 2 repetido
        };

        // Exemplo de matriz não quadrada
        int[][] naoQuadrada = {
            {1, 2},
            {3, 4},
            {5, 6}
        };

        System.out.println("Quadrado mágico (exemplo válido): " + ehQuadradoMagico(quadradoMagico)); // true
        System.out.println("Não mágico (somas diferentes): " + ehQuadradoMagico(naoMagico1)); // false
        System.out.println("Não mágico (elementos repetidos): " + ehQuadradoMagico(naoMagico2)); // false
        System.out.println("Não quadrada: " + ehQuadradoMagico(naoQuadrada)); // false
    }
}
