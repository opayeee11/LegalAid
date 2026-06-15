package com.legalaid.ui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class MainFrame extends JFrame {
    private HistoryPanel historyPanel;

    static Font getBanglaFont(int size, int style) {
        String[] fonts = {"Vrinda", "Shonar Bangla", "Nirmala UI", "Mangal"};
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Set<String> available = new HashSet<>(Arrays.asList(ge.getAvailableFontFamilyNames()));
        for (String f : fonts) {
            if (available.contains(f)) return new Font(f, style, size);
        }
        return new Font("Serif", style, size);
    }

    public MainFrame() {
        setTitle("Bangladesh Legal Aid System");
        setSize(1100, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ── HEADER ──
        JPanel header = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(0, 45, 98),
                        getWidth(), 0, new Color(0, 90, 160));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setPreferredSize(new Dimension(0, 68));
        header.setBorder(BorderFactory.createEmptyBorder(10, 24, 10, 24));

        JPanel headerLeft = new JPanel(new BorderLayout(0, 4));
        headerLeft.setOpaque(false);

        JLabel h1 = new JLabel("Bangladesh Legal Aid System");
        h1.setFont(getBanglaFont(22, Font.BOLD));
        h1.setForeground(Color.WHITE);

        JLabel h2 = new JLabel("Know Your Rights  |  Get Legal Advice  |  Government Services");
        h2.setFont(getBanglaFont(11, Font.PLAIN));
        h2.setForeground(new Color(160, 210, 255));

        headerLeft.add(h1, BorderLayout.CENTER);
        headerLeft.add(h2, BorderLayout.SOUTH);

        JPanel hotline = new JPanel(new BorderLayout(0, 2)) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 30));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.setColor(new Color(255, 255, 255, 60));
                g2.setStroke(new BasicStroke(1));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 12, 12);
            }
        };
        hotline.setOpaque(false);
        hotline.setBorder(BorderFactory.createEmptyBorder(6, 16, 6, 16));
        hotline.setPreferredSize(new Dimension(150, 0));

        JLabel hotNum = new JLabel("16430", SwingConstants.CENTER);
        hotNum.setFont(getBanglaFont(20, Font.BOLD));
        hotNum.setForeground(new Color(100, 220, 255));

        JLabel hotLabel = new JLabel("Legal Aid Hotline", SwingConstants.CENTER);
        hotLabel.setFont(getBanglaFont(10, Font.PLAIN));
        hotLabel.setForeground(new Color(180, 220, 255));

        hotline.add(hotNum, BorderLayout.CENTER);
        hotline.add(hotLabel, BorderLayout.SOUTH);

        header.add(headerLeft, BorderLayout.CENTER);
        header.add(hotline, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // ── TABS ──
        JTabbedPane tabs = new JTabbedPane(JTabbedPane.TOP);
        tabs.setFont(getBanglaFont(13, Font.BOLD));
        tabs.setBackground(new Color(245, 248, 252));

        // ← HOME সবার আগে
        tabs.addTab("  🏠 Home  ", new HomePanel(tabs));
        tabs.addTab("  📜 Rights  ", new RightsPanel());
        tabs.addTab("  ⚖️ Legal Advice  ", new LegalPanel());
        tabs.addTab("  🏛️ Gov Services  ", new GovServicePanel());

        historyPanel = new HistoryPanel();
        tabs.addTab("  🕓 History  ", historyPanel);

        // History এখন index 4
        tabs.addChangeListener(e -> {
            if (tabs.getSelectedIndex() == 4) historyPanel.load();
        });

        add(tabs, BorderLayout.CENTER);

        // ── FOOTER ──
        JPanel footer = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(new Color(20, 40, 70));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        footer.setPreferredSize(new Dimension(0, 30));
        footer.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

        JLabel footerLabel = new JLabel(
            "For general information only. Consult a lawyer for important matters.  |  Hotline: 16430",
            SwingConstants.CENTER);
        footerLabel.setFont(getBanglaFont(11, Font.PLAIN));
        footerLabel.setForeground(new Color(140, 170, 210));
        footer.add(footerLabel, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        setVisible(true);
    }
}