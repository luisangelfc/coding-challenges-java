package BancoEjercicio;

public class CuentaBancaria {
    protected String titular;
    protected String noCuenta;
    protected double saldo;

    //Constructor de parametros
    public CuentaBancaria(String titular, String noCuenta, double saldoInicial) {
        this.titular = titular;
        this.noCuenta = noCuenta;
        if (saldoInicial < 0) {
            this.saldo = 0;
        } else {
            this.saldo = saldoInicial;
        }
    }

    //Constructor de Copia
    public CuentaBancaria (CuentaBancaria cuentaBancaria) {
        this.titular = cuentaBancaria.titular;
        this.noCuenta = cuentaBancaria.noCuenta;
        this.saldo = cuentaBancaria.saldo;
    }

    public String getTitular() {
        return titular;
    }

    public String getNoCuenta() {
        return noCuenta;
    }

    public double getSaldo() {
        return saldo;
    }


    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar (double monto){
        if (monto > 0) {
            this.saldo += monto;
        }
    }
    public void retirar (double monto){
        if (monto < 0){
            System.out.println("monto negativo pa");
        }
        else if (monto <= this.saldo) {
                this.saldo -= monto;
            } else {
                System.out.println("Saldo insuficiente pai");
            }
    }

    @Override
    public String toString() {
        return "CuentaBancaria{" +
                "titular='" + titular + '\'' +
                ", noCuenta='" + noCuenta + '\'' +
                ", saldo=" + saldo +
                '}';
    }
}
