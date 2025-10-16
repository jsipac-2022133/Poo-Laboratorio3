package modelo;

public class DoctorGeneral extends TrabajadorMedico {

    private double tarifaConsulta;
    private int consultasRealizadas;

    public DoctorGeneral(int id, String nombre, String dep, int exp, double base, double tarifaConsulta) {
        super(id, nombre, dep, exp, base);
        this.tarifaConsulta = tarifaConsulta;
    }

    public void setConsultasRealizadas(int consultas) {
        this.consultasRealizadas = consultas;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + (consultasRealizadas * tarifaConsulta);
    }

    public double getTarifaConsulta() {
        return tarifaConsulta;
    }
}
