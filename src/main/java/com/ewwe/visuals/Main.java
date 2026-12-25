package com.ewwe.visuals;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Main {
    static final Color BG = new Color(12, 10, 18);
    static final Color PANEL = new Color(23, 19, 34);
    static final Color PURPLE = new Color(145, 75, 255);
    static final Color TEXT = new Color(245, 240, 255);
    static final Color MUTED = new Color(155, 145, 175);

    static JFrame frame;
    static JPanel content;
    static String selectedVersion = "1.21.4";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::create);
    }

    static void create() {
        frame = new JFrame("EWWE VISUALS");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1150, 720);
        frame.setMinimumSize(new Dimension(950, 600));
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(BG);
        frame.setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBackground(PANEL);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(28, 18, 20, 18));

        JLabel logo = new JLabel("EWWE");
        logo.setForeground(PURPLE);
        logo.setFont(new Font("Arial", Font.BOLD, 34));

        JLabel sub = new JLabel("VISUALS LAUNCHER");
        sub.setForeground(MUTED);
        sub.setFont(new Font("Arial", Font.BOLD, 10));

        sidebar.add(logo);
        sidebar.add(sub);
        sidebar.add(Box.createVerticalStrut(45));

        String[] pages = {
            "HOME", "VERSIONS", "ACCOUNTS",
            "MODS", "VISUALS", "SETTINGS"
        };

        for (String page : pages) {
            JButton button = new JButton(page);
            button.setMaximumSize(new Dimension(190, 45));
            button.setAlignmentX(Component.LEFT_ALIGNMENT);
            button.setForeground(TEXT);
            button.setBackground(PANEL);
            button.setFont(new Font("Arial", Font.BOLD, 13));
            button.setBorder(new EmptyBorder(12, 15, 12, 15));
            button.setFocusPainted(false);
            button.setHorizontalAlignment(SwingConstants.LEFT);
            button.addActionListener(e -> showPage(page));
            sidebar.add(button);
            sidebar.add(Box.createVerticalStrut(7));
        }

        sidebar.add(Box.createVerticalGlue());

        JLabel status = new JLabel("EWWE BUILD 1.0.0");
        status.setForeground(MUTED);
        status.setFont(new Font("Arial", Font.PLAIN, 10));
        sidebar.add(status);

        content = new JPanel(new BorderLayout());
        content.setBackground(BG);

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(content, BorderLayout.CENTER);

        showPage("HOME");
        frame.setVisible(true);
    }

    static JLabel label(String text, int size, Color color) {
        JLabel l = new JLabel(text);
        l.setForeground(color);
        l.setFont(new Font("Arial", Font.BOLD, size));
        return l;
    }

    static JPanel card() {
        JPanel p = new JPanel();
        p.setBackground(PANEL);
        p.setBorder(new EmptyBorder(22, 22, 22, 22));
        return p;
    }

    static JButton button(String text) {
        JButton b = new JButton(text);
        b.setForeground(TEXT);
        b.setBackground(PURPLE);
        b.setFocusPainted(false);
        b.setFont(new Font("Arial", Font.BOLD, 14));
        b.setBorder(new EmptyBorder(14, 25, 14, 25));
        return b;
    }

    static void showPage(String page) {
        content.removeAll();

        JPanel root = new JPanel(new BorderLayout(20, 20));
        root.setBackground(BG);
        root.setBorder(new EmptyBorder(35, 35, 30, 35));

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG);
        top.add(label(page, 28, TEXT), BorderLayout.WEST);
        top.add(label("PLAYER PROFILE  •  OFFLINE", 12, MUTED),
                BorderLayout.EAST);

        root.add(top, BorderLayout.NORTH);

        JPanel body = new JPanel();
        body.setBackground(BG);
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));

        switch (page) {
            case "HOME":
                home(body);
                break;
            case "VERSIONS":
                versions(body);
                break;
            case "ACCOUNTS":
                accounts(body);
                break;
            case "MODS":
                info(body, "MOD MANAGER",
                     "Управление Fabric-модами будет подключено здесь.");
                break;
            case "VISUALS":
                info(body, "VISUAL MODULES",
                     "HUD • Crosshair • Particles • Cosmetics • Zoom");
                break;
            case "SETTINGS":
                info(body, "LAUNCHER SETTINGS",
                     "Java • RAM • JVM Arguments • Game Directory");
                break;
        }

        root.add(body, BorderLayout.CENTER);
        content.add(root, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }

    static void home(JPanel body) {
        body.add(Box.createVerticalStrut(30));
        body.add(label("WELCOME TO EWWE", 34, TEXT));
        body.add(Box.createVerticalStrut(10));
        body.add(label("Your Minecraft experience starts here.",
                       15, MUTED));
        body.add(Box.createVerticalStrut(35));

        JPanel game = card();
        game.setLayout(new BoxLayout(game, BoxLayout.Y_AXIS));
        game.add(label("MINECRAFT JAVA EDITION", 13, PURPLE));
        game.add(Box.createVerticalStrut(15));
        game.add(label("Minecraft " + selectedVersion, 28, TEXT));
        game.add(Box.createVerticalStrut(10));
        game.add(label("Fabric profile • Local installation",
                       13, MUTED));
        game.add(Box.createVerticalStrut(25));

        JButton play = button("PLAY");
        play.addActionListener(e ->
            JOptionPane.showMessageDialog(frame,
                "Game launching is not connected yet.",
                "EWWE Launcher",
                JOptionPane.INFORMATION_MESSAGE)
        );
        game.add(play);

        body.add(game);
        body.add(Box.createVerticalStrut(25));

        JPanel news = card();
        news.setLayout(new BoxLayout(news, BoxLayout.Y_AXIS));
        news.add(label("LATEST NEWS", 17, TEXT));
        news.add(Box.createVerticalStrut(12));
        news.add(label("EWWE Visuals is under development.",
                       13, MUTED));
        body.add(news);
    }

    static void versions(JPanel body) {
        body.add(Box.createVerticalStrut(25));
        body.add(label("SELECT GAME VERSION", 20, TEXT));
        body.add(Box.createVerticalStrut(20));

        String[] versions = {
            "1.21.4", "1.21.3", "1.21.1",
            "1.20.4", "1.20.1", "1.19.4", "1.18.2"
        };

        JComboBox<String> selector = new JComboBox<>(versions);
        selector.setSelectedItem(selectedVersion);
        selector.setMaximumSize(new Dimension(350, 45));
        selector.setBackground(PANEL);
        selector.setForeground(TEXT);
        selector.addActionListener(e ->
            selectedVersion = (String) selector.getSelectedItem()
        );

        body.add(selector);
        body.add(Box.createVerticalStrut(15));

        JButton save = button("SAVE VERSION");
        save.addActionListener(e ->
            JOptionPane.showMessageDialog(frame,
                "Selected version: " + selectedVersion)
        );
        body.add(save);
        body.add(Box.createVerticalStrut(15));
        body.add(label("Version selection UI is ready.",
                       12, MUTED));
        body.add(label("Automatic game installation is not connected yet.",
                       12, MUTED));
    }

    static void accounts(JPanel body) {
        body.add(Box.createVerticalStrut(25));
        body.add(label("PLAYER ACCOUNT", 20, TEXT));
        body.add(Box.createVerticalStrut(20));

        JTextField nickname = new JTextField("Player");
        nickname.setMaximumSize(new Dimension(350, 45));
        nickname.setBackground(PANEL);
        nickname.setForeground(TEXT);
        nickname.setCaretColor(TEXT);

        body.add(nickname);
        body.add(Box.createVerticalStrut(15));

        JButton save = button("SAVE NICKNAME");
        save.addActionListener(e ->
            JOptionPane.showMessageDialog(frame,
                "Nickname saved locally: " + nickname.getText())
        );
        body.add(save);
        body.add(Box.createVerticalStrut(20));
        body.add(label("Microsoft authentication: coming next.",
                       12, MUTED));
    }

    static void info(JPanel body, String title, String description) {
        body.add(Box.createVerticalStrut(30));
        JPanel panel = card();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(label(title, 21, PURPLE));
        panel.add(Box.createVerticalStrut(15));
        panel.add(label(description, 13, MUTED));
        body.add(panel);
    }
}
