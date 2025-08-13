import java.util.Scanner;

public class Exemplo14 {
    public static void main(String[] args) {

        int num;
        double y = 0;
        int sinal = 1;
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número -->");
        num = sc.nextInt();
        for (int d = 1; d<= num; d++) {
            y = y + (double)1 / d * sinal;
            sinal = sinal * -1;
        }
        System.out.println("O resultado é " + y);
    }
}