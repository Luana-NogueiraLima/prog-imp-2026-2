import java.util.Scanner;
public class Fatorial{

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        int numero;

        System.out.print("Digite um número inteiro e positivo: ");
        numero = sc.nextInt();

        int resultado = 1;
        int contador = numero;

        while (contador > 0) {
            resultado = resultado * contador;
            contador -= 1;

        
        }

        System.out.println("O resultado é: " + resultado);

        sc.close();


    }
}