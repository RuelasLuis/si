package org.example;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Insets;

public class Controller {

    @FXML
    private ComboBox<String> comboLayouts;

    @FXML
    private ImageView mainImage;

    private Stage secondStage;

    @FXML
    public void initialize() {

        // Cargar imagen en la ventana principal
        Image image = new Image(getClass().getResourceAsStream("/homero.JPG"));
        mainImage.setImage(image);

        // Opciones del ComboBox
        comboLayouts.getItems().addAll(
                "FlowPane",
                "GridPane",
                "VBox",
                "HBox",
                "BorderPane"
        );

        comboLayouts.setValue("FlowPane");

        // Crear segunda ventana
        secondStage = new Stage();
        changeLayout("FlowPane");
        secondStage.show();

        // Listener
        comboLayouts.setOnAction(e -> {
            changeLayout(comboLayouts.getValue());
        });
    }

    private void changeLayout(String layoutType) {

        Label lbl = new Label("hola");
        Button btn = new Button("soy");
        TextField txt = new TextField("Homelo");
        Label chk = new Label("Chino");
        RadioButton rb = new RadioButton("DEAA");

        Pane layout = null;

        switch (layoutType) {

            case "FlowPane":
                FlowPane flow = new FlowPane(10,10);
                flow.setPadding(new Insets(10));
                flow.getChildren().addAll(lbl, btn, txt, chk, rb);
                layout = flow;
                break;

            case "GridPane":
                GridPane grid = new GridPane();
                grid.setHgap(10);
                grid.setVgap(10);
                grid.setPadding(new Insets(10));
                grid.add(lbl,0,0);
                grid.add(btn,1,0);
                grid.add(txt,0,1);
                grid.add(chk,1,1);
                grid.add(rb,0,2);
                layout = grid;
                break;

            case "VBox":
                VBox vbox = new VBox(10);
                vbox.setPadding(new Insets(10));
                vbox.getChildren().addAll(lbl, btn, txt, chk, rb);
                layout = vbox;
                break;

            case "HBox":
                HBox hbox = new HBox(10);
                hbox.setPadding(new Insets(10));
                hbox.getChildren().addAll(lbl, btn, txt, chk, rb);
                layout = hbox;
                break;

            case "BorderPane":
                BorderPane border = new BorderPane();
                border.setPadding(new Insets(10));
                border.setTop(lbl);
                border.setLeft(btn);
                border.setCenter(txt);
                border.setRight(chk);
                border.setBottom(rb);
                layout = border;
                break;
        }

        Scene scene = new Scene(layout, 400, 300);
        secondStage.setScene(scene);
    }
}
