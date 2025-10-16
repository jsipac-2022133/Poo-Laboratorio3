package principal;

import controlador.ControladorHospital;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ControladorHospital controlador = new ControladorHospital();
            controlador.mostrar();
        });
    }
}
