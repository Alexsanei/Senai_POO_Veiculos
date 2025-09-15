public class Veiculo {
    String marca;
    String modelo;
    int ano;

    public Veiculo(String marca, int ano, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }
    
    public void marca() {
        System.out.println("Marca do veículo:");
    }

    public void modelo() {
        System.out.println("Modelo do veículo:");
    }

    public void ano () {
        System.out.println("Ano do veículo:");
    }

    public void acelerar() {
        System.out.println("O veículo está acelerando!");
    }

    public void frear() {
        System.out.println("O veículo está freando!");
    }
}