public class Main {
    
    public static void main(String[] args) {
        Retangulo myRetangulo = new Retangulo();

        myRetangulo.altura = 2.0;
        myRetangulo.largura = 3.0;

        myRetangulo.calcularArea();
        myRetangulo.calcularPerimetro();
        myRetangulo.exibirArea();
        myRetangulo.exibirPerimetro();
        
    }
}