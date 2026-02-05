class DesafioDia6{
    public static void main(String[] arg){
        CarD car = new CarD("BMW", "X6", 2024, 125_000);
        System.out.println(car.getMarca());
        System.out.println(car.getModelo());
        System.out.println(car.getAno());
        car.valorDeVenda(10);
    }
}