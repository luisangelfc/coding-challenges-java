package herencia;
import ClasesObjetos.Persona;

public class Empleado extends Persona {
    private int antiguedad;
    private double saldo;
    private String puesto;

    public Empleado (){
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public int getAntiguedad() {
        return antiguedad;
    }

    public void setAntiguedad(int antiguedad) {
        this.antiguedad = antiguedad;
    }

    public void actualizarSaldo(double incremento) {
        saldo += incremento;
    }

    @Override
    public String toString() {
        return super.toString() + "Empleado{" +
                "antiguedad=" + antiguedad +
                ", saldo=" + saldo +
                ", puesto='" + puesto + '\'' +
                '}';
    }
}
