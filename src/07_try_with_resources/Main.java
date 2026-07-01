import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;

public class Main {
    public static void main(String[] args) {
        String archivo = "datos_temporales.txt";

        // Escritura usando try-with-resources
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            bw.write("Linea 1: Try-with-resources cierra el recurso automaticamente");
            bw.newLine();
            bw.write("Linea 2: No se necesita bloque finally");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Lectura usando try-with-resources
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
