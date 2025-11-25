public enum Operacion {
    SUMA {
        @Override
        public double aplicar(double x, double y) { return x + y; }
    },
    RESTA {
        @Override
        public double aplicar(double x, double y) { return x - y; }
    },
    MULTIPLICACION {
        @Override
        public double aplicar(double x, double y) { return x * y; }
    };

    // Método abstracto que cada constante DEBE implementar
    public abstract double aplicar(double x, double y);
}