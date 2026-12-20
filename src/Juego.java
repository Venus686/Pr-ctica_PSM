import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Juego {

    private final Scanner teclado;
    private final Palabra palabra;
    private final List<Character> letrasUsadas = new ArrayList<>();
    private int fallos = 0;

    public Juego(Scanner teclado, String secreta) {
        this.teclado = teclado;
        this.palabra = new Palabra(secreta);
    }

    public void jugar() {
        System.out.println("=== EL AHORCADO ===");
        System.out.println("Adivina la palabra. Tienes " + Dibujo.MAX_FALLOS + " fallos.");

        while (!palabra.estaCompleta() && fallos < Dibujo.MAX_FALLOS) {
            System.out.println("\n" + Dibujo.dibujar(fallos));
            System.out.println("\nPalabra: " + palabra.mostrar());
            System.out.println("Letras usadas: " + letrasUsadas);

            char letra = pedirLetra();
            if (letra == 0) {
                break;
            }
            letrasUsadas.add(letra);

            if (palabra.probarLetra(letra)) {
                System.out.println("¡Bien! La letra " + letra + " está en la palabra.");
            } else {
                fallos++;
                System.out.println("La letra " + letra + " no está. Fallos: "
                        + fallos + "/" + Dibujo.MAX_FALLOS);
            }
        }
        mostrarResultado();
    }

    private char pedirLetra() {
        while (true) {
            System.out.print("Introduce una letra: ");
            if (!teclado.hasNextLine()) {
                return 0;
            }
            String entrada = teclado.nextLine().trim();

            if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Escribe solo UNA letra.");
                continue;
            }
            char letra = Palabra.normalizar(entrada.charAt(0));
            if (letrasUsadas.contains(letra)) {
                System.out.println("Ya has usado la letra " + letra + ". No cuenta como fallo, prueba otra.");
                continue;
            }
            return letra;
        }
    }

    private void mostrarResultado() {
        System.out.println("\n" + Dibujo.dibujar(fallos));
        System.out.println("\nPalabra: " + palabra.mostrar());
        if (palabra.estaCompleta()) {
            System.out.println("\n*** ¡HAS GANADO! Has acertado la palabra "
                    + palabra.getSecreta() + " con " + fallos + " fallo(s). ***");
        } else {
            System.out.println("\n*** HAS PERDIDO. La palabra era "
                    + palabra.getSecreta() + ". ***");
        }
    }

    public boolean haGanado() {
        return palabra.estaCompleta();
    }
}