public class CuentaCorriente extends Cuenta {
    private double sobregiro;

    public CuentaCorriente(String numeroCuenta, double saldo, String titular, double sobregiro) {
        super(numeroCuenta, saldo, titular);
        if (sobregiro < 0) {
            throw new IllegalArgumentException("El sobregiro no puede ser negativo.");
        }
        this.sobregiro = sobregiro;
    }

    @Override
    public void retirar(double cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a retirar debe ser mayor que 0.");
        }
        if (saldo - cantidad < -sobregiro) {
            throw new IllegalArgumentException("Supera el límite de sobregiro permitido (-" + sobregiro + " €).");
        }
        saldo -= cantidad;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" -> Tipo: Cuenta Corriente | Límite de sobregiro: " + sobregiro + " €");
    }
}
