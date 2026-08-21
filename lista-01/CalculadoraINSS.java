import java.util.Scanner;
public class CalculadoraINSS{

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        double salarioBruto;
        double salarioLiquido;

        System.out.print("Digite seu salário bruto: ");
        salarioBruto = sc.nextDouble();

        double contribuicao;

        if (salarioBruto <= 1621.00){
            contribuicao = salarioBruto * 0.075;

        } else if (salarioBruto <= 2902.84) {
            contribuicao = (1621 * 0.075) + ((salarioBruto - 1621) * 0.09);
        }

         else if (salarioBruto <= 4354.27) {

            contribuicao = (1621.00 * 0.075)
                    + ((2902.84 - 1621.00) * 0.09)
                    + ((salarioBruto - 2902.84) * 0.12);

        } else if (salarioBruto <= 8475.55) {

            contribuicao = (1621.00 * 0.075)
                    + ((2902.84 - 1621.00) * 0.09)
                    + ((4354.27 - 2902.84) * 0.12)
                    + ((salarioBruto - 4354.27) * 0.14);

        } else {

            contribuicao = 988.09;
        }

        salarioLiquido = salarioBruto - contribuicao;

        System.out.printf("Valor da contribuição ao INSS: R$ %.2f%n", contribuicao);
        System.out.printf("Salário líquido: R$ %.2f%n", salarioLiquido);

sc.close();
    }
}
