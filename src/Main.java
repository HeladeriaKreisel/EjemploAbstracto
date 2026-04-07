public class Main {
    public static void main(String[] args) {
        Animal miPerro = new Perro("Bobby");
        Animal miGato = new Gato("Pelusa");

        miPerro.hacerSonido();
        miGato.hacerSonido();
        
        miPerro.dormir();
        miGato.dormir();
    }
}