public class SemaforoDemo {
    // Definimos el enum dentro de la clase (también es válido)
    enum ColorSemaforo { ROJO, AMARILLO, VERDE }

    public static void main(String[] args) {
        ColorSemaforo actual = ColorSemaforo.ROJO;

        switch (actual) {
            case ROJO:
                System.out.println("¡Alto! No cruce.");
                break;
            case AMARILLO:
                System.out.println("Precaución, va a cambiar.");
                break;
            case VERDE:
                System.out.println("Avance.");
                break;
        }
    }
}