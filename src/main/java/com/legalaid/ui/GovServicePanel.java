package com.legalaid.ui;

import com.legalaid.dao.GovServiceDAO;
import com.legalaid.model.GovService;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.List;

public class GovServicePanel extends JPanel {
    private JList<String> serviceList;
    private JPanel detailPanel;
    private List<GovService> services;

    public GovServicePanel() {
        Font bangla = MainFrame.getBanglaFont(14, Font.PLAIN);
        Font banglaBold = MainFrame.getBanglaFont(14, Font.BOLD);

        setLayout(new BorderLayout(0, 0));
        setBackground(new Color(245, 248, 252));

        services = new GovServiceDAO().getAll();
        String[] names = services.stream()
                .map(GovService::getServiceName).toArray(String[]::new);

        // Sidebar
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(Color.WHITE);
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1,
            new Color(220, 228, 240)));
        sidebar.setPreferredSize(new Dimension(220, 0));

        JLabel sideTitle = new JLabel("  Services");
        sideTitle.setFont(banglaBold);
        sideTitle.setForeground(Color.WHITE);
        sideTitle.setOpaque(true);
        sideTitle.setBackground(new Color(0, 90, 160));
        sideTitle.setPreferredSize(new Dimension(0, 44));

        serviceList = new JList<>(names);
        serviceList.setFont(bangla);
        serviceList.setFixedCellHeight(44);
        serviceList.setBackground(Color.WHITE);
        serviceList.setForeground(new Color(30, 60, 100));
        serviceList.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));
        serviceList.setCellRenderer(new DefaultListCellRenderer() {
            public Component getListCellRendererComponent(JList<?> list,
                    Object value, int index, boolean isSelected, boolean hasFocus) {
                JLabel l = (JLabel) super.getListCellRendererComponent(
                    list, value, index, isSelected, hasFocus);
                l.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 0));
                if (isSelected) {
                    l.setBackground(new Color(0, 90, 160));
                    l.setForeground(Color.WHITE);
                } else {
                    l.setBackground(index % 2 == 0 ? Color.WHITE : new Color(248, 251, 255));
                    l.setForeground(new Color(30, 60, 100));
                }
                return l;
            }
        });

        sidebar.add(sideTitle, BorderLayout.NORTH);
        sidebar.add(new JScrollPane(serviceList), BorderLayout.CENTER);

        // Detail
        detailPanel = new JPanel();
        detailPanel.setLayout(new BoxLayout(detailPanel, BoxLayout.Y_AXIS));
        detailPanel.setBackground(new Color(245, 248, 252));
        detailPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel placeholder = new JLabel("Select a service from the left panel.");
        placeholder.setFont(bangla);
        placeholder.setForeground(new Color(150, 170, 200));
        placeholder.setAlignmentX(Component.LEFT_ALIGNMENT);
        detailPanel.add(placeholder);

        JScrollPane detailScroll = new JScrollPane(detailPanel);
        detailScroll.setBorder(null);
        detailScroll.getVerticalScrollBar().setUnitIncrement(16);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, sidebar, detailScroll);
        split.setDividerLocation(220);
        split.setDividerSize(1);
        split.setBorder(null);
        add(split, BorderLayout.CENTER);

        serviceList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int i = serviceList.getSelectedIndex();
                if (i >= 0) showDetail(services.get(i));
            }
        });
    }

    private void showDetail(GovService s) {
        detailPanel.removeAll();
        Font bangla = MainFrame.getBanglaFont(14, Font.PLAIN);
        Font banglaBold = MainFrame.getBanglaFont(15, Font.BOLD);
        Font banglaSmall = MainFrame.getBanglaFont(12, Font.PLAIN);

        // Title card
        JPanel titleCard = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(0, 80, 150),
                    getWidth(), 0, new Color(0, 120, 200));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
            }
        };
        titleCard.setOpaque(false);
        titleCard.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        titleCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
        titleCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel nameLabel = new JLabel(s.getServiceName());
        nameLabel.setFont(banglaBold);
        nameLabel.setForeground(Color.WHITE);
        titleCard.add(nameLabel, BorderLayout.CENTER);

        detailPanel.add(titleCard);
        detailPanel.add(Box.createVerticalStrut(16));

        // Info sections
        addSection(detailPanel, "Required Documents",
            s.getRequiredDocuments(), new Color(0, 130, 80), bangla, banglaSmall);
        detailPanel.add(Box.createVerticalStrut(12));
        addSection(detailPanel, "Steps to Apply",
            s.getProcessSteps(), new Color(0, 90, 160), bangla, banglaSmall);
        detailPanel.add(Box.createVerticalStrut(12));

        // Office + Website row
        JPanel infoRow = new JPanel(new GridLayout(1, 2, 12, 0));
        infoRow.setOpaque(false);
        infoRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        infoRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        infoRow.add(makeInfoChip("Office", s.getOfficeLocation(),
            new Color(100, 60, 0), bangla));
        infoRow.add(makeInfoChip("Website", s.getWebsite(),
            new Color(0, 90, 160), bangla));

        detailPanel.add(infoRow);
        detailPanel.revalidate();
        detailPanel.repaint();
    }

    private void addSection(JPanel parent, String heading, String content,
            Color accent, Font bangla, Font banglaSmall) {
        JPanel card = new JPanel(new BorderLayout(0, 8)) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.setColor(accent);
                g2.fillRoundRect(0, 0, 5, getHeight(), 4, 4);
                g2.setColor(new Color(220, 232, 248));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 12, 12);
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 16));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

        JLabel h = new JLabel(heading);
        h.setFont(MainFrame.getBanglaFont(12, Font.BOLD));
        h.setForeground(accent);

        JLabel body = new JLabel("<html><body style='width:500px'>" +
            content.replace("\n", "<br>") + "</body></html>");
        body.setFont(bangla);
        body.setForeground(new Color(40, 60, 90));

        card.add(h, BorderLayout.NORTH);
        card.add(body, BorderLayout.CENTER);
        parent.add(card);
    }

    private JPanel makeInfoChip(String label, String value, Color color, Font bangla) {
        JPanel chip = new JPanel(new BorderLayout(0, 4)) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.setColor(new Color(220, 232, 248));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 12, 12);
            }
        };
        chip.setOpaque(false);
        chip.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        JLabel l = new JLabel(label);
        l.setFont(MainFrame.getBanglaFont(11, Font.BOLD));
        l.setForeground(color);

        JLabel v = new JLabel(value);
        v.setFont(bangla);
        v.setForeground(new Color(40, 60, 90));

        chip.add(l, BorderLayout.NORTH);
        chip.add(v, BorderLayout.CENTER);
        return chip;
    }
}