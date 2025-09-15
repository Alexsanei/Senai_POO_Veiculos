public class mainVeiculo {
    
    public static void main(String[] args) {
        
        Carro car = new Carro("BYD",  2015, "Seal");
        Moto bike = new Moto("Yamaha", 2019, "xj6");
        Caminhao truck = new Caminhao("Volvo", 2024, "FH");

        System.out.println("____________________________________________");

        car.marca(); 
        car.modelo(); 
        car.ano(); 
        car.numeroPortas(); 
        car.acelerar(); 
        car.frear(); 
       
        System.out.println("____________________________________________");

        bike.marca();
        bike.modelo();
        bike.ano();
        bike.cilindradas();
        bike.acelerar();
        bike.frear();
        
        System.out.println("____________________________________________");

        truck.marca();
        truck.modelo();
        truck.ano();
        truck.capacidadeDeCarga();
        truck.acelerar();
        truck.frear();

        System.out.println("____________________________________________");

    }
}