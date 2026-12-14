import java.util.Random;

public class Diccionario {

    private static final String[] PALABRAS = {
         "MERCURIO", "VENUS", "TIERRA", "MARTE",
        "JUPITER", "SATURNO", "URANO", "NEPTUNO",
        "FERRARI", "LAMBORGHINI", "PORSCHE", "MERCEDES",
        "TOYOTA", "RENAULT", "PEUGEOT", "SEAT",
        "FIAT", "TESLA", "HONDA", "VOLKSWAGEN"
    };

    private final Random aleatorio = new Random();

    public String palabraAleatoria() {
        return PALABRAS[aleatorio.nextInt(PALABRAS.length)];
    }
}