/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package fungsi;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author Owner
 */
public class WarnaTablePengingatMonitoring extends DefaultTableCellRenderer {
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column){
        Component component = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        if (row % 2 == 1){
            component.setBackground(new Color(255,244,244));
            component.setForeground(new Color(50,50,50));
        }else{
            component.setBackground(new Color(255,255,255));
            component.setForeground(new Color(50,50,50));
        }
        if(table.getValueAt(row,table.getColumnCount()-1).toString().startsWith("Terlambat")){
            component.setBackground(new Color(246,213,207));
            component.setForeground(new Color(138,42,28));
        }else if(table.getValueAt(row,table.getColumnCount()-1).toString().equals("Jatuh tempo hari ini")||table.getValueAt(row,table.getColumnCount()-1).toString().equals("Jatuh tempo besok")){
            component.setBackground(new Color(251,238,196));
            component.setForeground(new Color(107,84,16));
        }
        return component;
    }

}
