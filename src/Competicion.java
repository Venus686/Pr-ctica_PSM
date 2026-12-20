import java.util.Scanner;

public class Competicion {

    private static final int PARTIDAS = 5;
    private static final int VICTORIAS_PARA_GANAR = 3;

    private final Scanner teclado;
    private final String[] jugadores = new String[2];
    private final int[] victorias = new int[2];

    public Competicion(Scanner teclado) {
        this.teclado = teclado;
    }

    public void jugar() {
        System.out.println("\n=== MODO DOS JUGADORES (al mejor de " + PARTIDAS + ") ===");
        jugadores[0] = pedirNombre(1);
        jugadores[1] = pedirNombre(2);

        for (int partida = 1; partida <= PARTIDAS; partida++) {
            int proponente = (partida - 1) % 2;
            int adivinador = 1 - proponente;

            System.out.println("\n---------- Partida " + partida + " de " + PARTIDAS + " ----------");
            System.out.println(jugadores[proponente] + " propone la palabra y "
                    + jugadores[adivinador] + " la adivina.");

            String secreta = pedirPalabraOculta(jugadores[proponente]);
            if (secreta == null) {
                break;
            }

            Juego juego = new Juego(teclado, secreta);
            juego.jugar();

            if (juego.haGanado()) {
                victorias[adivinador]++;
                System.out.println("Punto para " + jugadores[adivinador] + ".");
            } else {
                victorias[proponente]++;
                System.out.println("Punto para " + jugadores[proponente] + ".");
            }
            mostrarMarcador();

            if (victorias[0] == VICTORIAS_PARA_GANAR || victorias[1] == VICTORIAS_PARA_GANAR) {
                break;
            }
        }
        mostrarGanador();
    }

    private String pedirNombre(int numero) {
        System.out.print("Nombre del jugador " + numero + ": ");
        if (!teclado.hasNextLine()) {
            return "Jugador " + numero;
        }
        String nombre = teclado.nextLine().trim();
        return nombre.isEmpty() ? "Jugador " + numero : nombre;
    }

    private String pedirPalabraOculta(String nombre) {
        while (true) {
            System.out.print(nombre + ", escribe la palabra secreta (que no mire el otro jugador): ");
            if (!teclado.hasNextLine()) {
                return null;
            }
            String palabra = teclado.nextLine().trim().toUpperCase();

            if (palabra.length() >= 2 && soloLetras(palabra)) {
                ocultarPantalla();
                return palabra;
            }
            System.out.println("La palabra debe tener al menos 2 letras y no puede tener espacios, números ni símbolos.");
        }
    }

    private boolean soloLetras(String texto) {
        for (char c : texto.toCharArray()) {
            if (!Character.isLetter(c)) {
                return false;
            }
        }
        return true;
    }

    private void ocultarPantalla() {
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
        System.out.println("(Palabra guardada y oculta)\n");
    }

    private void mostrarMarcador() {
        System.out.println("\nMARCADOR: " + jugadores[0] + " " + victorias[0]
                + " - " + victorias[1] + " " + jugadores[1]);
    }

    private void mostrarGanador() {
        System.out.println("\n========== FIN DE LA COMPETICIÓN ==========");
        mostrarMarcador();
        if (victorias[0] > victorias[1]) {
            System.out.println("¡" + jugadores[0] + " gana la competición!");
        } else if (victorias[1] > victorias[0]) {
            System.out.println("¡" + jugadores[1] + " gana la competición!");
        } else {
            System.out.println("Empate.");
        }
    }
}