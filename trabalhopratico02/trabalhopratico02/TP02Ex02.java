import java.util.Scanner;

/**
 * 2. Entrar via teclado com dez valores positivos. Consistir a digitação e enviar mensagem de
 * erro, se necessário. Após a digitação, exibir:
 * a. O maior valor;
 * b. A soma dos valores;
 * c. A média aritmética dos valores.
 * 
 * Jefferson Nascimento
 * João Badaro
 */

public class TP02Ex02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] valores = new double[10];
        double soma = 0;
        double maior = -1;
        
        for (int i = 0; i < 10; i++) {
            double v;
            do {
                System.out.print("Digite o " + (i + 1) + "º valor positivo: ");
                v = sc.nextDouble();
                if (v <= 0) {
                    System.out.println("Erro! O valor deve ser positivo.");
                }
            } while (v <= 0);
            
            valores[i] = v;
            soma += v;
            if (i == 0 || v > maior) {
                maior = v;
            }
        }
        
        double media = soma / 10;
        
        System.out.println("Maior valor: " + maior);
        System.out.println("Soma dos valores: " + soma);
        System.out.println("Média aritmética: " + media);
        
        sc.close();
    }
}
