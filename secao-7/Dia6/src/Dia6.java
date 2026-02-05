public class Dia6 {
   /*
    * Dia 6
    * 
    * -Classes
    * Classes são a receita para criação de metodos, alem disso
    * programar com classes facilita a organização do nosso codigo.
    * Uma classe é composta por atributos e metodos
    * 
    * 
    * -Sintaxe
    * visibilidade class Nome{}
    * 
    * -Usando classes
    * Para usar as classes devemos chamar elas no nosso programa principal,
    * dar um nome para essa instancia, e instanciar ela com seus atributos.
    * 
    * Cliente c001 = new Cliente();
    * c001.firstName = "Gui";
    * 
    * -Chamando metodos ou atributos
    * c002.newAccount();
    * c002.age;
    * 
    * -Constructor
    * Os construtores sao um tipo especial que servem para ja criar um objeto com
    * um valor predefinido. Em java para construtores carregam o mesmo nome da
    * classe, se sua classe chama Client o construtor tambem chama Client. Os
    * valores do construtor tambem podem ser passados por parametro na instanciação
    * do objeto
    * 
    * public class Client{
    * 
    * int balance;
    * 
    * -construtor
    * Client(){
    * balance = 10;
    * }
    * }
    * 
    * -Encapsulação
    * A encapsulação serve para definir o tipo de visibilidade de um atributo,
    * sendo public ou private. A encapsulação favorece com a segurança do codigo
    * -Public todas as classes podem acessar esse atributo
    * -Private apenas a classe que detem o atributo pode acessar
    * 
    * 
    * -Trabalhando com atributos privates
    * Quando temos atributos privados em uma classe nao podemos acessar-los pela
    * classe main, para podermos instancialos precisamos primeiros criar um
    * construtor para esses atributos em sua classe.
    * private String marca;
    * private String modelo;
    * private int ano;
    * 
    * Car(String marca, String modelo, int ano){
    * this.marca = marca;
    * this.modelo = modelo;
    * this.ano = ano;
    * }
    * A palavra this referencia o proprio atributo da classe com esse nome, assim
    * nao tendo o conflico com parametros de mesmo nome.
    * Agora com o constructor definido podemos instanciar essa classe ja com
    * valores para seus atributos
    * public static void main(String[] arg) {
    * Car car = new Car("BMW", "X6", 2024);
    * System.out.println(car);
    * }
    * 
    * -Getters
    * Quando precisamos pegar a informação de um atributo private precisamos
    * de um intermediaro que são os getters, os getters nos fornecem a valor do
    * atributo sem acessar ele diretamente
    * public String getMarca(){
    * return this.marca;
    * }
    * 
    * -Setters
    * Setters tem o mesmo proposito dos getters, porem ele serve para quando
    * precisamos definir um valor a uma variavel.
    * public void setMarca(String marca){
    * this.marca = marca;
    * }
    */

   public static void main(String[] arg) {
      Car car = new Car("BMW", "X6", 2024);
      
      
      car.setModelo("X5");
      
      System.out.println(car.getMarca());
      System.out.println(car.getModelo());
      System.out.println(car.getAno());

      System.out.println("Mudando ano");
      car.setAno(2025);
      System.out.println(car.getAno());
   }  

}
