public class Matematica {

    private Matematica(){

    }

    public static final double PI = 3.14159265;

    public static int pow(int base, int exp) {
        int valor = 1;
        for(int i = 0; i<exp; i++) {
            valor *= base;
        }
        return valor;
    }
}
