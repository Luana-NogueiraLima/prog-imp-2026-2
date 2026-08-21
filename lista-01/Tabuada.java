import java.util.Scanner;
public class Tabuada{

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        int numero;

        System.out.print("Digite um número inteiro: ");
        numero = sc.nextInt();

        for (int i = 1; i <= 10; i += 1){
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        sc.close();
    }
}