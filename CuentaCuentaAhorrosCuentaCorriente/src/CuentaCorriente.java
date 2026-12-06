public class CuentaCorriente extends Cuenta{
    private double sobregiro;

    //Constructor
    public CuentaCorriente(int numeroCuenta, double saldo, String titular, double sobregiro) {
        super(numeroCuenta, saldo, titular);
        this.sobregiro = sobregiro;
    }

    //Getter y Setter
    public double getSobregiro() {
        return sobregiro;
    }

    public void setSobregiro(double sobregiro) {
        if (sobregiro < 0) {
            throw new IllegalArgumentException("El sobregiro no puede ser negativo: " + sobregiro);
        }
        this.sobregiro = sobregiro;
    }

    @Override
    public void retirar(double cantidad) {
        if (cantidad<=0){
            throw new IllegalArgumentException("La cantidad retirada no puede ser menor o igual que 0.");
        }
        double newSaldo=saldo-cantidad;
        if(newSaldo< -sobregiro){
            throw new IllegalArgumentException("Sobregiro: -" + sobregiro + ". Nuevo saldo: " + newSaldo);
        }
        saldo=newSaldo;
    }

    //toString()
    @Override
    public String toString() {
        return "CuentaCorriente{" +
                "sobregiro=" + sobregiro +
                '}';
    }

    //Modificador del metodo Mostrar Información
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Sobre giro: " + sobregiro);
    }
}
