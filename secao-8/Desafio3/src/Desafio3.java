import java.util.Scanner;

public class Desafio3{
    public static void main(String[] arg){
      Scanner inp = new Scanner(System.in);

      System.out.print("Digite o num1 op num2: ");
      float n1 = inp.nextFloat();
      char op = inp.next().charAt(0);
      float n2 = inp.nextFloat();
      
      if(op == '+'){
         System.out.println(n1 + n2);
      }else if(op == '-'){
         System.out.println(n1 - n2);
      }else if (op == '*'){
         System.out.println(n1 * n2);
      }else if (op == '/'){
         System.out.println(n1 / n2);
      }else{
         System.out.println("Op invalida");
      }
    }
}