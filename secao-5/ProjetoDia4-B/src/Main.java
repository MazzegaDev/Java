import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    // Digitar uma frase e colocar espaço no meio de cada letra
    // o metodo charAt é responsavel por pegar letra por letra de uma string
    String frase = "Mazzega";

    for (int i = 0; i < frase.length(); i++) {

      System.out.print(frase.charAt(i) + " ");
    }
  }
}