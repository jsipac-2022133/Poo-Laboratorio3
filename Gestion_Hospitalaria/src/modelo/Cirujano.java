package modelo;

public class Cirujano extends TrabajadorMedico {

    private double tarifaPorHora;
    private int horasCirugia;
    private double bonoRiesgo;

    public Cirujano(int id, String nombre, String dep, int exp, double base, double tarifaPorHora, double bonoRiesgo) {
        super(id, nombre, dep, exp, base);
        this.tarifaPorHora = tarifaPorHora;
        this.bonoRiesgo = bonoRiesgo;
    }

    public void setHorasCirugia(int horas) {
        this.horasCirugia = horas;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + (horasCirugia * tarifaPorHora) + bonoRiesgo;
    }

    public double getTarifaPorHora() {
        return tarifaPorHora;
    }

    public double getBonoRiesgo() {
        return bonoRiesgo;
    }
}
