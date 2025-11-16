package br.com.senacead.icequicksystemav4.util;

import java.awt.Component;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.TableCellRenderer;

/**
 * Renderer personalizado para exibir valores numéricos como JSpinner em JTable.
 */
public class spinnerRenderer extends JSpinner implements TableCellRenderer {

    public spinnerRenderer(int min, int max) {
        super(new SpinnerNumberModel(1, min, max, 1));
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        if (value instanceof Number) {
            setValue(((Number) value).intValue());
        }
        return this;
    }
}
