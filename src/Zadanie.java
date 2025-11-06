import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Zadanie extends JFrame {
    private final TaskTableModel model;
    private final JTable table;

    public Zadanie() {
        super("zadania do wykonania");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        model = new TaskTableModel();
        table = new JTable(model);
        table.setRowHeight(25);
        table.getColumnModel().getColumn(1).setCellRenderer(new StatusRenderer());
        table.getColumnModel().getColumn(2).setCellRenderer(new PriorityRenderer());

        JButton addBtn = new JButton("nowe");
        JButton removeBtn = new JButton("usun");

        addBtn.addActionListener(e -> addTask());
        removeBtn.addActionListener(e -> removeSelected());

        JPanel buttons = new JPanel(new GridLayout(2, 1, 5, 5));
        buttons.add(addBtn);
        buttons.add(removeBtn);

        add(new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                buttons,
                new JScrollPane(table)) {{
            setDividerLocation(250);
        }});
    }

    private void addTask() {
        String name = JOptionPane.showInputDialog(this, "nazwa");
        if (name == null || name.isBlank()) return;

        String[] priorities = {"niski", "sredni", "wysoki"};
        String pr = (String) JOptionPane.showInputDialog(this,
                "piorytet", "zadanie",
                JOptionPane.QUESTION_MESSAGE, null, priorities, priorities[1]);
        if (pr != null) model.addTask(new Task(name, false, pr));
    }

    private void removeSelected() {
        int[] rows = table.getSelectedRows();
        if (rows.length == 0) return;
        model.removeTasks(rows);
    }


class Task {
    String name, priority;
    boolean done;
    Task(String n, boolean d, String p) { name = n; done = d; priority = p; }
}

class TaskTableModel extends AbstractTableModel {
    private final java.util.List<Task> list = new ArrayList<>();
    private final String[] cols = {"nazwa", "zrobione", "priorytet"};

    public int getRowCount() { return list.size(); }
    public int getColumnCount() { return cols.length; }
    public String getColumnName(int c) { return cols[c]; }
    public Class<?> getColumnClass(int c) { return new Class[]{String.class, Boolean.class, String.class}[c]; }
    public boolean isCellEditable(int r, int c) { return c == 1; }

    public Object getValueAt(int r, int c) {
        Task t = list.get(r);
        return switch (c) {
            case 0 -> t.name;
            case 1 -> t.done;
            case 2 -> t.priority;
            default -> null;
        };
    }

    public void setValueAt(Object v, int r, int c) {
        if (c == 1) list.get(r).done = (Boolean) v;
        fireTableRowsUpdated(r, r);
    }

    void addTask(Task t) {
        list.add(t);
        fireTableRowsInserted(list.size()-1, list.size()-1);
    }

    void removeTasks(int[] rows) {
        Arrays.sort(rows);
        for (int i = rows.length - 1; i >= 0; i--) list.remove(rows[i]);
        fireTableDataChanged();
    }
}


class StatusRenderer extends DefaultTableCellRenderer {
    private final JCheckBox box = new JCheckBox();
    public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean f, int r, int c) {
        box.setSelected(Boolean.TRUE.equals(v));
        box.setHorizontalAlignment(CENTER);
        box.setBackground(sel ? t.getSelectionBackground() : t.getBackground());
        return box;
    }
}

class PriorityRenderer extends DefaultTableCellRenderer {
    public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean f, int r, int c) {
        Component comp = super.getTableCellRendererComponent(t, v, sel, f, r, c);
        if (!sel) {
            switch (String.valueOf(v)) {
                case "wysoki" -> comp.setBackground(Color.RED);

                default -> comp.setBackground(t.getBackground());
            }

        }
        setHorizontalAlignment(CENTER);
        return comp;
    }
}}
