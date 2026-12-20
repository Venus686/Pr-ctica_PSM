public class Palabra {

    private final String secreta;
    private final boolean[] descubiertas;

    public Palabra(String secreta) {
        this.secreta = normalizar(secreta.toUpperCase());
        this.descubiertas = new boolean[this.secreta.length()];
    }

    public static char normalizar(char c) {
        switch (Character.toUpperCase(c)) {
            case 'Á': return 'A';
            case 'É': return 'E';
            case 'Í': return 'I';
            case 'Ó': return 'O';
            case 'Ú': case 'Ü': return 'U';
            default: return Character.toUpperCase(c);
        }
    }

    public static String normalizar(String texto) {
        StringBuilder sb = new StringBuilder();
        for (char c : texto.toCharArray()) {
            sb.append(normalizar(c));
        }
        return sb.toString();
    }

    public String mostrar() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < secreta.length(); i++) {
            if (descubiertas[i]) {
                sb.append(secreta.charAt(i));
            } else {
                sb.append('_');
            }
            if (i < secreta.length() - 1) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public boolean probarLetra(char letra) {
        letra = normalizar(letra);
        boolean acierto = false;
        for (int i = 0; i < secreta.length(); i++) {
            if (secreta.charAt(i) == letra) {
                descubiertas[i] = true;
                acierto = true;
            }
        }
        return acierto;
    }

    public boolean estaCompleta() {
        for (boolean d : descubiertas) {
            if (!d) {
                return false;
            }
        }
        return true;
    }

    public String getSecreta() {
        return secreta;
    }
}