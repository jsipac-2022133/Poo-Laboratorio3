package modelo;

public class Radiologo extends TrabajadorMedico {

    private double tarifaPorEstudio;
    private int estudiosRealizados;

    public Radiologo(int id, String nombre, String dep, int exp, double base, double tarifaPorEstudio) {
        super(id, nombre, dep, exp, base);
        this.tarifaPorEstudio = tarifaPorEstudio;
    }

    public void setEstudiosRealizados(int estudios) {
        this.estudiosRealizados = estudios;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + (estudiosRealizados * tarifaPorEstudio);
    }

    public double getTarifaPorEstudio() {
        return tarifaPorEstudio;
    }
}
