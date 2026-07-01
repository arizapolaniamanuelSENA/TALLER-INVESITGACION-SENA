import java.util.Optional;
import java.util.Map;

public class Main {
    static Optional<String> buscarUsuario(Map<Integer, String> usuarios, int id) {
        return Optional.ofNullable(usuarios.get(id));
    }

    public static void main(String[] args) {
        Map<Integer, String> usuarios = Map.of(1, "Ana", 2, "Luis");

        String resultado1 = buscarUsuario(usuarios, 1).map(String::toUpperCase).orElse("No encontrado");
        String resultado2 = buscarUsuario(usuarios, 99).map(String::toUpperCase).orElse("No encontrado");

        System.out.println("Usuario 1: " + resultado1);
        System.out.println("Usuario 99: " + resultado2);
    }
}
