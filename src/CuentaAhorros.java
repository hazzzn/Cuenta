public class CuentaAhorros extends Cuenta {
    private double interes;

    public CuentaAhorros(String numeroCuenta, double saldo, String titular, double interes) {
        super(numeroCuenta, saldo, titular);
        if (interes < 0) {
            throw new IllegalArgumentException("El interés no puede ser negativo.");
        }
        this.interes = interes;
    }

    public void aplicarInteres() {
        saldo += saldo * interes / 100;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" -> Tipo: Cuenta de Ahorros | Interés anual: " + interes + "%");
    }
}
