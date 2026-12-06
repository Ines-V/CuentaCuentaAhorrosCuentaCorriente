public class CuentaAhorros extends Cuenta{
    private double interes;

    //Constructor
    public CuentaAhorros(int numeroCuenta, double saldo, String titular, double interes) {
        super(numeroCuenta, saldo, titular);
        this.interes = interes;
    }

    //Getter y Setter
    public double getInteres() {
        return interes;
    }

    public void setInteres(double interes) {
        if (interes < 0) {
            throw new IllegalArgumentException("El interés no puede ser negativo: " + interes);
        }
        this.interes = interes;
    }

    public void aplicarIntereses(){
        saldo+=saldo*interes/100;
    }

    //Modificador del metodo Mostrar Información.
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Interes anual: " + interes + " % ");
    }
}
