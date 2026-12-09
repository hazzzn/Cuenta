public class TestCuenta {
    public static void main(String[] args) {
        // Prueba 1: CuentaAhorros con saldo 1000 e interés 3 -> resultado esperado: 1030.0
        CuentaAhorros ahorro = new CuentaAhorros("ES01-1111", 1000.0, "Ana García", 3.0);
        ahorro.aplicarInteres();
        ahorro.mostrarInformacion();
        System.out.println("Saldo tras interés: " + ahorro.getSaldo());

        System.out.println("--------------------------------------------------");

        // Prueba 2: CuentaCorriente con saldo 1000 y sobregiro 500, retirar 1200 -> resultado esperado: -200.0
        CuentaCorriente corriente = new CuentaCorriente("ES02-2222", 1000.0, "Luis Pérez", 500.0);
        corriente.retirar(1200.0);
        corriente.mostrarInformacion();
        System.out.println("Saldo tras retirar 1200: " + corriente.getSaldo());

        System.out.println("--------------------------------------------------");

        // Prueba 3: Esa misma cuenta, retirar 400 más -> se rechaza (llegaría a -600)
        try {
            corriente.retirar(400.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Prueba 3 rechazada correctamente: " + e.getMessage());
        }

        System.out.println("--------------------------------------------------");

        // Prueba 4: Cuenta con saldo 100, retirar 150 -> IllegalArgumentException
        Cuenta normal = new Cuenta("ES03-3333", 100.0, "Marta López");
        try {
            normal.retirar(150.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Prueba 4 rechazada correctamente: " + e.getMessage());
        }
    }
}
