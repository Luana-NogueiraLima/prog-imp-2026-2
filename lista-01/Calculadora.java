import java.util.Scanner;
public class Calculadora{

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        int numero1;
        int numero2;

        System.out.print("Digite o primeiro número: ");
        numero1 = sc.nextInt();

        System.out.print("Digite o segundo número: ");
        numero2 = sc.nextInt();

        int soma;
        int subtracao;
        int multiplicacao;

        soma = numero1 + numero2;
        subtracao = numero1 - numero2;
        multiplicacao = numero1 * numero2;

        System.out.println("A soma é: " + soma);
        System.out.println("A subtração é: " + subtracao);
        System.out.println("A multiplicação é: " + multiplicacao);

        int divisao;

        if (numero2 != 0){
            divisao = numero1 / numero2;

            System.out.println("A divisão é: " + divisao);
        }

        sc.close();

        

    }
}