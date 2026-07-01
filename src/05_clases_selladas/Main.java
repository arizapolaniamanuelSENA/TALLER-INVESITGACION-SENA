public class Main {

    sealed interface Figura permits Circulo, Cuadrado, Triangulo {}
    record Circulo(double radio) implements Figura {}
    record Cuadrado(double lado) implements Figura {}
    record Triangulo(double base, double altura) implements Figura {}

    static double area(Figura figura) {
        return switch (figura) {
            case Circulo c -> Math.PI * c.radio() * c.radio();
            case Cuadrado c -> c.lado() * c.lado();
            case Triangulo t -> (t.base() * t.altura()) / 2;
        };
    }

    public static void main(String[] args) {
        Figura[] figuras = { new Circulo(3), new Cuadrado(4), new Triangulo(6, 2) };

        for (Figura f : figuras) {
            System.out.printf("Area de %s = %.2f%n", f.getClass().getSimpleName(), area(f));
        }
    }
}
