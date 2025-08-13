import java.util.Scanner;

public class Exemplo11 {
    public static void main(String[] args) {
        /*Escreva um programa em Java que leia um valor inteiro e positivo. Imprima uma mensagem no vídeo informando se o número digitado é ou não um número primo. Um número é primo quando é divisivel por apenas 1 ou por ele mesmo*/

        Scanner sc = new Scanner(System.in);
        int num;
        int total = 0;

        System.out.println("Escreva um número inteiro e primo");
        num = sc.nextInt();

        if (num <=0) {
            System.out.println("O valor deve ser positivo e inteiro");
        }
        else {
            for (int cont = 2; cont < num; cont++) {
                if (num % cont == 0) {
                    total++;
                    break;
                }
            }
            if (total == 0) {
                System.out.println("É primo");
            }
            else {
                System.out.println("Não é primo");
            }
        }

    }
}