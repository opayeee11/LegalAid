package com.legalaid.ui;

import com.legalaid.dao.QueryHistoryDAO;
import com.legalaid.dao.RightsDAO;
import com.legalaid.model.ConstitutionalRight;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.List;

public class RightsPanel extends JPanel {
    private JTextField searchField;
    private JPanel resultsPanel;
    private RightsDAO rightsDAO = new RightsDAO();
    private QueryHistoryDAO historyDAO = new QueryHistoryDAO();

    public RightsPanel() {
        Font bangla = MainFrame.getBanglaFont(14, Font.PLAIN);
        Font banglaBold = MainFrame.getBanglaFont(14, Font.BOLD);

        setLayout(new BorderLayout(0, 0));
        setBackground(new Color(245, 248, 252));

        // Search bar
        JPanel searchBar = new JPanel(new BorderLayout(12, 0));
        searchBar.setBackground(Color.WHITE);
        searchBar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 228, 240)),
            BorderFactory.createEmptyBorder(16, 20, 16, 20)
        ));

        JLabel searchIcon = new JLabel("Search Constitutional Rights");
        searchIcon.setFont(banglaBold);
        searchIcon.setForeground(new Color(30, 60, 100));

        searchField = new JTextField();
        searchField.setFont(bangla);
        searchField.setPreferredSize(new Dimension(0, 40));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 215, 235), 1, true),
            BorderFactory.createEmptyBorder(4, 12, 4, 12)
        ));
        searchField.putClientProperty("JTextField.placeholderText",
            "Type keyword...");

        JButton searchBtn = makeBtn("Search", new Color(0, 90, 160), bangla);
        JButton allBtn    = makeBtn("Show All", new Color(80, 100, 130), bangla);

        JPanel btnRow = new JPanel(new GridLayout(1, 2, 8, 0));
        btnRow.setBackground(Color.WHITE);
        btnRow.add(searchBtn);
        btnRow.add(allBtn);

        JPanel inputRow = new JPanel(new BorderLayout(10, 0));
        inputRow.setBackground(Color.WHITE);
        inputRow.add(searchField, BorderLayout.CENTER);
        inputRow.add(btnRow, BorderLayout.EAST);

        searchBar.add(searchIcon, BorderLayout.NORTH);
        searchBar.add(inputRow, BorderLayout.CENTER);
        add(searchBar, BorderLayout.NORTH);

        // Results
        resultsPanel = new JPanel();
        resultsPanel.setLayout(new BoxLayout(resultsPanel, BoxLayout.Y_AXIS));
        resultsPanel.setBackground(new Color(245, 248, 252));
        resultsPanel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JScrollPane scroll = new JScrollPane(resultsPanel);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setBackground(new Color(245, 248, 252));
        add(scroll, BorderLayout.CENTER);

        searchBtn.addActionListener(e -> doSearch());
        allBtn.addActionListener(e -> showAll());
        searchField.addActionListener(e -> doSearch());
        showAll();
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
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(110, 40));
        return b;
    }

    private void doSearch() {
        String q = searchField.getText().trim();
        if (q.isEmpty()) { showAll(); return; }
        List<ConstitutionalRight> res = rightsDAO.searchByKeyword(q);
        historyDAO.saveQuery(q, "Constitutional Rights", !res.isEmpty());
        render(res);
    }

    private void showAll() { render(rightsDAO.getAll()); }

    private void render(List<ConstitutionalRight> list) {
        resultsPanel.removeAll();
        Font bangla = MainFrame.getBanglaFont(14, Font.PLAIN);
        Font banglaBold = MainFrame.getBanglaFont(14, Font.BOLD);
        Font banglaSmall = MainFrame.getBanglaFont(12, Font.PLAIN);

        if (list.isEmpty()) {
            JLabel empty = new JLabel("No results found. Try a different keyword.");
            empty.setFont(bangla);
            empty.setForeground(new Color(120, 140, 170));
            empty.setAlignmentX(Component.LEFT_ALIGNMENT);
            resultsPanel.add(empty);
        } else {
            JLabel count = new JLabel("  " + list.size() + " Articles Found");
            count.setFont(banglaSmall);
            count.setForeground(new Color(100, 130, 170));
            count.setAlignmentX(Component.LEFT_ALIGNMENT);
            resultsPanel.add(count);
            resultsPanel.add(Box.createVerticalStrut(10));

            for (ConstitutionalRight r : list) {
                JPanel card = new JPanel(new BorderLayout(0, 8)) {
                    protected void paintComponent(Graphics g) {
                        super.paintComponent(g);
                        Graphics2D g2 = (Graphics2D) g;
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(Color.WHITE);
                        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                        g2.setColor(new Color(0, 90, 160));
                        g2.fillRoundRect(0, 0, 5, getHeight(), 4, 4);
                        g2.setColor(new Color(220, 232, 248));
                        g2.setStroke(new BasicStroke(1));
                        g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 12, 12);
                    }
                };
                card.setOpaque(false);
                card.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 16));
                card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 160));
                card.setAlignmentX(Component.LEFT_ALIGNMENT);

                // Article badge + title
                JPanel topRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
                topRow.setOpaque(false);

                JLabel badge = new JLabel("  " + r.getArticleNumber() + "  ") {
                    protected void paintComponent(Graphics g) {
                        Graphics2D g2 = (Graphics2D) g;
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(new Color(0, 90, 160));
                        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                        super.paintComponent(g);
                    }
                };
                badge.setFont(MainFrame.getBanglaFont(12, Font.BOLD));
                badge.setForeground(Color.WHITE);
                badge.setOpaque(false);

                JLabel titleLabel = new JLabel(r.getTitle());
                titleLabel.setFont(banglaBold);
                titleLabel.setForeground(new Color(20, 50, 90));

                topRow.add(badge);
                topRow.add(titleLabel);

                JLabel desc = new JLabel("<html><body style='width:600px'>" +
                    r.getDescription() + "</body></html>");
                desc.setFont(bangla);
                desc.setForeground(new Color(60, 80, 110));

                JLabel catLabel = new JLabel("Category: " + r.getCategory());
                catLabel.setFont(banglaSmall);
                catLabel.setForeground(new Color(120, 150, 190));

                card.add(topRow, BorderLayout.NORTH);
                card.add(desc, BorderLayout.CENTER);
                card.add(catLabel, BorderLayout.SOUTH);

                resultsPanel.add(card);
                resultsPanel.add(Box.createVerticalStrut(10));
            }
        }
        resultsPanel.revalidate();
        resultsPanel.repaint();
    }
}