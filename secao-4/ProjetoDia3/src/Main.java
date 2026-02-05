import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
      // Verificar a quantidade de digitos em um numero

      Scanner input = new Scanner(System.in);

      int n1 = input.nextInt();

      if (n1 < 9 && n1 >= 1) {
         System.out.println("Esse numero tem 1 digitos");
      } else if (n1 < 100 && n1 >= 10) {
         System.out.println("Esse numero tem 2 digitos");
      } else if (n1 < 1000 && n1 >= 100) {
         System.out.println("Esse numero tem 3 digitos");
      } else if (n1 < 10000 && n1 >= 1000) {
         System.out.println("Esse numero tem 4 digitos");
      } else if (n1 < 100000 && n1 >= 10000) {
         System.out.println("Esse numero tem 5 digitos");
      } else {
         System.out.println("Esse numero tem 5 digitos ou mais");
      }

   }
}