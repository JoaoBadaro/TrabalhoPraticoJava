import java.util.Scanner;

/**
 * 9. Entrar com uma matriz de ordem MxN, onde a ordem também será escolhida pelo usuário,
 * sendo que no máximo 10x10. A matriz não precisa ser quadrática. Após a digitação dos
 * elementos, calcular e exibir a matriz transposta.
 * 
 * Jefferson Nascimento
 * João Badaro
 */

public class TP02Ex09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m, n;
        
        do {
            System.out.print("Digite o número de linhas M (máx 10): ");
            m = sc.nextInt();
            System.out.print("Digite o número de colunas N (máx 10): ");
            n = sc.nextInt();
            if (m <= 0 || m > 10 || n <= 0 || n > 10) {
                System.out.println("Erro! M e N devem estar entre 1 e 10.");
            }
        } while (m <= 0 || m > 10 || n <= 0 || n > 10);
        
        double[][] matriz = new double[m][n];
        double[][] transposta = new double[n][m];
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Digite o valor para [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextDouble();
                transposta[j][i] = matriz[i][j];
            }
        }
        
        System.out.println("Matriz Original:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        
        System.out.println("Matriz Transposta:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(transposta[i][j] + " ");
            }
            System.out.println();
        }
        
        sc.close();
    }
}
