package Ejercicio1.controlador;

import Ejercicio1.modelo.Conversor;
import Ejercicio1.vista.Vista2;

import javax.swing.*;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class Controlador {
    private final Conversor model;
    private final Vista2 view;
    private final DecimalFormat df;

    public Controlador(Conversor model, Vista2 view) {
        this.model = model;
        this.view = view;

        DecimalFormatSymbols sym = new DecimalFormatSymbols(new Locale("es", "AR"));
        sym.setDecimalSeparator(',');
        sym.setGroupingSeparator('.');
        df = new DecimalFormat("#,##0.##", sym);

        initListeners();
    }

    private void initListeners() {
        view.btnConvertir.addActionListener(e -> convertir());
        view.txtEntrada.addActionListener(e -> convertir());
    }

    private void convertir() {
        try {
            double valor = parseNumero(view.txtEntrada.getText());
            int idx = view.cboSeleccion.getSelectedIndex();

            double res = (idx == 0)
                    ? model.celsiusAFahrenheit(valor)
                    : model.fahrenheitACelsius(valor);

            view.txtSalida.setText(df.format(res));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view,
                    "Ingresá un número válido (ej: 36.6 o 36,6).",
                    "Valor inválido",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private double parseNumero(String texto) {
        if (texto == null) throw new NumberFormatException();
        String t = texto.trim();
        if (t.isEmpty()) throw new NumberFormatException();

        t = t.replace(',', '.');
        return Double.parseDouble(t);
    }
    public class Main {
    public static void main(String[] args) {

        Conversor model = new Conversor();

        Vista2 view = new Vista2();

        Controlador controlador = new Controlador(model, view);

        controlador.mostrar();
    }
}

    public void mostrar() { view.setVisible(true); }
}
