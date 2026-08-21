import java.util.Scanner;
public class CalculadoraIR{

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        double salarioBruto;
        double imposto;

        System.out.print("Digite seu salário bruto: ");
        salarioBruto = sc.nextDouble();

        if (salarioBruto <= 2428.80){
            imposto = 0;
        }

        else if (salarioBruto <= 2826.65){
            imposto = salarioBruto * 0.075 - 182.16;
        }

        else if (salarioBruto <= 3751.05){
            imposto = salarioBruto * 0.15 - 394.16;
        }

        else if (salarioBruto <= 4664.68){
            imposto = salarioBruto * 0.225 - 675.49;
        }

        else{
            imposto = salarioBruto * 0.275 - 908.73;
        }

        System.out.printf("Seu imposto de renda é: R$ %.2f%n", imposto);

        sc.close();


    }
}