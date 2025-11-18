/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio2.Controlador;
import Ejercicio2.modelo.Tarea;
import Ejercicio2.vista.frmGestorTareas;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

public class ControladorTareas {

    private final frmGestorTareas vista;
    private final DefaultListModel<Tarea> modeloLista;

    public ControladorTareas(frmGestorTareas vista) {
        this.vista = vista;

        this.modeloLista = new DefaultListModel<>();
        this.vista.lstTareas.setModel(modeloLista);

        this.vista.btnAgregar.addActionListener(e -> agregarTarea());
        this.vista.btnCompletar.addActionListener(e -> marcarCompletada());
        this.vista.txtTarea.addActionListener(e -> agregarTarea()); // Enter
    }

    private void agregarTarea() {
        String nombre = vista.txtTarea.getText().trim();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(vista,
                    "Ingresá un nombre de tarea.",
                    "Campo vacío",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Tarea t = new Tarea(nombre);
        modeloLista.addElement(t);
        vista.txtTarea.setText("");
        vista.txtTarea.requestFocus();
    }

    private void marcarCompletada() {
        int idx = vista.lstTareas.getSelectedIndex();

        if (idx == -1) {
            JOptionPane.showMessageDialog(vista,
                    "Seleccioná una tarea de la lista.",
                    "Nada seleccionado",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Tarea t = modeloLista.getElementAt(idx);
        t.setCompletada(true);
        modeloLista.setElementAt(t, idx);
    }

    public void mostrar() {
        vista.setVisible(true);
    }
}
