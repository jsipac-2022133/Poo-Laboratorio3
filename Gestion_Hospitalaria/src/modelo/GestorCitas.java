package modelo;

import java.util.ArrayList;
import java.util.List;

public class GestorCitas {

    private List<CitaMedica> citas = new ArrayList<>();

    public void agregar(CitaMedica c) {
        citas.add(c);
    }

    public List<CitaMedica> getCitas() {
        return citas;
    }

    public CitaMedica buscarPorId(int id) {
        return citas.stream().filter(c -> c.getIdCita() == id).findFirst().orElse(null);
    }
}
