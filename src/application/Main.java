package application;

import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.*;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.*;
import javafx.stage.*;


public class Main extends Application {

	public static void main(String[] args) {
		launch(args);
	}
        
        @Override
    public void start(Stage stage) throws Exception {
        // Load the icon once
        Image icon = new Image(getClass().getResourceAsStream("Steel.png"));
        stage.getIcons().add(icon);
        stage.setTitle("Space's Bizzare Adventure");

        // Use our new method to show the menu
        this.showMainMenu(stage);
    }

    // NEW REUSABLE METHOD
    public void showMainMenu(Stage stage) {
        StackPane root = new StackPane();
        VBox vb = new VBox();
        Scene scene = new Scene(root, 800, 500); // Use your game's dimensions

        // Background GIF
        Image backgroundImage = new Image(getClass().getResourceAsStream("race.gif"));
        ImageView backgroundView = new ImageView(backgroundImage);
        backgroundView.setPreserveRatio(false);
        backgroundView.fitWidthProperty().bind(stage.widthProperty());
        backgroundView.fitHeightProperty().bind(stage.heightProperty());

        // Buttons
        Button b1 = new Button("Start Game");
        Button b2 = new Button("About");
        Button b3 = new Button("Instruction");
        Button b4 = new Button("Exit");

        // Button Styles for visibility
        String btnStyle = "-fx-min-width: 150px; -fx-font-size: 14px;";
        b1.setStyle(btnStyle);
        b2.setStyle(btnStyle);
        b3.setStyle(btnStyle);
        b4.setStyle(btnStyle);

        vb.setAlignment(Pos.CENTER);
        vb.setSpacing(10);
        vb.getChildren().addAll(b1, b2, b3, b4);
        
        root.getChildren().setAll(backgroundView, vb);

        // Handlers
        b1.setOnAction(e -> {
            GameStage theGameStage = new GameStage();
            theGameStage.setStage(stage);
        });

        b2.setOnAction(e -> {
            About about = new About();
            try {
                stage.setScene(about.show(stage, scene));
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        b3.setOnAction(e -> {
            About about = new About();
            try {
                stage.setScene(about.instruct(stage, scene));
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        b4.setOnAction(e -> System.exit(0));

        stage.setScene(scene);
        stage.setResizable(true); // Allow resize for menu
        stage.show();
    }
}
        
        //    public void setMouseHandler(Button b1, Stage stage){
        //        b1.setOnMouseClicked(new EventHandler<MouseEvent>(){
        //        @Override
        //        public void handle(MouseEvent e) {
        //            GameStage theGameStage = new GameStage();
        //            theGameStage.setStage(stage);
        //            System.out.println(b1.getText());
        //        }
        //    });
        //}                   

