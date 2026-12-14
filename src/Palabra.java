public class Palabra {

    private final String secreta;
    private final boolean[] descubiertas;

    public Palabra(String secreta) {
        this.secreta = secreta.toUpperCase();
        this.descubiertas = new boolean[this.secreta.length()];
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

    public String getSecreta() {
        return secreta;
    }
}