class DemoCafe {
    public static void main(String[] args) {
        TamanioCafe miPedido = TamanioCafe.GRANDE;

        System.out.println("Pediste un café: " + miPedido.getEtiqueta());
        System.out.println("Volumen: " + miPedido.getMililitros() + "ml");
    }
}