import java.util.Scanner;

/**
 * 10. Entrar com uma matriz de ordem MxM, onde a ordem também será escolhida pelo usuário,
 * sendo que no máximo será de ordem 10 e quadrática. Após a digitação dos elementos,
 * calcular e exibir a matriz inversa. Exibir as matrizes na tela, sob a forma matricial (linhas x
 * colunas).
 * 
 * Jefferson Nascimento
 * João Badaro
 */

public class TP02Ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m;
        
        do {
            System.out.print("Digite a ordem da matriz quadrada M (máx 10): ");
            m = sc.nextInt();
            if (m <= 0 || m > 10) {
                System.out.println("Erro! M deve estar entre 1 e 10.");
            }
        } while (m <= 0 || m > 10);
        
        double[][] matriz = new double[m][m];
        double[][] identidade = new double[m][m];
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print("Digite o valor para [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextDouble();
                identidade[i][j] = (i == j) ? 1 : 0;
            }
        }
        
        // Algoritmo de Gauss-Jordan para encontrar a inversa
        double[][] temp = new double[m][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                temp[i][j] = matriz[i][j];
            }
        }
        
        for (int i = 0; i < m; i++) {
            double pivo = temp[i][i];
            if (pivo == 0) {
                System.out.println("A matriz não possui inversa (determinante zero).");
                sc.close();
                return;
            }
            
            for (int j = 0; j < m; j++) {
                temp[i][j] /= pivo;
                identidade[i][j] /= pivo;
            }
            
            for (int k = 0; k < m; k++) {
                if (k != i) {
                    double fator = temp[k][i];
                    for (int j = 0; j < m; j++) {
                        temp[k][j] -= fator * temp[i][j];
                        identidade[k][j] -= fator * identidade[i][j];
                    }
                }
            }
        }
        
        System.out.println("Matriz Original:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        
        System.out.println("Matriz Inversa:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                System.out.printf("%.2f ", identidade[i][j]);
            }
            System.out.println();
        }
        
        sc.close();
    }
}
