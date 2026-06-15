package com.legalaid.ui;

import com.legalaid.dao.QueryHistoryDAO;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

public class HistoryPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private QueryHistoryDAO historyDAO = new QueryHistoryDAO();

    public HistoryPanel() {
        Font bangla = MainFrame.getBanglaFont(14, Font.PLAIN);
        Font banglaBold = MainFrame.getBanglaFont(14, Font.BOLD);

        setLayout(new BorderLayout(0, 0));
        setBackground(new Color(245, 248, 252));

        // Header bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        topBar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 228, 240)),
            BorderFactory.createEmptyBorder(14, 20, 14, 20)
        ));

        JLabel title = new JLabel("Search History");
        title.setFont(banglaBold);
        title.setForeground(new Color(30, 60, 100));

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        btnPanel.setBackground(Color.WHITE);

        JButton refresh = makeBtn("Refresh", new Color(0, 90, 160), bangla);
        JButton clear   = makeBtn("Clear All", new Color(160, 40, 0), bangla);

        refresh.addActionListener(e -> load());
        clear.addActionListener(e -> {
            int ok = JOptionPane.showConfirmDialog(this,
                "Delete all search history?", "Confirm",
                JOptionPane.YES_NO_OPTION);
            if (ok == JOptionPane.YES_OPTION) {
                historyDAO.clearHistory();
                load();
            }
        });

        btnPanel.add(refresh);
        btnPanel.add(clear);
        topBar.add(title, BorderLayout.WEST);
        topBar.add(btnPanel, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        // Table
        String[] cols = {"Search Query", "Type", "Result", "Time"};
        model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        table = new JTable(model) {
            public Component prepareRenderer(TableCellRenderer r, int row, int col) {
                Component c = super.prepareRenderer(r, row, col);
                if (!isRowSelected(row)) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 251, 255));
                }
                return c;
            }
        };

        table.setFont(bangla);
        table.setRowHeight(36);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(new Color(0, 90, 160, 60));
        table.setSelectionForeground(new Color(20, 50, 90));

        JTableHeader header = table.getTableHeader();
        header.setFont(banglaBold);
        header.setBackground(new Color(0, 60, 120));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 40));
        header.setBorder(null);

        // Column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(300);
        table.getColumnModel().getColumn(1).setPreferredWidth(180);
        table.getColumnModel().getColumn(2).setPreferredWidth(120);
        table.getColumnModel().getColumn(3).setPreferredWidth(180);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        scroll.setBackground(new Color(245, 248, 252));
        scroll.getViewport().setBackground(new Color(245, 248, 252));
        add(scroll, BorderLayout.CENTER);

        load();
    }

    private JButton makeBtn(String text, Color bg, Font f) {
        JButton b = new JButton(text) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isPressed() ? bg.darker() :
                    getModel().isRollover() ? bg.brighter() : bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                super.paintComponent(g);
            }
        };
        b.setFont(f);
        b.setForeground(Color.WHITE);
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setPreferredSize(new Dimension(110, 34));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public void load() {
        model.setRowCount(0);
        List<String[]> history = historyDAO.getHistory();
        for (String[] row : history) model.addRow(row);
    }
}