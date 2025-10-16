package modelo;

import java.text.SimpleDateFormat;
import java.util.Date;

public class CitaMedica {

    private int idCita;
    private String nombrePaciente;
    private TrabajadorMedico trabajadorAsignado;
    private Date fechaHora;
    private String tipoCita;
    private String estado;

    public CitaMedica(int idCita, String nombrePaciente, TrabajadorMedico trabajadorAsignado, Date fechaHora, String tipoCita) {
        this.idCita = idCita;
        this.nombrePaciente = nombrePaciente;
        this.trabajadorAsignado = trabajadorAsignado;
        this.fechaHora = fechaHora;
        this.tipoCita = tipoCita;
        this.estado = "PROGRAMADA";
    }

    public int getIdCita() {
        return idCita;
    }

    public String getNombrePaciente() {
        return nombrePaciente;
    }

    public TrabajadorMedico getTrabajadorAsignado() {
        return trabajadorAsignado;
    }

    public Date getFechaHora() {
        return fechaHora;
    }

    public String getTipoCita() {
        return tipoCita;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setFechaHora(Date fechaHora) {
        this.fechaHora = fechaHora;
    }

    public void setTrabajadorAsignado(TrabajadorMedico t) {
        this.trabajadorAsignado = t;
    }

    public String fechaFormateada() {
        SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        return f.format(fechaHora);
    }
}
