
package com.ewwe.visuals;

import javafx.animation.*;
import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Main extends Application {

    private static final String BG = "#0B0911";
    private static final String PANEL = "#171321";
    private static final String PURPLE = "#914BFF";
    private static final String TEXT = "#F5F0FF";

    private BorderPane root;
    private VBox content;
    private Label pageTitle;
    private String selectedVersion = "1.21.4";

    @Override
    public void start(Stage stage) {
        root = new BorderPane();
        root.setStyle("-fx-background-color: " + BG + ";");

        VBox sidebar = createSidebar();
        root.setLeft(sidebar);

        content = new VBox(25);
        content.setPadding(new Insets(38));
        content.setStyle("-fx-background-color: " + BG + ";");

        root.setCenter(content);

        showPage("HOME");

        Scene scene = new Scene(root, 1150, 720);
        stage.setTitle("EWWE VISUALS");
        stage.setMinWidth(950);
        stage.setMinHeight(600);
        stage.setScene(scene);
        stage.centerOnScreen();
        stage.show();
    }

    private VBox createSidebar() {
        VBox side = new VBox(12);
        side.setPadding(new Insets(30, 18, 25, 18));
        side.setPrefWidth(220);
        side.setStyle("-fx-background-color: " + PANEL + ";");

        Label logo = new Label("EWWE");
        logo.setStyle(
            "-fx-text-fill: " + PURPLE +
            "; -fx-font-size: 34px; -fx-font-weight: bold;"
        );

        Label subtitle = new Label("VISUALS LAUNCHER");
        subtitle.setStyle(
            "-fx-text-fill: #A49AB7; -fx-font-size: 10px;"
        );

        side.getChildren().addAll(logo, subtitle);
        side.getChildren().add(new Region());
        VBox.setVgrow(side.getChildren().get(2), Priority.ALWAYS);

        String[] pages = {
            "HOME", "VERSIONS", "ACCOUNTS",
            "MODS", "VISUALS", "SETTINGS"
        };

        for (String page : pages) {
            Button button = new Button(page);
            button.setMaxWidth(Double.MAX_VALUE);
            button.setAlignment(Pos.CENTER_LEFT);
            button.setPadding(new Insets(14, 16, 14, 16));
            button.setStyle(buttonStyle(false));

            button.setOnMouseEntered(e ->
                button.setStyle(buttonStyle(true))
            );

            button.setOnMouseExited(e ->
                button.setStyle(buttonStyle(false))
            );

            button.setOnAction(e -> showPage(page));
            side.getChildren().add(button);
        }

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        side.getChildren().add(spacer);

        Label build = new Label("EWWE BUILD 1.0.0");
        build.setStyle("-fx-text-fill: #81758F; -fx-font-size: 10px;");
        side.getChildren().add(build);

        return side;
    }

    private String buttonStyle(boolean hover) {
        return "-fx-background-color: " +
            (hover ? "#302044" : "transparent") +
            "; -fx-text-fill: " + TEXT +
            "; -fx-font-size: 13px; -fx-font-weight: bold;" +
            "; -fx-background-radius: 12px;" +
            "; -fx-cursor: hand;";
    }

    private Label title(String text, int size) {
        Label label = new Label(text);
        label.setStyle(
            "-fx-text-fill: " + TEXT +
            "; -fx-font-size: " + size +
            "px; -fx-font-weight: bold;"
        );
        return label;
    }

    private VBox card() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(25));
        box.setStyle(
            "-fx-background-color: " + PANEL +
            "; -fx-background-radius: 20px;" +
            "; -fx-border-color: #30243F;" +
            "; -fx-border-radius: 20px;"
        );

        DropShadow shadow = new DropShadow();
        shadow.setRadius(18);
        shadow.setColor(Color.rgb(100, 50, 180, 0.12));
        box.setEffect(shadow);

        return box;
    }

    private Button primaryButton(String text) {
        Button button = new Button(text);
        button.setPadding(new Insets(15, 35, 15, 35));
        button.setStyle(
            "-fx-background-color: linear-gradient(to right, #914BFF, #672BD1);" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 15px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 14px;" +
            "-fx-cursor: hand;"
        );

        button.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(
                Duration.millis(130), button
            );
            scale.setToX(1.04);
            scale.setToY(1.04);
            scale.play();
        });

        button.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(
                Duration.millis(130), button
            );
            scale.setToX(1);
            scale.setToY(1);
            scale.play();
        });

        return button;
    }

    private void showPage(String page) {
        content.getChildren().clear();

        pageTitle = title(page, 28);
        content.getChildren().add(pageTitle);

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
                information("MOD MANAGER",
                    "Fabric моды и управление установленными дополнениями.");
                break;
            case "VISUALS":
                information("VISUAL MODULES",
                    "HUD • Crosshair • Particles • Cosmetics • Zoom");
                break;
            case "SETTINGS":
                information("SETTINGS",
                    "Java • RAM • JVM Arguments • Game Directory");
                break;
        }

        FadeTransition fade = new FadeTransition(
            Duration.millis(250), content
        );
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.play();
    }

    private void home() {
        Label welcome = title("WELCOME TO EWWE", 35);
        Label description = new Label(
            "Your Minecraft experience starts here."
        );
        description.setStyle("-fx-text-fill: #A49AB7; -fx-font-size: 14px;");

        VBox game = card();
        game.getChildren().addAll(
            title("MINECRAFT JAVA EDITION", 13),
            title("Minecraft " + selectedVersion, 29),
            new Label("Fabric profile • Local installation")
        );

        Button play = primaryButton("PLAY");
        play.setOnAction(e -> alert(
            "Game launching is not connected yet."
        ));

        game.getChildren().add(play);

        VBox news = card();
        news.getChildren().addAll(
            title("LATEST NEWS", 18),
            new Label("EWWE Visuals is under development.")
        );

        content.getChildren().addAll(
            welcome, description, game, news
        );
    }

    private void versions() {
        VBox panel = card();
        panel.getChildren().add(title("SELECT GAME VERSION", 20));

        ComboBox<String> selector = new ComboBox<>();
        selector.getItems().addAll(
            "1.21.4", "1.21.3", "1.21.1",
            "1.20.4", "1.20.1", "1.19.4", "1.18.2"
        );
        selector.setValue(selectedVersion);
        selector.setPrefWidth(300);

        Button save = primaryButton("SAVE VERSION");
        save.setOnAction(e -> {
            selectedVersion = selector.getValue();
            alert("Selected version: " + selectedVersion);
        });

        panel.getChildren().addAll(selector, save,
            new Label("Automatic installation is not connected yet.")
        );

        content.getChildren().add(panel);
    }

    private void accounts() {
        VBox panel = card();
        panel.getChildren().add(title("PLAYER ACCOUNT", 20));

        TextField nickname = new TextField("Player");
        nickname.setPromptText("Minecraft nickname");
        nickname.setMaxWidth(300);

        Button save = primaryButton("SAVE NICKNAME");
        save.setOnAction(e ->
            alert("Nickname saved locally: " + nickname.getText())
        );

        panel.getChildren().addAll(
            nickname, save,
            new Label("Microsoft authentication: coming next.")
        );

        content.getChildren().add(panel);
    }

    private void information(String heading, String text) {
        VBox panel = card();
        panel.getChildren().addAll(
            title(heading, 21),
            new Label(text)
        );
        content.getChildren().add(panel);
    }

    private void alert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("EWWE Visuals");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
