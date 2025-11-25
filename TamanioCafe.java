public enum TamanioCafe {
    // Definimos las constantes llamando al constructor
    CHICO(200, "Pequeño"),
    MEDIANO(350, "Estándar"),
    GRANDE(500, "Large"),
    GIGANTE(750, "Extra Large"); // El punto y coma final es obligatorio aquí

    // Atributos (siempre privados y final recomendados)
    private final int mililitros;
    private final String etiqueta;

    // Constructor (SIEMPRE debe ser privado o de paquete, nunca public)
    TamanioCafe(int ml, String etiqueta) {
        this.mililitros = ml;
        this.etiqueta = etiqueta;
    }

    // Getters
    public int getMililitros() { return mililitros; }
    public String getEtiqueta() { return etiqueta; }
}