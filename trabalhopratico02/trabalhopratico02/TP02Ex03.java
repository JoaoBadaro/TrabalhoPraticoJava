import java.util.Scanner;

/**
 * 3. Entrar via teclado com “N” valores quaisquer. O valor “N” (que representa a quantidade de
 * números) será digitado, deverá ser positivo, porém menor que vinte. Caso a quantidade não
 * satisfaça a restrição, enviar mensagem de erro e solicitar o valor novamente. Após a
 * digitação dos “N” valores, exibir:
 * a. O maior valor;
 * b. O menor valor;
 * c. A soma dos valores;
 * d. A média aritmética dos valores;
 * e. A porcentagem de valores que são positivos;
 * f. A porcentagem de valores negativos;
 * Após exibir os dados, perguntar ao usuário de deseja ou não uma nova execução do
 * programa. Consistir a resposta no sentido de aceitar somente “S” ou “N” e encerrar o
 * programa em função dessa resposta.
 * 
 * Jefferson Nascimento
 * João Badaro
 */

public class TP02Ex03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char continuar;
        
        do {
            int n;
            do {
                System.out.print("Digite a quantidade de valores (N > 0 e N < 20): ");
                n = sc.nextInt();
                if (n <= 0 || n >= 20) {
                    System.out.println("Erro! O valor de N deve ser positivo e menor que 20.");
                }
            } while (n <= 0 || n >= 20);
            
            double[] valores = new double[n];
            double soma = 0;
            double maior = 0;
            double menor = 0;
            int positivos = 0;
            int negativos = 0;
            
            for (int i = 0; i < n; i++) {
                System.out.print("Digite o " + (i + 1) + "º valor: ");
                double v = sc.nextDouble();
                valores[i] = v;
                soma += v;
                
                if (i == 0) {
                    maior = v;
                    menor = v;
                } else {
                    if (v > maior) maior = v;
                    if (v < menor) menor = v;
                }
                
                if (v > 0) positivos++;
                else if (v < 0) negativos++;
            }
            
            double media = soma / n;
            double percPositivos = (double) positivos / n * 100;
            double percNegativos = (double) negativos / n * 100;
            
            System.out.println("Maior valor: " + maior);
            System.out.println("Menor valor: " + menor);
            System.out.println("Soma dos valores: " + soma);
            System.out.println("Média aritmética: " + media);
            System.out.println("Porcentagem de positivos: " + percPositivos + "%");
            System.out.println("Porcentagem de negativos: " + percNegativos + "%");
            
            do {
                System.out.print("Deseja uma nova execução? (S/N): ");
                continuar = sc.next().toUpperCase().charAt(0);
                if (continuar != 'S' && continuar != 'N') {
                    System.out.println("Erro! Digite apenas 'S' ou 'N'.");
                }
            } while (continuar != 'S' && continuar != 'N');
            
        } while (continuar == 'S');
        
        sc.close();
    }
}
