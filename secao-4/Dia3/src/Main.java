import java.text.NumberFormat;

public class Main {
    public static void main(String[] args) {
        /*
         * Dia 3
         * 
         * - Formatação de numeros
         * A classe NumberFormat é responsavel por definir metodos para a formatação
         * monetaria.
         * 
         * Aqui o metodo usado é responsavel por definir o tipo de moeda da maquina
         * (Dolar, Real, Libra)
         * NumberFormat pound = NumberFormat.getCurrencyInstance();
         * 
         * Aqui estamos apenas formatando de acordo
         * String productValue = pound.format(1120.80);
         * 
         * System.out.println(productValue);
         * 
         * - Operadores de comparação
         * == -> igual
         * > -> maior
         * >= -> maior igual
         * < -> menor
         * <= -> menor igual
         * != -> diferente
         * 
         * int a = 4;
         * int b = 4;
         * 
         * System.out.println(a >= b);
         * 
         * - Operador logico
         * && AND -> ambos devem ser true
         * || OR -> apenas um deve ser true
         * 
         * int priceProduct = 20;
         * boolean buy = priceProduct >= 10 && priceProduct <= 15;
         * 
         * System.out.println(buy);
         * 
         * boolean isEmployed = true;
         * boolean haveCompany = false;
         * boolean has50k = true;
         * boolean hasNoBills = false;
         * 
         * (true) && true && true -> true
         * Os parenteses tambem servem para definir prioridade em operações logicas
         * boolean canFinance = (isEmployed || haveCompany) && has50k && hasNoBills;
         * System.out.println(canFinance);
         * 
         * -IF ELSE
         * int valorCarro = 87_000;
         * if (valorCarro > 100_000) {
         * System.out.println("Não comprar. Acima da tabela.");
         * } else if (valorCarro >= 90_000 && valorCarro <= 100_000) {
         * System.out.println("Comprar. Preço justo.");
         * } else {
         * System.out.println("Preço suspeito. Não comprar");
         * }
         * int missionPoints = 55_600;
         * 
         * if(missionPoints > 45_000){
         * System.out.println("Event finished");
         * }else if(missionPoints >=35_000 && missionPoints < 45_000){
         * System.out.println("Almost there");
         * }else{
         * System.out.println("A lot of work");
         * }
         * 
         * -Operador ternario
         * 
         * int ingresso = 200;
         * // condicao ? true : false
         * String terAcesso = ingresso >= 500 ? "VIP" : "Pista";
         * System.out.println(terAcesso);
         */

    }
}