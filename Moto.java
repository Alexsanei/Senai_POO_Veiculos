class Moto extends Veiculo{
    public Moto(String marca, int ano, String modelo) {
        super(marca, ano, modelo);
    }
    @Override
    public void marca(){
        System.out.println("Marca: " + marca);
    }

    public void modelo(){
        System.out.println("Modelo: " + modelo);
    }

    public void ano() {
        System.out.println("Ano: " + ano);
    }

    public void cilindradas() {
        System.out.println("A moto Xj6 possui 600 cilindradas.");
    }

    public void acelerar() {
        System.out.println("A moto está acelerando!");
    }

    public void frear() {
        System.out.println("A moto está freando!");
    }
}