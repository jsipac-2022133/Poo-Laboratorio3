package controlador;

import modelo.*;
import vista.*;

import javax.swing.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ControladorHospital {

    private VentanaPrincipal ventanaPrincipal;
    private PanelPersonal panelPersonal;
    private PanelCitas panelCitas;
    private PanelReportes panelReportes;

    private GestorPersonal gestorPersonal;
    private GestorCitas gestorCitas;

    private SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public ControladorHospital() {
        gestorPersonal = new GestorPersonal();
        gestorCitas = new GestorCitas();

        panelPersonal = new PanelPersonal();
        panelCitas = new PanelCitas();
        panelReportes = new PanelReportes();

        ventanaPrincipal = new VentanaPrincipal(panelPersonal, panelCitas, panelReportes);

        conectarEventos();
    }

    private void conectarEventos() {

        panelPersonal.botonGuardar.addActionListener(e -> {
            try {
                int id = Integer.parseInt(panelPersonal.campoId.getText().trim());
                String nombre = panelPersonal.campoNombre.getText().trim();
                String departamento = panelPersonal.campoDepartamento.getText().trim();
                int exp = Integer.parseInt(panelPersonal.campoExperiencia.getText().trim());
                double base = Double.parseDouble(panelPersonal.campoSalario.getText().trim());
                String tipo = (String) panelPersonal.comboTipo.getSelectedItem();
                String extra1 = panelPersonal.campoExtra1.getText().trim();

                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(panelPersonal, "Nombre requerido");
                    return;
                }

                TrabajadorMedico t = null;
                switch (tipo) {
                    case "Doctor General":
                        double tarifa = extra1.isEmpty() ? 0.0 : Double.parseDouble(extra1);
                        t = new DoctorGeneral(id, nombre, departamento, exp, base, tarifa);
                        break;
                    case "Cirujano":
                        double tarifaHora = extra1.isEmpty() ? 0.0 : Double.parseDouble(extra1);
                        double bono = panelPersonal.campoExtra2.getText().trim().isEmpty() ? 0.0 : Double.parseDouble(panelPersonal.campoExtra2.getText().trim());
                        t = new Cirujano(id, nombre, departamento, exp, base, tarifaHora, bono);
                        break;
                    case "Enfermero":
                        boolean turnoN = "si".equalsIgnoreCase(extra1) || "true".equalsIgnoreCase(extra1);
                        t = new Enfermero(id, nombre, departamento, exp, base, turnoN);
                        break;
                    case "Radiólogo":
                        double tarifaEst = extra1.isEmpty() ? 0.0 : Double.parseDouble(extra1);
                        t = new Radiologo(id, nombre, departamento, exp, base, tarifaEst);
                        break;
                    default:
                        JOptionPane.showMessageDialog(panelPersonal, "Tipo desconocido");
                        return;
                }

                gestorPersonal.agregar(t);
                panelPersonal.areaRegistro.append(t.toString() + "\n");
                JOptionPane.showMessageDialog(panelPersonal, "Trabajador agregado correctamente.");
                limpiarCamposPersonal();

                panelCitas.actualizarComboMedicos(gestorPersonal.getPersonal());

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panelPersonal, "Formato numérico inválido: " + ex.getMessage());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(panelPersonal, "Error: " + ex.getMessage());
            }
        });

        panelCitas.botonCrearCita.addActionListener(e -> {
            try {
                int idCita = Integer.parseInt(panelCitas.campoIdCita.getText().trim());
                String paciente = panelCitas.campoPaciente.getText().trim();
                String medicoSel = (String) panelCitas.comboMedico.getSelectedItem();
                Date fecha = (Date) panelCitas.selectorFechaHora.getValue();
                String tipo = panelCitas.campoTipo.getText().trim();

                if (paciente.isEmpty() || medicoSel == null || tipo.isEmpty()) {
                    JOptionPane.showMessageDialog(panelCitas, "Complete todos los campos requeridos.");
                    return;
                }

                int idMed = Integer.parseInt(medicoSel.split(" - ")[0]);
                TrabajadorMedico medico = gestorPersonal.buscarPorId(idMed);
                if (medico == null) {
                    JOptionPane.showMessageDialog(panelCitas, "Médico no encontrado.");
                    return;
                }

                CitaMedica cita = new CitaMedica(idCita, paciente, medico, fecha, tipo);
                gestorCitas.agregar(cita);
                JOptionPane.showMessageDialog(panelCitas, "Cita creada: " + cita.getIdCita() + " - " + paciente + " - " + formatoFecha.format(fecha));
                rellenarTablaCitas();
                limpiarCamposCita();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panelCitas, "ID debe ser numérico.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(panelCitas, "Error creando cita: " + ex.getMessage());
            }
        });

        panelCitas.botonCambiarEstado.addActionListener(e -> {
            int fila = panelCitas.tablaCitas.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(panelCitas, "Seleccione una cita en la tabla.");
                return;
            }
            try {
                int id = Integer.parseInt(panelCitas.modeloTabla.getValueAt(fila, 0).toString());
                String nuevo = (String) panelCitas.comboEstado.getSelectedItem();
                CitaMedica c = gestorCitas.buscarPorId(id);
                if (c != null) {
                    c.setEstado(nuevo);
                    JOptionPane.showMessageDialog(panelCitas, "Estado actualizado.");
                    rellenarTablaCitas();
                } else {
                    JOptionPane.showMessageDialog(panelCitas, "Cita no encontrada.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(panelCitas, "Error: " + ex.getMessage());
            }
        });

        panelCitas.botonRefrescar.addActionListener(e -> rellenarTablaCitas());

        panelReportes.botonNominaTotal.addActionListener(e -> {
            panelReportes.limpiarTabla();
            panelReportes.modeloTabla.setColumnIdentifiers(new Object[]{"Concepto", "Valor"});
            double total = gestorPersonal.calcularNominaTotal();
            panelReportes.modeloTabla.addRow(new Object[]{"Nómina total", String.format("%.2f", total)});
        });

        panelReportes.botonListarPersonal.addActionListener(e -> {
            panelReportes.limpiarTabla();
            panelReportes.modeloTabla.setColumnIdentifiers(new Object[]{"ID", "Nombre", "Tipo", "Departamento", "Salario estimado"});
            for (TrabajadorMedico t : gestorPersonal.getPersonal()) {
                panelReportes.modeloTabla.addRow(new Object[]{
                    t.getIdEmpleado(), t.getNombreCompleto(), t.getClass().getSimpleName(), t.getDepartamento(), String.format("%.2f", t.calcularSalario())
                });
            }
        });

        panelReportes.botonListarCitas.addActionListener(e -> {
            panelReportes.limpiarTabla();
            panelReportes.modeloTabla.setColumnIdentifiers(new Object[]{"ID", "Paciente", "Médico", "Fecha", "Tipo", "Estado"});
            for (CitaMedica c : gestorCitas.getCitas()) {
                panelReportes.modeloTabla.addRow(new Object[]{
                    c.getIdCita(), c.getNombrePaciente(), c.getTrabajadorAsignado().getNombreCompleto(), c.fechaFormateada(), c.getTipoCita(), c.getEstado()
                });
            }
        });
    }

    private void limpiarCamposPersonal() {
        panelPersonal.campoId.setText("");
        panelPersonal.campoNombre.setText("");
        panelPersonal.campoDepartamento.setText("");
        panelPersonal.campoExperiencia.setText("");
        panelPersonal.campoSalario.setText("");
        panelPersonal.campoExtra1.setText("");
        panelPersonal.campoExtra2.setText("");
    }

    private void limpiarCamposCita() {
        panelCitas.campoIdCita.setText("");
        panelCitas.campoPaciente.setText("");
        panelCitas.campoTipo.setText("");
    }

    private void rellenarTablaCitas() {
        panelCitas.limpiarTabla();
        for (CitaMedica c : gestorCitas.getCitas()) {
            panelCitas.modeloTabla.addRow(new Object[]{
                c.getIdCita(),
                c.getNombrePaciente(),
                c.getTrabajadorAsignado().getNombreCompleto(),
                c.fechaFormateada(),
                c.getTipoCita(),
                c.getEstado()
            });
        }
    }

    public void mostrar() {

        panelCitas.actualizarComboMedicos(gestorPersonal.getPersonal());
        ventanaPrincipal.setVisible(true);
    }
}
