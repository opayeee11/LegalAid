package com.legalaid.ui;

import com.legalaid.dao.LegalIssueDAO;
import com.legalaid.dao.QueryHistoryDAO;
import com.legalaid.model.LegalIssue;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class LegalPanel extends JPanel {
    private JTextField searchField;
    private JPanel resultsPanel;
    private LegalIssueDAO legalDAO = new LegalIssueDAO();
    private QueryHistoryDAO historyDAO = new QueryHistoryDAO();

    public LegalPanel() {
        Font bangla = MainFrame.getBanglaFont(14, Font.PLAIN);
        Font banglaBold = MainFrame.getBanglaFont(14, Font.BOLD);

        setLayout(new BorderLayout(0, 0));
        setBackground(new Color(245, 248, 252));

        JPanel searchBar = new JPanel(new BorderLayout(12, 0));
        searchBar.setBackground(Color.WHITE);
        searchBar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 228, 240)),
            BorderFactory.createEmptyBorder(16, 20, 16, 20)
        ));

        JLabel label = new JLabel("Describe Your Legal Problem");
        label.setFont(banglaBold);
        label.setForeground(new Color(30, 60, 100));

        searchField = new JTextField();
        searchField.setFont(bangla);
        searchField.setPreferredSize(new Dimension(0, 40));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 215, 235), 1, true),
            BorderFactory.createEmptyBorder(4, 12, 4, 12)
        ));

        JButton btn = new JButton("Get Advice") {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                Color c = new Color(160, 50, 0);
                g2.setColor(getModel().isPressed() ? c.darker() :
                    getModel().isRollover() ? c.brighter() : c);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                super.paintComponent(g);
            }
        };
        btn.setFont(banglaBold);
        btn.setForeground(Color.WHITE);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(140, 40));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JPanel inputRow = new JPanel(new BorderLayout(10, 0));
        inputRow.setBackground(Color.WHITE);
        inputRow.add(searchField, BorderLayout.CENTER);
        inputRow.add(btn, BorderLayout.EAST);

        searchBar.add(label, BorderLayout.NORTH);
        searchBar.add(inputRow, BorderLayout.CENTER);
        add(searchBar, BorderLayout.NORTH);

        resultsPanel = new JPanel();
        resultsPanel.setLayout(new BoxLayout(resultsPanel, BoxLayout.Y_AXIS));
        resultsPanel.setBackground(new Color(245, 248, 252));
        resultsPanel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel placeholder = new JLabel("Type your problem above to get legal advice.");
        placeholder.setFont(bangla);
        placeholder.setForeground(new Color(150, 170, 200));
        placeholder.setAlignmentX(Component.LEFT_ALIGNMENT);
        resultsPanel.add(placeholder);

        JScrollPane scroll = new JScrollPane(resultsPanel);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);

        btn.addActionListener(e -> doSearch());
        searchField.addActionListener(e -> doSearch());
    }

    private void doSearch() {
        String q = searchField.getText().trim();
        if (q.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please describe your problem.");
            return;
        }
        List<LegalIssue> res = legalDAO.searchByKeyword(q);
        historyDAO.saveQuery(q, "Legal Advice", !res.isEmpty());
        render(res, q);
    }

    private void render(List<LegalIssue> list, String query) {
        resultsPanel.removeAll();
        Font bangla = MainFrame.getBanglaFont(14, Font.PLAIN);
        Font banglaBold = MainFrame.getBanglaFont(14, Font.BOLD);
        Font banglaSmall = MainFrame.getBanglaFont(12, Font.PLAIN);

        if (list.isEmpty()) {
            JPanel card = makeCard(new Color(180, 60, 0));
            JLabel t = new JLabel("No direct advice found for: " + query);
            t.setFont(banglaBold); t.setForeground(new Color(20,50,90));
            JLabel b = new JLabel("<html>• Contact a local lawyer<br>" +
                "• Visit District Legal Aid Committee<br>" +
                "• National Legal Aid Hotline: <b>16430</b></html>");
            b.setFont(bangla); b.setForeground(new Color(60,80,110));
            card.add(t, BorderLayout.NORTH);
            card.add(b, BorderLayout.CENTER);
            resultsPanel.add(card);
        } else {
            for (LegalIssue issue : list) {
                JPanel card = makeCard(new Color(180, 60, 0));

                JLabel typeLabel = new JLabel("  " + issue.getIssueType() + "  ") {
                    protected void paintComponent(Graphics g) {
                        Graphics2D g2 = (Graphics2D) g;
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(new Color(160, 50, 0));
                        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                        super.paintComponent(g);
                    }
                };
                typeLabel.setFont(MainFrame.getBanglaFont(12, Font.BOLD));
                typeLabel.setForeground(Color.WHITE);
                typeLabel.setOpaque(false);

                JPanel topRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
                topRow.setOpaque(false);
                topRow.add(typeLabel);

                String body = "<html><body style='width:600px'>" +
                    "<b>What To Do:</b><br>" + issue.getSuggestion().replace("\n","<br>") +
                    "<br><br><b>Relevant Law:</b> " + issue.getRelevantLaw() +
                    "<br><b>Where To Go:</b> " + issue.getContactAuthority() +
                    "</body></html>";
                JLabel bodyLabel = new JLabel(body);
                bodyLabel.setFont(bangla);
                bodyLabel.setForeground(new Color(40, 60, 90));

                card.add(topRow, BorderLayout.NORTH);
                card.add(bodyLabel, BorderLayout.CENTER);

                resultsPanel.add(card);
                resultsPanel.add(Box.createVerticalStrut(10));
            }
        }
        resultsPanel.revalidate();
        resultsPanel.repaint();
    }

    private JPanel makeCard(Color accentColor) {
        JPanel card = new JPanel(new BorderLayout(0, 10)) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.setColor(accentColor);
                g2.fillRoundRect(0, 0, 5, getHeight(), 4, 4);
                g2.setColor(new Color(220, 232, 248));
                g2.setStroke(new BasicStroke(1));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 12, 12);
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 16));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 250));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        return card;
    }
}