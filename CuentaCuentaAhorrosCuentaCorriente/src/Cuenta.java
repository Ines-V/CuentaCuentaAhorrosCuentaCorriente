public class Cuenta {
    protected int numeroCuenta;
    protected double saldo;
    protected String titular;

    //Constructor
    public Cuenta(int numeroCuenta, double saldo, String titular) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
    }

    //Getters y Setters
    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    //Metodos de ingresar y retirar una cantidad.
    public void ingresar(double cantidad) {
        if(cantidad<=0){
            throw new IllegalArgumentException("La cantidad no puede ser menor o igual que 0.");
        }
        saldo+=cantidad;
    }

    public void retirar(double cantidad) {
        if (cantidad<=0){
            throw new IllegalArgumentException ("La cantidad no puede ser negativa o 0.");
        }
        if (cantidad>saldo){
            throw new IllegalArgumentException("La cantidad a retirar no puede ser mayor que el saldo.");
        }
        saldo-=cantidad;
    }

    //toString()
    @Override
    public String toString() {
        return "Cuenta{" +
                "numeroCuenta=" + numeroCuenta +
                ", saldo=" + saldo +
                ", titular='" + titular + '\'' +
                '}';
    }

    public void mostrarInformacion(){
        System.out.println("Numero de cuenta: " + numeroCuenta);
        System.out.println("Saldo: " + saldo);
        System.out.println("Titular: " + titular);
    }
}
