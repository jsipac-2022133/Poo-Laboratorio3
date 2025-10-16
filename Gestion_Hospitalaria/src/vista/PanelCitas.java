package vista;

import modelo.TrabajadorMedico;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Date;
import java.util.List;

public class PanelCitas extends JPanel {

    public JTextField campoIdCita, campoPaciente, campoTipo;
    public JComboBox<String> comboMedico, comboEstado;
    public JButton botonCrearCita, botonCambiarEstado, botonRefrescar;
    public DefaultTableModel modeloTabla;
    public JTable tablaCitas;
    public JSpinner selectorFechaHora;

    public PanelCitas() {
        setLayout(new BorderLayout(8, 8));

        JPanel formulario = new JPanel(new GridLayout(0, 2, 6, 6));
        formulario.setBorder(BorderFactory.createTitledBorder("Crear nueva cita"));

        campoIdCita = new JTextField();
        campoPaciente = new JTextField();
        comboMedico = new JComboBox<>();
        campoTipo = new JTextField();

        selectorFechaHora = new JSpinner(new SpinnerDateModel(new Date(), null, null, java.util.Calendar.MINUTE));
        JSpinner.DateEditor editor = new JSpinner.DateEditor(selectorFechaHora, "dd/MM/yyyy HH:mm");
        selectorFechaHora.setEditor(editor);

        botonCrearCita = new JButton("Crear cita");

        formulario.add(new JLabel("ID cita (número):"));
        formulario.add(campoIdCita);
        formulario.add(new JLabel("Paciente:"));
        formulario.add(campoPaciente);
        formulario.add(new JLabel("Médico (ID - Nombre):"));
        formulario.add(comboMedico);
        formulario.add(new JLabel("Fecha y hora:"));
        formulario.add(selectorFechaHora);
        formulario.add(new JLabel("Tipo de cita:"));
        formulario.add(campoTipo);
        formulario.add(new JLabel(""));
        formulario.add(botonCrearCita);

        modeloTabla = new DefaultTableModel(new Object[]{"ID", "Paciente", "Médico", "Fecha", "Tipo", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaCitas = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tablaCitas);
        scroll.setBorder(BorderFactory.createTitledBorder("Citas"));

        JPanel acciones = new JPanel(new GridLayout(0, 1, 6, 6));
        comboEstado = new JComboBox<>(new String[]{"PROGRAMADA", "CONFIRMADA", "EN_PROGRESO", "COMPLETADA", "CANCELADA", "REAGENDADA"});
        botonCambiarEstado = new JButton("Cambiar estado de selección");
        botonRefrescar = new JButton("Refrescar lista");

        acciones.add(new JLabel("Nuevo estado:"));
        acciones.add(comboEstado);
        acciones.add(botonCambiarEstado);
        acciones.add(botonRefrescar);

        add(formulario, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(acciones, BorderLayout.EAST);
    }

    public void actualizarComboMedicos(List<TrabajadorMedico> lista) {
        comboMedico.removeAllItems();
        for (TrabajadorMedico t : lista) {
            comboMedico.addItem(t.getIdEmpleado() + " - " + t.getNombreCompleto());
        }
    }

    public void limpiarTabla() {
        modeloTabla.setRowCount(0);
    }
}
