import java.nio.charset.Charset;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Charset codificacion = System.console() != null
                ? System.console().charset()
                : Charset.defaultCharset();
        Scanner teclado = new Scanner(System.in, codificacion);

        System.out.println("=== EL AHORCADO ===");
        System.out.println("1. Un jugador contra el sistema");
        System.out.println("2. Dos jugadores (al mejor de 5)");
        System.out.print("Elige una opción: ");
        String opcion = teclado.hasNextLine() ? teclado.nextLine().trim() : "1";

        if (opcion.equals("2")) {
            Competicion competicion = new Competicion(teclado);
            competicion.jugar();
        } else {
            Diccionario diccionario = new Diccionario();
            Juego juego = new Juego(teclado, diccionario.palabraAleatoria());
            juego.jugar();
        }

        teclado.close();
    }
}