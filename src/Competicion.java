import java.util.Scanner;

public class Competicion {

    private static final int PARTIDAS = 5;

    private final Scanner teclado;
    private final String[] jugadores = new String[2];

    public Competicion(Scanner teclado) {
        this.teclado = teclado;
    }

    public void jugar() {
        System.out.println("\n=== MODO DOS JUGADORES (al mejor de " + PARTIDAS + ") ===");
        jugadores[0] = pedirNombre(1);
        jugadores[1] = pedirNombre(2);
        Diccionario diccionario = new Diccionario();

        for (int partida = 1; partida <= PARTIDAS; partida++) {
            int turno = (partida - 1) % 2;

            System.out.println("\n---------- Partida " + partida + " de " + PARTIDAS + " ----------");
            System.out.println("Juega " + jugadores[turno] + ".");

            Juego juego = new Juego(teclado, diccionario.palabraAleatoria());
            juego.jugar();
        }
        System.out.println("\n========== FIN DE LA COMPETICIÓN ==========");
    }

    private String pedirNombre(int numero) {
        System.out.print("Nombre del jugador " + numero + ": ");
        if (!teclado.hasNextLine()) {
            return "Jugador " + numero;
        }
        String nombre = teclado.nextLine().trim();
        return nombre.isEmpty() ? "Jugador " + numero : nombre;
    }
}