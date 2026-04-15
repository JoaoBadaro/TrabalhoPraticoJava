import java.util.Scanner;

/**
 * 8. Entrar via teclado com doze valores e armazená-los em uma matriz de ordem 3x4. Após a
 * digitação dos valores solicitar uma constante multiplicativa, que deverá multiplicar cada
 * valor matriz e armazenar o resultado em outra matriz de mesma ordem, nas posições
 * correspondentes. Exibir as matrizes na tela, sob a forma matricial, ou seja, linhas por
 * colunas.
 * 
 * Jefferson Nascimento
 * João Badaro
 */

public class TP02Ex08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] matrizA = new double[3][4];
        double[][] matrizB = new double[3][4];
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Digite o valor para a posição [" + i + "][" + j + "]: ");
                matrizA[i][j] = sc.nextDouble();
            }
        }
        
        System.out.print("Digite a constante multiplicativa: ");
        double constante = sc.nextDouble();
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                matrizB[i][j] = matrizA[i][j] * constante;
            }
        }
        
        System.out.println("Matriz A:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(matrizA[i][j] + " ");
            }
            System.out.println();
        }
        
        System.out.println("Matriz B (A * constante):");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(matrizB[i][j] + " ");
            }
            System.out.println();
        }
        
        sc.close();
    }
}
