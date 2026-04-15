import java.util.Scanner;

/**
 * 7. Entrar via teclado com doze valores e armazená-los em uma matriz de ordem 3x4. Após a
 * digitação dos valores solicitar uma constante multiplicativa, que deverá multiplicar cada
 * valor matriz e armazenar o resultado na própria matriz, nas posições correspondentes.
 * 
 * Jefferson Nascimento
 * João Badaro
 */

public class TP02Ex07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] matriz = new double[3][4];
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Digite o valor para a posição [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextDouble();
            }
        }
        
        System.out.print("Digite a constante multiplicativa: ");
        double constante = sc.nextDouble();
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                matriz[i][j] *= constante;
            }
        }
        
        System.out.println("Matriz resultante:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        
        sc.close();
    }
}
