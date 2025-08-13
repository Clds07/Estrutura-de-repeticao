/*programa em java para ler um valor inteiro. Se o valor for par imprimir uma mensagem informando que ele é par e também imprimir o dobro do número. Se o valor for impar imprimir uma msg e também o triplo do número*/

import java.util.Scanner;

public class Exemplo05 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int valor, resultado;

        System.out.println("Valor -->");
        valor = in.nextInt();

        resultado = switch(valor%2) {
            case 0 -> {
                System.out.println("É um número par e o seu dobro é ");
                yield 2*valor;
            }
            default -> {
                System.out.println("É um número ímpar e o seu triplo é " + valor*3);
                yield 3*valor;
            }
        };
    }
}
