import java.util.Scanner;

public class Desafio2 {
   public static void main(String[] arg) {
      Scanner inp = new Scanner(System.in);
      int n = inp.nextInt();

      if (n % 2 != 0) {
         System.out.println("Impar");
      } else if (n % 2 == 0 && n >= 2 && n <= 5) {
         System.out.println("A");
      } else if (n % 2 == 0 && n >= 6 && n <= 20) {
         System.out.println("B");
      } else {
         System.out.println("C");
      }
   }
}