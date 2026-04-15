import java.util.Scanner;

/**
 * 1. Entrar com dois valores via teclado, onde o segundo valor deverá ser maior que o primeiro.
 * Caso contrário solicitar novamente apenas o segundo valor.
 * 
 * Jefferson Nascimento
 * João Badaro
 */

public class TP02Ex01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite o primeiro valor: ");
        double v1 = sc.nextDouble();
        
        double v2;
        do {
            System.out.print("Digite o segundo valor (deve ser maior que o primeiro): ");
            v2 = sc.nextDouble();
            
            if (v2 <= v1) {
                System.out.println("Erro! O segundo valor deve ser maior que o primeiro.");
            }
        } while (v2 <= v1);
        
        System.out.println("Valores aceitos: " + v1 + " e " + v2);
        sc.close();
    }
}
