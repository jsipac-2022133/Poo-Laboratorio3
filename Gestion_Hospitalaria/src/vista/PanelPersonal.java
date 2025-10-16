package vista;

import javax.swing.*;
import java.awt.*;

public class PanelPersonal extends JPanel {

    public JTextField campoId, campoNombre, campoDepartamento, campoExperiencia, campoSalario, campoExtra1, campoExtra2;
    public JComboBox<String> comboTipo;
    public JButton botonGuardar;
    public JTextArea areaRegistro;
    public JLabel etiquetaExtra1, etiquetaExtra2;

    public PanelPersonal() {
        setLayout(new BorderLayout(8, 8));
        JPanel formulario = new JPanel(new GridLayout(0, 2, 6, 6));
        formulario.setBorder(BorderFactory.createTitledBorder("Registrar trabajador médico"));

        campoId = new JTextField();
        campoNombre = new JTextField();
        campoDepartamento = new JTextField();
        campoExperiencia = new JTextField();
        campoSalario = new JTextField();
        campoExtra1 = new JTextField();
        campoExtra2 = new JTextField();

        comboTipo = new JComboBox<>(new String[]{"Doctor General", "Cirujano", "Enfermero", "Radiólogo"});

        etiquetaExtra1 = new JLabel("Extra 1:");
        etiquetaExtra2 = new JLabel("Extra 2:");

        formulario.add(new JLabel("ID:"));
        formulario.add(campoId);
        formulario.add(new JLabel("Nombre completo:"));
        formulario.add(campoNombre);
        formulario.add(new JLabel("Departamento:"));
        formulario.add(campoDepartamento);
        formulario.add(new JLabel("Años experiencia:"));
        formulario.add(campoExperiencia);
        formulario.add(new JLabel("Salario base:"));
        formulario.add(campoSalario);
        formulario.add(new JLabel("Tipo:"));
        formulario.add(comboTipo);
        formulario.add(etiquetaExtra1);
        formulario.add(campoExtra1);
        formulario.add(etiquetaExtra2);
        formulario.add(campoExtra2);

        botonGuardar = new JButton("Guardar trabajador");

        JPanel sur = new JPanel(new BorderLayout());
        areaRegistro = new JTextArea(8, 20);
        areaRegistro.setEditable(false);
        sur.add(new JScrollPane(areaRegistro), BorderLayout.CENTER);
        sur.add(botonGuardar, BorderLayout.SOUTH);

        add(formulario, BorderLayout.NORTH);
        add(sur, BorderLayout.CENTER);

        
        comboTipo.addActionListener(e -> actualizarEtiquetas());
        actualizarEtiquetas();
    }

    private void actualizarEtiquetas() {
        String tipo = (String) comboTipo.getSelectedItem();
        if ("Doctor General".equals(tipo)) {
            etiquetaExtra1.setText("Tarifa por consulta:");
            etiquetaExtra2.setText("(no usado)");
            campoExtra2.setEnabled(false);
            campoExtra2.setText("");
            campoExtra1.setEnabled(true);
        } else if ("Cirujano".equals(tipo)) {
            etiquetaExtra1.setText("Tarifa por hora:");
            etiquetaExtra2.setText("Bono por riesgo:");
            campoExtra2.setEnabled(true);
            campoExtra1.setEnabled(true);
        } else if ("Enfermero".equals(tipo)) {
            etiquetaExtra1.setText("Turno nocturno (sí/no):");
            etiquetaExtra2.setText("(no usado)");
            campoExtra2.setEnabled(false);
            campoExtra2.setText("");
            campoExtra1.setEnabled(true);
        } else if ("Radiólogo".equals(tipo)) {
            etiquetaExtra1.setText("Tarifa por estudio:");
            etiquetaExtra2.setText("(no usado)");
            campoExtra2.setEnabled(false);
            campoExtra2.setText("");
            campoExtra1.setEnabled(true);
        }
    }
}
