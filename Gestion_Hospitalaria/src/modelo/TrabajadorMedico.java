package modelo;

public abstract class TrabajadorMedico {

    private int idEmpleado;
    private String nombreCompleto;
    private String departamento;
    private int añosExperiencia;
    private double salarioBase;

    public TrabajadorMedico(int idEmpleado, String nombreCompleto, String departamento, int añosExperiencia, double salarioBase) {
        this.idEmpleado = idEmpleado;
        this.nombreCompleto = nombreCompleto;
        this.departamento = departamento;
        this.añosExperiencia = añosExperiencia;
        this.salarioBase = salarioBase;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getDepartamento() {
        return departamento;
    }

    public int getAñosExperiencia() {
        return añosExperiencia;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public abstract double calcularSalario();

    @Override
    public String toString() {
        return idEmpleado + " - " + nombreCompleto + " (" + getClass().getSimpleName() + ")";
    }
}
