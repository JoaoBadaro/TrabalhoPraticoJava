import java.util.Scanner;

/**
 * 5. Armazenar seis valores em uma matriz de ordem 3x2. Apresentar os valores na tela.
 * 
 * Jefferson Nascimento
 * João Badaro
 */

public class TP02Ex05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] matriz = new double[3][2];
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("Digite o valor para a posição [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextDouble();
            }
        }
        
        System.out.println("Valores na matriz 3x2:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        
        sc.close();
    }
}
