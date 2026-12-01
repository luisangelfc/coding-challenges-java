package BancoEjercicio;

public class Main {
    public static void main(String[] args) {
        CuentaBancaria cuenta1 = new CuentaBancaria("Angel", "001-123", 500);
        CuentaBancaria cuenta2 = cuenta1;
        CuentaBancaria cuenta3 = new CuentaBancaria(cuenta1);

        cuenta2.setSaldo(1000);

        System.out.println(cuenta1);
        System.out.println(cuenta2);
        System.out.println(cuenta3);
    }
}
