public class Main {

    public static void main(String[] args) {
        people myPeople = new people();
        myPeople.nome = "Carlinhos maia";
        myPeople.idade = 40;
        myPeople.altura = 1.98;
        myPeople.nacionalidade = "Coreano";

        myPeople.mostrarRG();
        myPeople.niver();
    }
}