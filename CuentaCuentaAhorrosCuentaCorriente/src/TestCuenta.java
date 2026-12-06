public class TestCuenta {
    public static void main(String[] args) {
        // 1. CuentaAhorros con saldo 1000 e interés 3 -> saldo 1030.0
        CuentaAhorros ahorros = new CuentaAhorros(12345678, 1000.0, "Ana", 3.0);
        ahorros.aplicarIntereses();
        ahorros.mostrarInformacion();

        System.out.println("/////");

        // 2. CuentaCorriente con saldo 1000 y sobregiro 500, retirar 1200 -> saldo -200.0
        CuentaCorriente corriente = new CuentaCorriente(12345678, 1000.0, "Carlos", 500.0);
        corriente.retirar(1200.0);
        corriente.mostrarInformacion();

        System.out.println("/////");

        // 3. Esa misma cuenta, retirar 400 más -> se rechaza (llegaría a -600)
        try {
            corriente.retirar(400.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Se retiró 400€. " + e.getMessage());
        }

        System.out.println("/////");

        // 4. Cuenta con saldo 100, retirar 150 -> IllegalArgumentException
        Cuenta basica = new Cuenta(12345678, 100.0, "Lucía");
        try {
            basica.retirar(150.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
