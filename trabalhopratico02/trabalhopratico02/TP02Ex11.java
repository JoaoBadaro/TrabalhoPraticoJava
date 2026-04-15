import java.util.Scanner;

/**
 * 11. Entrar com uma matriz de ordem MxM, onde a ordem também será escolhida pelo usuário,
 * sendo que no máximo será de ordem 10 e quadrática. Após a digitação dos elementos,
 * calcular e exibir determinante da matriz.
 * 
 * Jefferson Nascimento
 * João Badaro
 */

public class TP02Ex11 {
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
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print("Digite o valor para [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextDouble();
            }
        }
        
        double det = calcularDeterminante(matriz, m);
        System.out.println("O determinante da matriz é: " + det);
        
        sc.close();
    }
    
    public static double calcularDeterminante(double[][] matriz, int n) {
        double det = 0;
        if (n == 1) {
            return matriz[0][0];
        }
        if (n == 2) {
            return (matriz[0][0] * matriz[1][1]) - (matriz[0][1] * matriz[1][0]);
        }
        
        for (int j1 = 0; j1 < n; j1++) {
            double[][] m = new double[n - 1][n - 1];
            for (int i = 1; i < n; i++) {
                int j2 = 0;
                for (int j = 0; j < n; j++) {
                    if (j == j1) continue;
                    m[i - 1][j2] = matriz[i][j];
                    j2++;
                }
            }
            det += Math.pow(-1.0, 1.0 + j1 + 1.0) * matriz[0][j1] * calcularDeterminante(m, n - 1);
        }
        return det;
    }
}
