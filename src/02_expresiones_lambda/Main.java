import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> nombres = Arrays.asList("Camila", "Ana", "Sebastian", "Luis");

        // Forma tradicional con clase anonima
        Comparator<String> comparadorTradicional = new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return a.length() - b.length();
            }
        };

        // Forma abreviada con lambda
        Comparator<String> comparadorLambda = (a, b) -> a.length() - b.length();

        nombres.sort(comparadorLambda);
        System.out.println("Ordenado por longitud: " + nombres);

        Runnable tarea = () -> System.out.println("Tarea ejecutada mediante lambda");
        tarea.run();
    }
}
