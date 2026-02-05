import java.util.Scanner;

public class Main{
   public static void main(String[] arg){
      Scanner input = new Scanner(System.in);

      System.out.print("Digite o primeiro numero: ");
      double num1 = input.nextDouble();

      System.out.print("Digite o segundo numero: ");
      double num2 = input.nextDouble();

      double somaTotal = num1 + num2;
      System.out.println("O resultado é: " + somaTotal);
   }
}