package herencia;

import java.security.spec.RSAOtherPrimeInfo;
import java.util.Arrays;

public class Empresa {
    public static void main(String[] args) {
        Empleado empleado = new Empleado();

        empleado.setSaldo(1900.0);
        empleado.setNombre("Pedro");
        empleado.setApellido("lopez");
        empleado.setPuesto("chacho");
        empleado.setEdad(25);
        empleado.setDni("65367");
        empleado.setAntiguedad(5);

        System.out.println(empleado);
        empleado.actualizarSaldo(100);
        System.out.println(empleado);
           }
}
