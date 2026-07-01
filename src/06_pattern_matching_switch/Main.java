public class Main {

    sealed interface Figura permits Circulo, Cuadrado {}
    record Circulo(double radio) implements Figura {}
    record Cuadrado(double lado) implements Figura {}

    static String describir(Figura figura) {
        return switch (figura) {
            case Circulo c -> "Circulo de radio " + c.radio();
            case Cuadrado c -> "Cuadrado de lado " + c.lado();
        };
    }

    public static void main(String[] args) {
        System.out.println(describir(new Circulo(5)));
        System.out.println(describir(new Cuadrado(2)));
    }
}
