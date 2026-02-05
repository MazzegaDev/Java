import java.util.Scanner;

public class Desafio1{
    public static void main(String[] arg){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite o valor 1: ");
        int n1 = input.nextInt();
        System.out.print("Digite o valor 2: ");
        int n2 = input.nextInt();
        System.out.print("Digite o valor 3: ");
        int n3 = input.nextInt();

        System.out.println(n1 + " - " + n2 + " - " + n3);
    }
}