class Carro extends Veiculo{
    public Carro(String marca, int ano, String modelo) {
        super(marca, ano, modelo);
        
    }
    public void marca(){
        System.out.println("Marca: " + marca);
    }

    public void modelo(){
        System.out.println("Modelo: Seal" + modelo);
    }

    public void ano() {
        System.out.println("Ano: " + ano);
    }

    public void numeroPortas() {
        System.out.println("O carro BYD Seal possui 2 portas");
    }

    public void acelerar() {
        System.out.println("O carro está acelerando!");
    }

    public void frear() {
        System.out.println("O carro está freando!");
    }
}