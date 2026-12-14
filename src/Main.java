import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Diccionario diccionario = new Diccionario();

        Juego juego = new Juego(teclado, diccionario.palabraAleatoria());
        juego.jugar();

        teclado.close();
    }
}