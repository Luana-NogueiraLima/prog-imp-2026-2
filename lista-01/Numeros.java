import java.util.Scanner;
public class Numeros{

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        int numero1;
        int numero2;

        System.out.print("Digite o primeiro número: ");
        numero1 = sc.nextInt();

        System.out.print("Digite o segundo número: ");
        numero2 = sc.nextInt();

        int menor;
        int maior;

        if (numero1 < numero2){
            maior = numero2;
            menor = numero1;
        } else{
            maior = numero1;
            menor = numero2;
        }

        for (int i = menor; i <= maior; i += 1){

            if (i % 2 == 0){
                System.out.println(i);

            }
        }

        for (int i = menor; i <= maior; i += 1){
            if (i % 2 != 0){
                System.out.println(i);
            }
        }

        sc.close();

        

    }
}