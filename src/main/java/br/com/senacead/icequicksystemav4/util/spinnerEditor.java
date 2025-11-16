package br.com.senacead.icequicksystemav4.util;

import java.awt.Component;
import javax.swing.AbstractCellEditor;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.TableCellEditor;

/**
 * Editor personalizado para células de JTable que utilizam JSpinner numérico.
 */
public class spinnerEditor extends AbstractCellEditor implements TableCellEditor {

    private final JSpinner spinner;

    public spinnerEditor(int min, int max) {
        spinner = new JSpinner(new SpinnerNumberModel(min, min, max, 1));
    }

    @Override
    public Object getCellEditorValue() {
        return spinner.getValue();
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable table, Object value, boolean isSelected, int row, int column) {
        if (value instanceof Number) {
            spinner.setValue(((Number) value).intValue());
        } else {
            try {
                spinner.setValue(Integer.parseInt(String.valueOf(value)));
            } catch (Exception ignored) {
                spinner.setValue(1);
            }
        }
        return spinner;
    }

}
