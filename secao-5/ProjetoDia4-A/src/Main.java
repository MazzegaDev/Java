public class Main{
    public static void main(String[] args){
        //Retornar de 0-100 somente os numeros pares
        System.out.println("Pares");
        for(int i = 0; i <= 100; i++){
            if(i % 2 == 0){
                System.out.print(i + " - ");
            }
        }
        System.out.println("\n");
        
        System.out.println("Impares");
        for(int i = 0; i <= 100; i++){
            if(i % 2 !=0){
                System.out.print(i + " - ");
            }
        }
    }
}