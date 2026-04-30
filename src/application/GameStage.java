package application;

import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class GameStage {
	public static final int WINDOW_HEIGHT = 500;
	public static final int WINDOW_WIDTH = 800;
	private Scene scene;
	private Stage stage;
	private StackPane root; // Changed from Group to StackPane
	private Canvas canvas;
	private GraphicsContext gc;
	private GameTimer gametimer;
        private Main mainMenu;
	
	
	//the class constructor
	public GameStage() {
		this.root = new StackPane(); // Use StackPane to allow layering UI over Game
		this.scene = new Scene(root, GameStage.WINDOW_WIDTH, GameStage.WINDOW_HEIGHT, Color.CADETBLUE);	
		this.canvas = new Canvas(GameStage.WINDOW_WIDTH, GameStage.WINDOW_HEIGHT);	
		this.gc = canvas.getGraphicsContext2D();
                this.mainMenu = mainMenu;
		
		// Pass 'this' as the 3rd argument so GameTimer can call showEndScreen()
		this.gametimer = new GameTimer(this.gc, this.scene, this);
	}

	//method to add the stage elements
	public void setStage(Stage stage) {
		this.stage = stage;
		
		this.root.getChildren().clear();
		this.root.getChildren().add(canvas); // Add canvas to the bottom layer
		
		this.stage.setResizable(false);
		this.stage.setTitle("Space's Bizzare Adventure");
		this.stage.setScene(this.scene);
		
		this.gametimer.start();
		this.stage.show();
	}
	
	public void showEndScreen(boolean win) {
		VBox vbox = new VBox(20);
		vbox.setAlignment(Pos.CENTER);
		// Adding a background color to the VBox so it's readable over the game
		vbox.setStyle("-fx-background-color: rgba(0, 0, 0, 0.7);"); 

		Text msg = new Text(win ? "YOU WIN!" : "GAME OVER");
		msg.setFont(Font.font("Verdana", FontWeight.BOLD, 50));
		msg.setFill(win ? Color.LIME : Color.RED);

		Button btn = new Button("Back to Main Menu");
		btn.setOnAction(e -> {
                    this.gametimer.stop(); // Stop the game loop

                    // Create an instance of Main and call the menu method
                    Main mainApp = new Main();
                    mainApp.showMainMenu(this.stage); 
                });

		vbox.getChildren().addAll(msg, btn);

		// Now this safely works because root is a StackPane
		this.root.getChildren().add(vbox); 
	}
	
}

