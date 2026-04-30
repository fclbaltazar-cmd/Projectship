/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package application;

/**
 *
 * @author Mason Alex
 */
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.*;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.*;
import javafx.scene.text.Text;
import javafx.stage.*;

public class About{
        public static final int WINDOW_HEIGHT = 720;
	public static final int WINDOW_WIDTH = 1280;
	private Group root;
	private Canvas canvas;
	private GraphicsContext gc;

    
    public Scene show(Stage owner, Scene mainScene) throws Exception {
            Stage aboutstage = new Stage();
            StackPane root = new StackPane();
            VBox vb = new VBox();
            
            vb.setSpacing(10);
            vb.setAlignment(Pos.CENTER);
        
            aboutstage.setTitle("About");
            Image icon = new Image(About.class.getResource("/application/Steel.png").toExternalForm());
            aboutstage.getIcons().add(icon);
            
            Text t = new Text("---ABOUT---\n" + "\nSpace'sBizzareAdventure is a fast-paced arcade shooter where you will pilot and voyage towards the deep space, battling waves of minion and facing a powerfull boss. Your objective is to find a way to survive long enough to meet the boss, and defeat it within a 2-minute time limit. Stay alert, collect power-ups, and prepare for an intense final showdown!");
            t.setWrappingWidth(720);
            
            Button backBt = new Button("Back to Menu");
            // This is how we go back:
            backBt.setOnAction(e -> owner.setScene(mainScene));

            vb.getChildren().addAll(t, backBt);
            root.getChildren().add(vb);
            
            return new Scene(root, 960, 480);
    }
    
    public Scene instruct(Stage owner, Scene mainScene)throws Exception{
        Stage aboutstage = new Stage();
            aboutstage.initOwner(owner);
            
            StackPane root = new StackPane();
            
            VBox vb = new VBox();
            vb.setSpacing(10);
            vb.setAlignment(Pos.CENTER);
        
            aboutstage.setTitle("Instruction");
            Image icon = new Image(About.class.getResource("/application/Steel.png").toExternalForm());
            aboutstage.getIcons().add(icon);
            
            Text t = new Text("---INSTRUCTION---\n" +
            "\nSurvive, and the only way to win is by beating the boss within the 2-minute time limit. Time out is consider a lose. So stay ready, Good Luck.\n" +
            "\n" +
            "Controls:\n" +
            "UP ARROW =  move forward\n" +
            "DOWN ARROW = move backward\n" +
            "LEFT ARROW = move left\n" +
            "RIGHT ARROW = move right\n" +
            "Space = fire \n" + "\n" + "--- GAME INTEL ---\n\n" +
            "SHIP: 'Steel' - High speed, plasma cannons.\n" +
            "MINIONS: Saibama - Weak scouts, high numbers.\n" +
            "BOSS: Love Train - Massive health, 2-minute limit.\n\n" +
            "POWER-UPS:\n" +
            "• Life Up (Heart): Restores health.\n" +
            "• Power Up (Bolt): Boosts fire rate/damage.");
            t.setWrappingWidth(720);
            
            Button backBt = new Button("Back to Menu");
            // This is how we go back:
            backBt.setOnAction(e -> owner.setScene(mainScene));

            vb.getChildren().addAll(t, backBt);
            root.getChildren().add(vb);
            
            return new Scene(root, 960, 480);
    }
}
