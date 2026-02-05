public class CarD {
   private String marca;
   private String modelo;
   private int ano;
   private double valor;

   CarD(String marca, String modelo, int ano, double valor) {
      this.marca = marca;
      this.modelo = modelo;
      this.ano = ano;
      this.valor = valor;
   }

   public void setMarca(String marca) {
      this.marca = marca;
   }

   public void setModelo(String modelo) {
      this.modelo = modelo;
   }

   public void setAno(int ano) {
      this.ano = ano;
   }

   public void setValor(double valor) {
      this.valor = valor;
   }

   public String getMarca() {
      return this.marca;
   }

   public String getModelo() {
      return this.modelo;
   }

   public int getAno() {
      return this.ano;
   }

   public double getValor() {
      return this.valor;
   }

   public void valorDeVenda(double percent) {
      double valorComPercent = (double) this.valor / (double) 10;
      double valorDeVenda = this.valor + valorComPercent;

      System.out.println("Valor de venda: " + valorDeVenda);
   }
}
