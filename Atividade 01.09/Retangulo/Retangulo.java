public class Retangulo {
    double altura;
    double largura;

    public double calcularArea() {
        return altura * largura;
    }

    public double calcularPerimetro() {
        return 2 * (altura + largura);
    }

    public void exibirArea() {
        System.out.println("Exibir Area: " + calcularArea());
    }

    public void exibirPerimetro(){
        System.out.println("Exibir Perimetro: " + calcularPerimetro());

    }

}