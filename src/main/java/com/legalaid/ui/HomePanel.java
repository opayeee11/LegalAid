package com.legalaid.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class HomePanel extends JPanel {

    private JTabbedPane parentTabs;

    public HomePanel(JTabbedPane parentTabs) {
        this.parentTabs = parentTabs;
        setLayout(new BorderLayout());
        setBackground(new Color(245, 248, 252));
        add(buildContent(), BorderLayout.CENTER);
    }

    private JPanel buildContent() {
        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBackground(new Color(245, 248, 252));

        main.add(buildHero());
        main.add(buildStatsBar());
        main.add(buildFeatureCards());
        main.add(buildHowItWorks());
        main.add(buildEmergencyBar());

        return main;
    }

    // ── HERO SECTION ──
    private JPanel buildHero() {
        JPanel hero = new JPanel(new GridBagLayout()) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

                // Deep blue gradient
                GradientPaint gp = new GradientPaint(
                    0, 0, new Color(0, 35, 80),
                    getWidth(), getHeight(), new Color(0, 75, 140));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());

                // Decorative circles
                g2.setColor(new Color(255, 255, 255, 12));
                g2.fillOval(-80, -80, 400, 400);
                g2.fillOval(getWidth() - 200, getHeight() - 200, 500, 500);
                g2.setColor(new Color(255, 255, 255, 6));
                g2.fillOval(getWidth() - 100, -100, 350, 350);
            }
        };
        hero.setPreferredSize(new Dimension(0, 360));
        hero.setMaximumSize(new Dimension(Integer.MAX_VALUE, 360));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 8, 0);
        gbc.anchor = GridBagConstraints.CENTER;

        // Badge
        JLabel badge = new JLabel("🇧🇩  Bangladesh Legal Aid System") {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 30));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(new Color(255, 255, 255, 60));
                g2.setStroke(new BasicStroke(1));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 20, 20);
                super.paintComponent(g);
            }
        };
        badge.setFont(MainFrame.getBanglaFont(12, Font.BOLD));
        badge.setForeground(new Color(180, 220, 255));
        badge.setOpaque(false);
        badge.setBorder(BorderFactory.createEmptyBorder(6, 16, 6, 16));
        hero.add(badge, gbc);

        // Main headline
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 12, 0);
        JLabel headline = new JLabel("<html><div style='text-align:center'>" +
            "Your Personal</div></html>");
        headline.setFont(new Font("SansSerif", Font.BOLD, 42));
        headline.setForeground(Color.WHITE);
        headline.setHorizontalAlignment(SwingConstants.CENTER);
        hero.add(headline, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 16, 0);
        JLabel headline2 = new JLabel("<html><div style='text-align:center'>" +
            "Legal Friend</div></html>") {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                FontMetrics fm = g2.getFontMetrics(getFont());
                int w = fm.stringWidth("Legal Friend");
                int x = (getWidth() - w) / 2;
                int y = getHeight() - 6;
                g2.setColor(new Color(100, 200, 255, 120));
                g2.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND));
                g2.drawLine(x, y, x + w, y);
                super.paintComponent(g);
            }
        };
        headline2.setFont(new Font("SansSerif", Font.BOLD, 42));
        headline2.setForeground(new Color(100, 200, 255));
        headline2.setHorizontalAlignment(SwingConstants.CENTER);
        hero.add(headline2, gbc);

        // Subtitle
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 40, 28, 40);
        JLabel subtitle = new JLabel(
            "<html><div style='text-align:center;width:500px'>" +
            "Know your constitutional rights, get legal advice,<br>" +
            "and navigate government services — all in one place." +
            "</div></html>");
        subtitle.setFont(MainFrame.getBanglaFont(14, Font.PLAIN));
        subtitle.setForeground(new Color(180, 210, 240));
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        hero.add(subtitle, gbc);

        // CTA Buttons
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 0, 0);
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        btnRow.setOpaque(false);

        JButton getStarted = makeHeroBtn("Get Started →", new Color(0, 150, 220), true);
        JButton learnMore  = makeHeroBtn("Learn More", new Color(255,255,255,0), false);

        getStarted.addActionListener(e -> parentTabs.setSelectedIndex(1));
        learnMore.addActionListener(e -> parentTabs.setSelectedIndex(1));

        btnRow.add(getStarted);
        btnRow.add(learnMore);
        hero.add(btnRow, gbc);

        return hero;
    }

    private JButton makeHeroBtn(String text, Color bg, boolean filled) {
        JButton b = new JButton(text) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                if (filled) {
                    g2.setColor(getModel().isRollover() ? bg.brighter() : bg);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                } else {
                    g2.setColor(new Color(255, 255, 255, 40));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                    g2.setColor(new Color(255, 255, 255, 100));
                    g2.setStroke(new BasicStroke(1.5f));
                    g2.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 10, 10);
                }
                super.paintComponent(g);
            }
        };
        b.setFont(MainFrame.getBanglaFont(13, Font.BOLD));
        b.setForeground(Color.WHITE);
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setPreferredSize(new Dimension(160, 44));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    // ── STATS BAR ──
    private JPanel buildStatsBar() {
        JPanel bar = new JPanel(new GridLayout(1, 3, 0, 0)) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(new Color(0, 55, 110));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        bar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));

        bar.add(makeStat("10+", "Constitutional Articles"));
        bar.add(makeStat("6", "Legal Issue Categories"));
        bar.add(makeStat("5", "Government Services"));

        return bar;
    }

    private JPanel makeStat(String number, String label) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setOpaque(false);
        p.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1,
            new Color(255, 255, 255, 20)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;

        JLabel num = new JLabel(number, SwingConstants.CENTER);
        num.setFont(new Font("SansSerif", Font.BOLD, 26));
        num.setForeground(new Color(100, 200, 255));
        p.add(num, gbc);

        gbc.gridy = 1;
        JLabel lbl = new JLabel(label, SwingConstants.CENTER);
        lbl.setFont(MainFrame.getBanglaFont(11, Font.PLAIN));
        lbl.setForeground(new Color(160, 200, 240));
        p.add(lbl, gbc);

        return p;
    }

    // ── FEATURE CARDS ──
    private JPanel buildFeatureCards() {
        JPanel section = new JPanel(new BorderLayout());
        section.setBackground(new Color(245, 248, 252));
        section.setMaximumSize(new Dimension(Integer.MAX_VALUE, 280));
        section.setBorder(BorderFactory.createEmptyBorder(32, 28, 16, 28));

        JLabel sectionTitle = new JLabel("What Can I Help You With?");
        sectionTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        sectionTitle.setForeground(new Color(20, 50, 90));
        sectionTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        section.add(sectionTitle, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(1, 3, 16, 0));
        cards.setBackground(new Color(245, 248, 252));

        cards.add(makeFeatureCard(
            "📜", "Constitutional Rights",
            "Know which article of the constitution protects your rights",
            new Color(0, 90, 160), 1));

        cards.add(makeFeatureCard(
            "⚖️", "Legal Advice",
            "Get step-by-step guidance for land disputes, family issues, cyber crime and more",
            new Color(160, 50, 0), 2));

        cards.add(makeFeatureCard(
            "🏛️", "Government Services",
            "Learn how to apply for NID, passport, birth certificate and other services",
            new Color(0, 120, 70), 3));

        section.add(cards, BorderLayout.CENTER);
        return section;
    }

    private JPanel makeFeatureCard(String icon, String title,
            String desc, Color accent, int tabIndex) {
        JPanel card = new JPanel(new BorderLayout(0, 10)) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(new Color(accent.getRed(), accent.getGreen(),
                    accent.getBlue(), 180));
                g2.fillRoundRect(0, 0, getWidth(), 5, 4, 4);
                g2.setColor(new Color(220, 232, 248));
                g2.setStroke(new BasicStroke(1));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 14, 14);
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(20, 18, 20, 18));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Icon circle
        JLabel iconLabel = new JLabel(icon) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(accent.getRed(), accent.getGreen(),
                    accent.getBlue(), 20));
                g2.fillOval(0, 0, 48, 48);
                super.paintComponent(g);
            }
        };
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        iconLabel.setPreferredSize(new Dimension(48, 48));
        iconLabel.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(MainFrame.getBanglaFont(14, Font.BOLD));
        titleLabel.setForeground(new Color(20, 50, 90));

        JLabel descLabel = new JLabel("<html><body style='width:160px'>"
            + desc + "</body></html>");
        descLabel.setFont(MainFrame.getBanglaFont(12, Font.PLAIN));
        descLabel.setForeground(new Color(90, 110, 140));

        JButton openBtn = new JButton("Open →") {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ?
                    accent : new Color(accent.getRed(),
                    accent.getGreen(), accent.getBlue(), 200));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                super.paintComponent(g);
            }
        };
        openBtn.setFont(MainFrame.getBanglaFont(12, Font.BOLD));
        openBtn.setForeground(Color.WHITE);
        openBtn.setContentAreaFilled(false);
        openBtn.setBorderPainted(false);
        openBtn.setFocusPainted(false);
        openBtn.setPreferredSize(new Dimension(100, 32));
        openBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        openBtn.addActionListener(e -> parentTabs.setSelectedIndex(tabIndex));

        card.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                parentTabs.setSelectedIndex(tabIndex);
            }
            public void mouseEntered(MouseEvent e) { card.repaint(); }
            public void mouseExited(MouseEvent e) { card.repaint(); }
        });

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        top.setOpaque(false);
        top.add(iconLabel);

        card.add(top, BorderLayout.NORTH);
        card.add(titleLabel, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(0, 10));
        bottom.setOpaque(false);
        bottom.add(descLabel, BorderLayout.NORTH);
        bottom.add(openBtn, BorderLayout.SOUTH);
        card.add(bottom, BorderLayout.SOUTH);

        return card;
    }

    // ── HOW IT WORKS ──
    private JPanel buildHowItWorks() {
        JPanel section = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(new Color(235, 242, 252));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        section.setMaximumSize(new Dimension(Integer.MAX_VALUE, 180));
        section.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        JLabel title = new JLabel("How It Works");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setForeground(new Color(20, 50, 90));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));
        section.add(title, BorderLayout.NORTH);

        JPanel steps = new JPanel(new GridLayout(1, 3, 20, 0));
        steps.setOpaque(false);

        steps.add(makeStep("1", "Type Your Problem",
            "Write in Bangla, English or Banglish",
            new Color(0, 90, 160)));
        steps.add(makeStep("2", "Get Instant Result",
            "See relevant laws, rights and advice",
            new Color(0, 120, 70)));
        steps.add(makeStep("3", "Take Action",
            "Know which office to contact and what to do",
            new Color(160, 50, 0)));

        section.add(steps, BorderLayout.CENTER);
        return section;
    }

    private JPanel makeStep(String num, String title, String desc, Color color) {
        JPanel p = new JPanel(new BorderLayout(12, 0));
        p.setOpaque(false);

        JLabel numLabel = new JLabel(num, SwingConstants.CENTER) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.fillOval(0, 0, 36, 36);
                super.paintComponent(g);
            }
        };
        numLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        numLabel.setForeground(Color.WHITE);
        numLabel.setOpaque(false);
        numLabel.setPreferredSize(new Dimension(36, 36));

        JPanel textPanel = new JPanel(new BorderLayout(0, 4));
        textPanel.setOpaque(false);

        JLabel t = new JLabel(title);
        t.setFont(MainFrame.getBanglaFont(13, Font.BOLD));
        t.setForeground(new Color(20, 50, 90));

        JLabel d = new JLabel("<html><body style='width:180px'>"
            + desc + "</body></html>");
        d.setFont(MainFrame.getBanglaFont(12, Font.PLAIN));
        d.setForeground(new Color(90, 110, 140));

        textPanel.add(t, BorderLayout.NORTH);
        textPanel.add(d, BorderLayout.CENTER);

        p.add(numLabel, BorderLayout.WEST);
        p.add(textPanel, BorderLayout.CENTER);
        return p;
    }

    // ── EMERGENCY BAR ──
    private JPanel buildEmergencyBar() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.CENTER, 24, 0)) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                    0, 0, new Color(0, 45, 98),
                    getWidth(), 0, new Color(0, 90, 160));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        bar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        bar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel warn = new JLabel("⚠️  Emergency Legal Contacts:");
        warn.setFont(MainFrame.getBanglaFont(12, Font.BOLD));
        warn.setForeground(new Color(255, 220, 100));
        bar.add(warn);

        String[] contacts = {
            "Legal Aid: 16430",
            "Consumer Rights: 16121",
            "Cyber Crime: 01320000888",
            "Women Helpline: 10921"
        };

        for (String c : contacts) {
            JLabel lbl = new JLabel("  |  " + c);
            lbl.setFont(MainFrame.getBanglaFont(12, Font.PLAIN));
            lbl.setForeground(new Color(180, 220, 255));
            bar.add(lbl);
        }

        return bar;
    }
}