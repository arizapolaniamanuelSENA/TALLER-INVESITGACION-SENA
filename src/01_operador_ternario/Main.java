public class Main {
    public static void main(String[] args) {
        int edad = 20;

        // Forma tradicional
        String mensajeTradicional;
        if (edad >= 18) {
            mensajeTradicional = "Mayor de edad";
        } else {
            mensajeTradicional = "Menor de edad";
        }

        // Forma abreviada con operador ternario
        String mensajeAbreviado = edad >= 18 ? "Mayor de edad" : "Menor de edad";

        System.out.println("Tradicional: " + mensajeTradicional);
        System.out.println("Abreviado : " + mensajeAbreviado);
    }
}
