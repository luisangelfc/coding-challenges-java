package herencia;

public class Comercial extends Empleado {
    private double comision;

    public Comercial() {
    }

    public double getComision() {
        return comision;
    }

    public void setComision(double comision) {
        this.comision = comision;
    }

    public void calcularComision(double incremento) {
        comision += incremento;
    }

    public void calcularComision(double incremento, double plus) {
        comision += incremento + plus;
    }

    @Override
    public void actualizarSaldo(double incremento) {
        double salario = super.getSaldo();

        if (this.getAntiguedad() <=5){
            calcularComision(25.0);
        } else {
            calcularComision(25.0, 100.0);
        }
        double nuevaComision = comision;
        this.setSaldo(salario + nuevaComision + incremento);
    }
}
