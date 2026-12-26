package com.ewwe.visuals;

import javafx.animation.*;
import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.effect.DropShadow;
import javafx.stage.Stage;
import javafx.util.Duration;

import com.google.gson.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.prefs.Preferences;

public class Main extends Application {

    private static final String BG = "#09070F";
    private static final String PANEL = "#15111F";
    private static final String PURPLE = "#974DFF";
    private static final String TEXT = "#F7F2FF";
    private static final String MUTED = "#A69AB8";

    private static final String MANIFEST_URL =
        "https://launchermeta.mojang.com/mc/game/version_manifest_v2.json";

    private final Preferences prefs =
        Preferences.userNodeForPackage(Main.class);

    private VBox content;
    private String selectedVersion;
    private String nickname;
    private Button activeButton;

    private static class VersionInfo {
        String id;
        String url;

        VersionInfo(String id, String url) {
            this.id = id;
            this.url = url;
        }
    }

    @Override
    public void start(Stage stage) {

        nickname = prefs.get("nickname", "Player");
        selectedVersion = prefs.get("version", "1.21.4");

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + BG + ";");
        root.setLeft(createSidebar());

        content = new VBox(22);
        content.setPadding(new Insets(35, 42, 35, 42));

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setStyle(
            "-fx-background:transparent;" +
            "-fx-background-color:transparent;"
        );

        root.setCenter(scroll);

        showPage("HOME");

        Scene scene = new Scene(root, 1200, 760);

        stage.setTitle("EWWE VISUALS LAUNCHER");
        stage.setMinWidth(950);
        stage.setMinHeight(620);
        stage.setScene(scene);
        stage.centerOnScreen();
        stage.show();
    }

    private VBox createSidebar() {

        VBox side = new VBox(12);
        side.setPadding(new Insets(30, 17, 25, 17));
        side.setPrefWidth(225);
        side.setStyle(
            "-fx-background-color:#100D18;" +
            "-fx-border-color:transparent #292033 transparent transparent;"
        );

        Label logo = new Label("EWWE");
        logo.setStyle(
            "-fx-text-fill:" + PURPLE + ";" +
            "-fx-font-size:37px;" +
            "-fx-font-weight:900;"
        );

        Label subtitle = new Label("VISUALS  /  LAUNCHER");
        subtitle.setStyle(
            "-fx-text-fill:#82758F;" +
            "-fx-font-size:9px;" +
            "-fx-font-weight:bold;" +
            "-fx-letter-spacing:2px;"
        );

        VBox branding = new VBox(3, logo, subtitle);
        branding.setPadding(new Insets(0, 0, 30, 7));
        side.getChildren().add(branding);

        Label navigation = smallLabel("MAIN MENU");
        navigation.setPadding(new Insets(0, 8, 7, 8));
        side.getChildren().add(navigation);

        String[][] pages = {
            {"⌂", "HOME"},
            {"▣", "VERSIONS"},
            {"♙", "ACCOUNTS"},
            {"▤", "MODS"},
            {"✦", "VISUALS"},
            {"⚙", "SETTINGS"}
        };

        for (String[] item : pages) {

            Button button = new Button(item[0] + "     " + item[1]);
            button.setMaxWidth(Double.MAX_VALUE);
            button.setAlignment(Pos.CENTER_LEFT);
            button.setPrefHeight(47);
            button.setPadding(new Insets(0, 15, 0, 15));
            button.setStyle(navStyle(false));

            button.setOnMouseEntered(e -> {
                if (button != activeButton)
                    button.setStyle(navStyle(true));
            });

            button.setOnMouseExited(e -> {
                if (button != activeButton)
                    button.setStyle(navStyle(false));
            });

            button.setOnAction(e -> {
                if (activeButton != null)
                    activeButton.setStyle(navStyle(false));

                activeButton = button;
                button.setStyle(navStyle(true));
                showPage(item[1]);
            });

            if (item[1].equals("HOME")) {
                activeButton = button;
                button.setStyle(navStyle(true));
            }

            side.getChildren().add(button);
        }

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        side.getChildren().add(spacer);

        VBox profile = new VBox(5);
        profile.setPadding(new Insets(15));
        profile.setStyle(
            "-fx-background-color:#1B1526;" +
            "-fx-background-radius:15;" +
            "-fx-border-color:#30213F;" +
            "-fx-border-radius:15;"
        );

        Label profileTitle = smallLabel("LOCAL PROFILE");

        Label player = new Label("♙  " + nickname);
        player.setStyle(
            "-fx-text-fill:white;" +
            "-fx-font-size:14px;" +
            "-fx-font-weight:bold;"
        );

        Label offline = new Label("●  Offline profile");
        offline.setStyle(
            "-fx-text-fill:#B68AFF;" +
            "-fx-font-size:10px;"
        );

        profile.getChildren().addAll(profileTitle, player, offline);
        side.getChildren().add(profile);

        Label build = smallLabel("EWWE BUILD 1.5");
        build.setPadding(new Insets(12, 5, 0, 5));
        side.getChildren().add(build);

        return side;
    }

    private String navStyle(boolean active) {
        return
            "-fx-background-color:" +
            (active ? "#382050" : "transparent") + ";" +
            "-fx-background-radius:12;" +
            "-fx-text-fill:" +
            (active ? "#D7B8FF" : "#A99BB9") + ";" +
            "-fx-font-size:12px;" +
            "-fx-font-weight:bold;" +
            "-fx-cursor:hand;";
    }

    private Label smallLabel(String text) {
        Label label = new Label(text);
        label.setStyle(
            "-fx-text-fill:#786C87;" +
            "-fx-font-size:10px;" +
            "-fx-font-weight:bold;"
        );
        return label;
    }

    private Label title(String text, int size) {
        Label label = new Label(text);
        label.setStyle(
            "-fx-text-fill:" + TEXT + ";" +
            "-fx-font-size:" + size + "px;" +
            "-fx-font-weight:900;"
        );
        return label;
    }

    private Label description(String text) {
        Label label = new Label(text);
        label.setWrapText(true);
        label.setStyle(
            "-fx-text-fill:" + MUTED + ";" +
            "-fx-font-size:13px;"
        );
        return label;
    }

    private VBox card() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(24));
        box.setStyle(
            "-fx-background-color:linear-gradient(to bottom right,#1D1729,#14101C);" +
            "-fx-background-radius:20;" +
            "-fx-border-color:#30233E;" +
            "-fx-border-radius:20;"
        );

        DropShadow shadow = new DropShadow();
        shadow.setRadius(22);
        shadow.setColor(Color.rgb(120, 50, 220, 0.12));
        box.setEffect(shadow);

        return box;
    }

    private Button primaryButton(String text) {
        Button button = new Button(text);
        button.setPrefHeight(49);
        button.setPadding(new Insets(0, 27, 0, 27));
        button.setStyle(
            "-fx-background-color:linear-gradient(to right,#A45AFF,#7030D6);" +
            "-fx-background-radius:13;" +
            "-fx-text-fill:white;" +
            "-fx-font-size:13px;" +
            "-fx-font-weight:bold;" +
            "-fx-cursor:hand;"
        );

        button.setOnMouseEntered(e -> {
            ScaleTransition animation =
                new ScaleTransition(Duration.millis(130), button);
            animation.setToX(1.04);
            animation.setToY(1.04);
            animation.play();
        });

        button.setOnMouseExited(e -> {
            ScaleTransition animation =
                new ScaleTransition(Duration.millis(130), button);
            animation.setToX(1);
            animation.setToY(1);
            animation.play();
        });

        return button;
    }

    private void showPage(String page) {

        content.getChildren().clear();

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);

        Label pageTitle = title(page, 27);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label badge = new Label("●  EWWE VISUALS 1.5");
        badge.setPadding(new Insets(9, 14, 9, 14));
        badge.setStyle(
            "-fx-background-color:#21172F;" +
            "-fx-background-radius:20;" +
            "-fx-text-fill:#C9A6FF;" +
            "-fx-font-size:10px;" +
            "-fx-font-weight:bold;"
        );

        header.getChildren().addAll(pageTitle, spacer, badge);
        content.getChildren().add(header);

        switch (page) {
            case "HOME":
                home();
                break;
            case "VERSIONS":
                versions();
                break;
            case "ACCOUNTS":
                accounts();
                break;
            case "MODS":
                information(
                    "MOD MANAGER",
                    "Manage your Fabric modifications.",
                    "MOD MANAGEMENT",
                    "Mod installation and management are being developed."
                );
                break;
            case "VISUALS":
                information(
                    "VISUAL MODULES",
                    "Customize your Minecraft experience.",
                    "EWWE VISUALS",
                    "HUD • Crosshair • Particles • Cosmetics • Zoom"
                );
                break;
            case "SETTINGS":
                information(
                    "SETTINGS",
                    "Configure your launcher.",
                    "LAUNCHER CONFIGURATION",
                    "Java • RAM • JVM Arguments • Game Directory"
                );
                break;
        }

        content.setOpacity(0);

        FadeTransition fade =
            new FadeTransition(Duration.millis(250), content);

        fade.setFromValue(0);
        fade.setToValue(1);
        fade.play();
    }

    private void home() {

        Label welcome = title(
            "WELCOME BACK, " + nickname.toUpperCase(), 31
        );

        Label sub = description(
            "Your Minecraft experience starts here."
        );

        VBox hero = new VBox(18);
        hero.setPadding(new Insets(32));
        hero.setMinHeight(270);
        hero.setStyle(
            "-fx-background-color:linear-gradient(to bottom right,#382052,#1B142A,#100D18);" +
            "-fx-background-radius:23;" +
            "-fx-border-color:#62418A;" +
            "-fx-border-radius:23;"
        );

        Label tag = new Label("EWWE  /  GAME CLIENT");
        tag.setStyle(
            "-fx-text-fill:#C69BFF;" +
            "-fx-font-size:10px;" +
            "-fx-font-weight:bold;"
        );

        Label gameName = title("MINECRAFT", 38);
        Label edition = description(
            "JAVA EDITION  •  " + selectedVersion
        );

        HBox actions = new HBox(13);
        actions.setAlignment(Pos.CENTER_LEFT);

        Button play = primaryButton("▶   PLAY");
        play.setOnAction(e -> alert(
            "Minecraft installation and launch are not connected yet."
        ));

        Button versionsButton = new Button("SELECT VERSION");
        versionsButton.setPrefHeight(49);
        versionsButton.setPadding(new Insets(0, 22, 0, 22));
        versionsButton.setStyle(
            "-fx-background-color:#2B2238;" +
            "-fx-background-radius:13;" +
            "-fx-text-fill:#E4D7F4;" +
            "-fx-font-weight:bold;" +
            "-fx-cursor:hand;"
        );
        versionsButton.setOnAction(e -> showPage("VERSIONS"));

        actions.getChildren().addAll(play, versionsButton);
        hero.getChildren().addAll(tag, gameName, edition, actions);

        HBox stats = new HBox(15);
        stats.getChildren().addAll(
            statCard("PROFILE", nickname, "Local player"),
            statCard("VERSION", selectedVersion, "Selected version"),
            statCard("CLIENT", "EWWE 1.5", "Development build")
        );

        VBox news = card();
        news.getChildren().addAll(
            title("WHAT'S NEW", 17),
            description("Version catalog now uses Windows system curl.exe."),
            description("Automatic game installation and launching are the next development stages.")
        );

        content.getChildren().addAll(welcome, sub, hero, stats, news);
    }

    private VBox statCard(
        String heading,
        String value,
        String note
    ) {
        VBox box = card();
        box.setPrefWidth(250);
        box.getChildren().addAll(
            smallLabel(heading),
            title(value, 20),
            description(note)
        );
        HBox.setHgrow(box, Priority.ALWAYS);
        return box;
    }

    private boolean inSupportedRange(String version) {
        try {
            String[] parts = version.split("\\.");
            int major = Integer.parseInt(parts[0]);
            int minor = parts.length > 1
                ? Integer.parseInt(parts[1]) : 0;

            if (major < 1 || major > 26) return false;
            if (major == 1 && minor < 10) return false;
            if (major == 26 && minor > 1) return false;

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private List<VersionInfo> downloadCatalog() throws Exception {

        Path outputFile = Files.createTempFile(
            "ewwe-minecraft-catalog-", ".json"
        );

        Path errorFile = Files.createTempFile(
            "ewwe-curl-error-", ".txt"
        );

        try {
            ProcessBuilder builder = new ProcessBuilder(
                "curl.exe",
                "--fail",
                "--location",
                "--silent",
                "--show-error",
                "--max-time", "40",
                "--user-agent", "EWWE-Visuals-Launcher/1.5",
                "--output", outputFile.toString(),
                MANIFEST_URL
            );

            builder.redirectError(errorFile.toFile());

            Process process;

            try {
                process = builder.start();
            } catch (IOException e) {
                throw new Exception(
                    "Cannot start curl.exe. Make sure Windows curl is installed.",
                    e
                );
            }

            boolean finished = process.waitFor(
                50, TimeUnit.SECONDS
            );

            if (!finished) {
                process.destroyForcibly();
                throw new Exception(
                    "Download timed out after 50 seconds."
                );
            }

            int exitCode = process.exitValue();

            if (exitCode != 0) {
                String error = Files.readString(
                    errorFile, StandardCharsets.UTF_8
                ).trim();

                if (error.isEmpty()) {
                    error = "curl.exe exit code: " + exitCode;
                }

                throw new Exception(error);
            }

            String body = Files.readString(
                outputFile, StandardCharsets.UTF_8
            );

            if (body.isEmpty()) {
                throw new Exception(
                    "Mojang returned an empty response."
                );
            }

            JsonObject json = JsonParser
                .parseString(body)
                .getAsJsonObject();

            JsonArray array =
                json.getAsJsonArray("versions");

            if (array == null) {
                throw new Exception(
                    "The Mojang catalog has no versions array."
                );
            }

            List<VersionInfo> result = new ArrayList<>();

            for (JsonElement element : array) {

                JsonObject item = element.getAsJsonObject();

                String id = item.get("id").getAsString();
                String type = item.get("type").getAsString();
                String url = item.get("url").getAsString();

                if (type.equals("release")
                    && inSupportedRange(id)) {

                    result.add(new VersionInfo(id, url));
                }
            }

            if (result.isEmpty()) {
                throw new Exception(
                    "No supported release versions were found."
                );
            }

            return result;

        } finally {
            Files.deleteIfExists(outputFile);
            Files.deleteIfExists(errorFile);
        }
    }

    private void versions() {

        VBox panel = card();

        panel.getChildren().addAll(
            title("GAME VERSIONS", 22),
            description(
                "Choose a Minecraft Java release from the official Mojang catalog."
            )
        );

        ComboBox<String> selector = new ComboBox<>();
        selector.setPromptText("Select Minecraft version");
        selector.setMaxWidth(350);
        selector.setPrefHeight(42);

        Label status = description("Connecting to Mojang...");

        Button refresh = primaryButton("REFRESH CATALOG");
        Button save = primaryButton("SAVE SELECTION");
        save.setDisable(true);

        Runnable loadCatalog = () -> {

            refresh.setDisable(true);
            save.setDisable(true);
            status.setText("Downloading official version list with curl.exe...");

            Task<List<VersionInfo>> task =
                new Task<List<VersionInfo>>() {

                @Override
                protected List<VersionInfo> call()
                    throws Exception {

                    return downloadCatalog();
                }
            };

            task.setOnSucceeded(event -> {

                List<VersionInfo> list = task.getValue();

                selector.getItems().clear();

                for (VersionInfo version : list) {
                    selector.getItems().add(version.id);
                }

                if (selector.getItems().contains(selectedVersion)) {
                    selector.setValue(selectedVersion);
                } else if (!selector.getItems().isEmpty()) {
                    selector.setValue(selector.getItems().get(0));
                }

                status.setText(
                    "Loaded " + list.size() +
                    " official Minecraft releases."
                );

                refresh.setDisable(false);
                save.setDisable(false);
            });

            task.setOnFailed(event -> {

                Throwable error = task.getException();

                String message = error == null
                    ? "Unknown error"
                    : error.getClass().getSimpleName() +
                      ": " + error.getMessage();

                status.setText("Catalog error: " + message);

                refresh.setDisable(false);
                save.setDisable(true);
            });

            Thread thread = new Thread(
                task,
                "EWWE-Catalog-Loader"
            );

            thread.setDaemon(true);
            thread.start();
        };

        refresh.setOnAction(e -> loadCatalog.run());

        save.setOnAction(e -> {

            if (selector.getValue() == null) {
                alert("Select a Minecraft version first.");
                return;
            }

            selectedVersion = selector.getValue();
            prefs.put("version", selectedVersion);

            alert(
                "Selected version saved: " +
                selectedVersion
            );

            showPage("HOME");
        });

        panel.getChildren().addAll(
            smallLabel("OFFICIAL RELEASES"),
            selector,
            refresh,
            save,
            status,
            description(
                "The catalog is downloaded directly from Mojang using Windows curl.exe. " +
                "Only official release versions are shown."
            )
        );

        content.getChildren().add(panel);
        loadCatalog.run();
    }

    private void accounts() {

        VBox panel = card();

        panel.getChildren().addAll(
            title("PLAYER PROFILE", 22),
            description(
                "Your local Minecraft player profile."
            )
        );

        TextField nicknameField =
            new TextField(nickname);

        nicknameField.setPromptText("Enter your nickname");
        nicknameField.setMaxWidth(380);
        nicknameField.setPrefHeight(45);

        nicknameField.setStyle(
            "-fx-background-color:#0F0B16;" +
            "-fx-background-radius:11;" +
            "-fx-border-color:#392A4C;" +
            "-fx-border-radius:11;" +
            "-fx-text-fill:white;" +
            "-fx-prompt-text-fill:#786C87;" +
            "-fx-padding:10;"
        );

        Button save = primaryButton("SAVE PROFILE");

        save.setOnAction(e -> {

            String value =
                nicknameField.getText().trim();

            if (!value.matches("[A-Za-z0-9_]{1,16}")) {
                alert(
                    "Use 1-16 characters: letters, numbers or underscore."
                );
                return;
            }

            nickname = value;
            prefs.put("nickname", nickname);

            alert("Profile saved: " + nickname);
            showPage("ACCOUNTS");
        });

        panel.getChildren().addAll(
            smallLabel("PLAYER NICKNAME"),
            nicknameField,
            save,
            description(
                "Offline profile. Microsoft authentication is not implemented yet."
            )
        );

        content.getChildren().add(panel);
    }

    private void information(
        String heading,
        String subtitle,
        String section,
        String details
    ) {
        VBox panel = card();

        panel.getChildren().addAll(
            title(heading, 22),
            description(subtitle),
            new Region(),
            smallLabel(section),
            description(details)
        );

        content.getChildren().add(panel);
    }

    private void alert(String message) {
        Alert alert = new Alert(
            Alert.AlertType.INFORMATION
        );

        alert.setTitle("EWWE VISUALS");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
