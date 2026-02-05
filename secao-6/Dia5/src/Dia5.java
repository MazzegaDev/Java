public class Dia5{
    public static void main(String[] args){
        /*
            Dia5

            -Metodos
            Os metodos em java são escritos dentro da classe principal e depois chamados dentro do metodo principal.

            Sintaxe
            visibilidade tipo retorno nomeDoMetodo(tipo parametro){}
        */
        
        productList("Banana", 12.20);
        productList("Laranja", 17.50);
    }

    public static void productList(String productName, Double productValue){
        System.out.println(productName + " - " + productValue);
    }
}