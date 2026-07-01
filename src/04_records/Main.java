public class Main {

    // Record: constructor, getters, equals, hashCode y toString generados automaticamente
    record Punto(int x, int y) {}

    public static void main(String[] args) {
        Punto p1 = new Punto(3, 4);
        Punto p2 = new Punto(3, 4);

        System.out.println("p1 = " + p1);
        System.out.println("p1.x() = " + p1.x() + ", p1.y() = " + p1.y());
        System.out.println("p1.equals(p2) = " + p1.equals(p2));
    }
}
