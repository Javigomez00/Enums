class DemoOperacion {
    public static void main(String[] args) {
        double num1 = 10;
        double num2 = 5;

        // Podemos iterar sobre todos los enums con .values()
        for (Operacion op : Operacion.values()) {
            System.out.println(op + ": " + op.aplicar(num1, num2));
        }
    }
}