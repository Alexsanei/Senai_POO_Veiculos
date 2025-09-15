class Caminhao extends Veiculo{
    public Caminhao(String marca, int ano, String modelo) {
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
    
    public void capacidadeDeCarga() {
        System.out.println("O FH suporta 20 toneladas de carga.");
    }

    public void acelerar() {
        System.out.println("O caminhão está acelerando!");
    }

    public void frear() {
        System.out.println("O caminhão está freando!");
    }
}