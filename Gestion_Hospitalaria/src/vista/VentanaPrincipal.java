package vista;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private JTabbedPane pestañas;
    private PanelPersonal panelPersonal;
    private PanelCitas panelCitas;
    private PanelReportes panelReportes;

    public VentanaPrincipal(PanelPersonal panelPersonal, PanelCitas panelCitas, PanelReportes panelReportes) {
        super("Sistema Integral de Gestión Hospitalaria");
        this.panelPersonal = panelPersonal;
        this.panelCitas = panelCitas;
        this.panelReportes = panelReportes;

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);

        pestañas = new JTabbedPane();
        pestañas.addTab("Personal", panelPersonal);
        pestañas.addTab("Citas", panelCitas);
        pestañas.addTab("Reportes", panelReportes);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(pestañas, BorderLayout.CENTER);
    }

    public PanelPersonal getPanelPersonal() {
        return panelPersonal;
    }

    public PanelCitas getPanelCitas() {
        return panelCitas;
    }

    public PanelReportes getPanelReportes() {
        return panelReportes;
    }
}
