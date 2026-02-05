import java.util.Scanner;

public class Main{
   static void main(String[] args){
      //Dia 1

      //Variaveis e tipos primitivos
      //byte minhaIdade = 20;//Numeros pequenos
      //int salarioMensal = 50_000;//Numeros inteiros medios
      //long idadeMilisegundos = 78840000000L;//Numeros inteiros muito grandes
      //char initial = 'G';//Apenas uma letra
      //double altura = 1.78;//Numeros quebrados
      //float preco = 99.9F;
      //boolean eMaiorDeIdade = true;//true or false

      /*
         Tipos de referencia -> Permite o acesso a seus metodos
         Tipos de primitiva -> Não permite o acesso a seus metodos
      */
      //String firstName = "Guilherme " + "\nMazzega";
      //System.out.println(firstName.toLowerCase());

      /*
         Para inserir dados devemos chamar a classe Scanner, dar um nome a ela, instaciar, e passar no seu construtor falando que é uma entrada no sistema
         Scanner input = new Scanner(System.in)
      */

      //input
      Scanner idadeScanner = new Scanner(System.in);
      System.out.println("Digite sua idade");
      byte idadeCliente = idadeScanner.nextByte();
      System.out.println(idadeCliente);

   }
}