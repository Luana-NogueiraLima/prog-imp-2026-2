import java.util.Scanner;
public class CalculadoraIMC{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        double peso;
        double altura;

        System.out.print("Digite seu peso: ");
        peso = sc.nextDouble();

        System.out.print("Digite sua altura: ");
        altura = sc.nextDouble();

        double imc;
        imc = peso / (altura*altura);

        System.out.print("Seu IMC é: "  + imc);

        if (imc < 18.5){
            System.out.print(" Você está abaixo do peso");   
        }

        else if (imc >= 18.5 && imc < 25){
            System.out.print(" Você está no peso ideal");
        }

        else if (imc >= 25 && imc < 30){
            System.out.print(" Você está acima do peso");
        }

        else{
            System.out.print(" Você está com obesidade");
        }
        sc.close();



    }
}