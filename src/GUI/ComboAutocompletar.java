/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

/**
 *
 * @author liz-elena
 */

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class ComboAutocompletar extends JComboBox<String> {

    private final List<String> elementosOriginales = new ArrayList<>();
    private boolean actualizando = false;

    public ComboAutocompletar() {
    super();
    setEditable(true);

    JTextField editor = (JTextField) getEditor().getEditorComponent();

    // Listener de escritura
    editor.getDocument().addDocumentListener(new DocumentListener() {
        @Override public void insertUpdate(DocumentEvent e) { filtrar(); }
        @Override public void removeUpdate(DocumentEvent e) { filtrar(); }
        @Override public void changedUpdate(DocumentEvent e) { filtrar(); }
    });

    // Listener de teclas (Enter y Escape)
    editor.addKeyListener(new KeyAdapter() {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                hidePopup();
            }
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
    Object item = getSelectedItem();
    if (item != null) {
        editor.setText(item.toString());   // completa con el seleccionado
        setSelectedItem(item);             // lo deja fijo en el combo
        hidePopup();                       // cierra el menú de sugerencias
    }
}
        }
    });
    
    

}


    public void cargarDatos(List<String> datos) {
        elementosOriginales.clear();
        if (datos != null) {
            elementosOriginales.addAll(datos);
        }
        actualizarModelo(elementosOriginales);
    }

    public void cargarDatos(String[] datos) {
        elementosOriginales.clear();
        if (datos != null) {
            for (String d : datos) {
                elementosOriginales.add(d);
            }
        }
        actualizarModelo(elementosOriginales);
    }

    public String obtenerSeleccion() {
        Object item = getEditor().getItem();
        return item == null ? "" : item.toString().trim();
    }

    public void limpiarSeleccion() {
        actualizando = true;
        setSelectedItem(null);
        ((JTextField) getEditor().getEditorComponent()).setText("");
        hidePopup();
        actualizando = false;
    }

    private void actualizarModelo(List<String> datos) {
        actualizando = true;
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        for (String dato : datos) {
            modelo.addElement(dato);
        }
        setModel(modelo);
        setSelectedItem(null);
        actualizando = false;
    }
private void filtrar() {
    if (actualizando) return;

    JTextField editor = (JTextField) getEditor().getEditorComponent();
    String texto = editor.getText();
    String filtro = texto == null ? "" : texto.trim().toLowerCase();

    actualizando = true;

    // Usamos invokeLater para que la actualización ocurra fuera de la notificación
    SwingUtilities.invokeLater(() -> {
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        for (String dato : elementosOriginales) {
            if (dato.toLowerCase().contains(filtro)) {
                modelo.addElement(dato);
            }
        }

        setModel(modelo);

        // restaurar el texto del editor
       editor.setText(texto);
       editor.setCaretPosition(texto.length());

        if (!filtro.isEmpty() && getItemCount() > 0) {
            showPopup();
        } else {
            hidePopup();
        }

        actualizando = false;
    });
}

}