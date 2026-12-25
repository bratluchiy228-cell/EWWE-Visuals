package com.ewwe.visuals;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class Main {

    private static final Color BG = new Color(13, 12, 19);
    private static final Color PANEL = new Color(25, 22, 36);
    private static final Color PURPLE = new Color(145, 75, 255);
    private static final Color TEXT = new Color(240, 235, 255);

    private static final List<String> MODULES = List.of(
        "HUD", "Crosshair", "Particles", "Interface",
        "Configs", "Animations", "Performance", "World",
        "Inventory", "Keystrokes", "Cosmetics", "Butter Near",
        "Zoom", "Hitmarker", "JumpCircle"
    );

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::createWindow);
    }

    private static void createWindow() {
        JFrame frame = new JFrame("EWWE Visuals");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1050, 680);
        frame.setMinimumSize(new Dimension(850, 550));
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(BG);
        frame.setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBackground(PANEL);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(25, 18, 20, 18));

        JLabel logo = new JLabel("EWWE");
        logo.setForeground(PURPLE);
        logo.setFont(new Font("Arial", Font.BOLD, 30));

        JLabel subtitle = new JLabel("VISUALS CLIENT");
        subtitle.setForeground(TEXT);
        subtitle.setFont(new Font("Arial", Font.BOLD, 12));

        sidebar.add(logo);
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(40));

        JPanel content = new JPanel(new BorderLayout(15, 15));
        content.setBackground(BG);
        content.setBorder(new EmptyBorder(28, 28, 28, 28));

        JLabel heading = new JLabel("Visual Modules");
        heading.setForeground(TEXT);
        heading.setFont(new Font("Arial", Font.BOLD, 27));

        JLabel description = new JLabel(
            "Customize your Minecraft visual experience"
        );
        description.setForeground(new Color(165, 155, 185));

        JPanel header = new JPanel();
        header.setBackground(BG);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.add(heading);
        header.add(Box.createVerticalStrut(8));
        header.add(description);

        JTextField search = new JTextField();
        search.setFont(new Font("Arial", Font.PLAIN, 15));
        search.setBackground(PANEL);
        search.setForeground(TEXT);
        search.setCaretColor(TEXT);
        search.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(70, 55, 100)),
            new EmptyBorder(12, 14, 12, 14)
        ));
        search.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

        JPanel moduleList = new JPanel();
        moduleList.setBackground(BG);
        moduleList.setLayout(new GridLayout(0, 2, 12, 12));

        for (String name : MODULES) {
            JPanel card = new JPanel(new BorderLayout());
            card.setBackground(PANEL);
            card.setBorder(new EmptyBorder(15, 16, 15, 16));

            JLabel label = new JLabel(name);
            label.setForeground(TEXT);
            label.setFont(new Font("Arial", Font.BOLD, 15));

            JCheckBox toggle = new JCheckBox("Enabled");
            toggle.setOpaque(false);
            toggle.setForeground(PURPLE);
            toggle.setFocusPainted(false);

            card.add(label, BorderLayout.CENTER);
            card.add(toggle, BorderLayout.EAST);

            moduleList.add(card);
        }

        JScrollPane scroll = new JScrollPane(moduleList);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(BG);
        scroll.getVerticalScrollBar().setUnitIncrement(18);

        search.getDocument().addDocumentListener(
            new javax.swing.event.DocumentListener() {
                private void filter() {
                    String query = search.getText().toLowerCase();

                    for (Component component : moduleList.getComponents()) {
                        JPanel card = (JPanel) component;
                        JLabel label = (JLabel) card.getComponent(0);
                        card.setVisible(
                            label.getText().toLowerCase().contains(query)
                        );
                    }

                    moduleList.revalidate();
                    moduleList.repaint();
                }

                public void insertUpdate(
                    javax.swing.event.DocumentEvent e
                ) { filter(); }

                public void removeUpdate(
                    javax.swing.event.DocumentEvent e
                ) { filter(); }

                public void changedUpdate(
                    javax.swing.event.DocumentEvent e
                ) { filter(); }
            }
        );

        content.add(header, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(0, 15));
        center.setBackground(BG);
        center.add(search, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);

        content.add(center, BorderLayout.CENTER);

        JLabel footer = new JLabel("EWWE VISUALS 1.0.0  •  DEVELOPMENT BUILD");
        footer.setForeground(new Color(130, 115, 155));
        footer.setBorder(new EmptyBorder(12, 0, 0, 0));

        content.add(footer, BorderLayout.SOUTH);

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(content, BorderLayout.CENTER);

        frame.setVisible(true);
    }
}
