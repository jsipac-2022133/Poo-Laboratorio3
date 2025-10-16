package modelo;

import java.util.ArrayList;
import java.util.List;

public class GestorPersonal {

    private List<TrabajadorMedico> personal = new ArrayList<>();

    public void agregar(TrabajadorMedico t) {
        personal.add(t);
    }

    public List<TrabajadorMedico> getPersonal() {
        return personal;
    }

    public TrabajadorMedico buscarPorId(int id) {
        return personal.stream().filter(p -> p.getIdEmpleado() == id).findFirst().orElse(null);
    }

    public double calcularNominaTotal() {
        return personal.stream().mapToDouble(TrabajadorMedico::calcularSalario).sum();
    }
}
