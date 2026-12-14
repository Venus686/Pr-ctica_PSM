public class Main {
    public static void main(String[] args) {
        Diccionario diccionario = new Diccionario();
        Palabra palabra = new Palabra(diccionario.palabraAleatoria());

        System.out.println("=== EL AHORCADO ===");
        System.out.println("Palabra: " + palabra.mostrar());
    }
}