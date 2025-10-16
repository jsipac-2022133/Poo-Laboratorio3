package modelo;

public class Enfermero extends TrabajadorMedico {

    private boolean turnoNocturno;

    public Enfermero(int id, String nombre, String dep, int exp, double base, boolean turnoNocturno) {
        super(id, nombre, dep, exp, base);
        this.turnoNocturno = turnoNocturno;
    }

    @Override
    public double calcularSalario() {
        double bonificacion = turnoNocturno ? 200.0 : 0.0;
        return getSalarioBase() + bonificacion;
    }

    public boolean isTurnoNocturno() {
        return turnoNocturno;
    }
}
