package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelReportes extends JPanel {

    public JButton botonNominaTotal, botonListarPersonal, botonListarCitas;
    public DefaultTableModel modeloTabla;
    public JTable tablaReportes;

    public PanelReportes() {
        setLayout(new BorderLayout(8, 8));
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        botonNominaTotal = new JButton("Calcular nómina total");
        botonListarPersonal = new JButton("Listar personal");
        botonListarCitas = new JButton("Listar citas");
        botones.add(botonNominaTotal);
        botones.add(botonListarPersonal);
        botones.add(botonListarCitas);

        modeloTabla = new DefaultTableModel();
        tablaReportes = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tablaReportes);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultados"));

        add(botones, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    public void limpiarTabla() {
        modeloTabla.setRowCount(0);
    }
}
