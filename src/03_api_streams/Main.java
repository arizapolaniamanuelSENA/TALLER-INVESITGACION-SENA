import java.util.List;
import java.util.stream.Collectors;

public class Main {
    record Persona(String nombre, int edad) {}

    public static void main(String[] args) {
        List<Persona> personas = List.of(
            new Persona("Ana", 25),
            new Persona("Luis", 15),
            new Persona("Camila", 30),
            new Persona("Sebastian", 12)
        );

        List<String> mayoresDeEdad = personas.stream()
            .filter(p -> p.edad() >= 18)
            .map(Persona::nombre)
            .sorted()
            .collect(Collectors.toList());

        System.out.println("Mayores de edad: " + mayoresDeEdad);

        double promedioEdad = personas.stream()
            .mapToInt(Persona::edad)
            .average()
            .orElse(0);

        System.out.println("Promedio de edad: " + promedioEdad);
    }
}
