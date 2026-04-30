package application;

import java.util.ArrayList;
import java.util.Random;
import javafx.animation.AnimationTimer;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/*
 * The GameTimer is a subclass of the AnimationTimer class. It must override the handle method. 
 */
 
public class GameTimer extends AnimationTimer{
	
	private GraphicsContext gc;
	private Scene theScene;
	private Ship myShip;
	private ArrayList<Fish> fishes;
	public static final int MAX_NUM_FISHES = 3;
        private long startTime;
        private int timeRemaining = 120; // 2 minutes in seconds
        private ArrayList<Potion> potions;
        private Boss theBoss;
        private boolean bossSpawned = false;
        private long lastMinionSpawn = 0;
        private long lastPotionSpawn = 0;
        private Random r = new Random();
        private GameStage gameStage;
        private Image background = new Image("images/newback.jpg", GameStage.WINDOW_WIDTH, GameStage.WINDOW_HEIGHT, false, false);
	
	
	GameTimer(GraphicsContext gc, Scene theScene, GameStage gameStage){
		this.gc = gc;
		this.theScene = theScene;
		this.myShip = new Ship("Going merry",100,100);
		//instantiate the ArrayList of Fish
		this.fishes = new ArrayList<Fish>();
                this.gameStage = gameStage;
		
		//call the spawnFishes method
		this.spawnFishes();
		//call method to handle mouse click event
		this.handleKeyPressEvent();
                
                this.startTime = System.nanoTime();
                this.potions = new ArrayList<Potion>();
                this.spawnPotions(); // Create this method below
	}
        @Override
                public void handle(long currentNanoTime) {
            // 1. CLEAR CANVAS
            this.gc.clearRect(0, 0, GameStage.WINDOW_WIDTH, GameStage.WINDOW_HEIGHT);
            this.gc.drawImage(this.background, 0, 0);

            // 2. CALCULATE TIME
            long elapsedSeconds = (currentNanoTime - startTime) / 1_000_000_000;
            int displayTime = timeRemaining - (int)elapsedSeconds;

            // 3. MOVE ALL ENTITIES
            this.myShip.move();
            this.moveBullets();
            this.moveFishes();

            // 4. SPAWN LOGIC
            // Spawn Boss at 110s
            if (displayTime <= 80 && !bossSpawned) {
                this.theBoss = new Boss(GameStage.WINDOW_WIDTH - 170, GameStage.WINDOW_HEIGHT / 2 - 75);
                this.bossSpawned = true;
                System.out.println("THE BOSS HAS ARRIVED!");
            }

            // Spawn Minion waves every 5 seconds using a modulo check
            // This ensures it only triggers ONCE per second change
            if (displayTime % 5 == 0 && elapsedSeconds != lastMinionSpawn) {
                this.spawnFishes();
                for (Fish f : this.fishes) f.render(this.gc);
                this.lastMinionSpawn = elapsedSeconds; // Prevents spawning 60 times in 1 second
            }

            // 5. COLLISION CHECKING
            this.checkCollisions();

            for (Potion p : this.potions) p.render(this.gc);
            for (Fish f : this.fishes) f.render(this.gc);
            for (Bullet b : this.myShip.getBullets()) b.render(this.gc);
            this.myShip.render(this.gc);

            // 7. BOSS UPDATES & BULLETS
            if (this.bossSpawned && this.theBoss != null && this.theBoss.getHealth() > 0) {
                this.theBoss.move();
                this.theBoss.shoot();
                this.theBoss.render(this.gc);
                this.handleBossBullets(); 
            }

            // 8. UI & GAME OVER
            this.drawUI(displayTime);

            if (displayTime <= 0) {
                this.stop();
                System.out.println("Time's Up! Game Over.");
            }
            if (this.myShip.getHealth() <= 0) {
                this.stop();
                this.gameStage.showEndScreen(false); // Trigger Game Over
            }
            if (theBoss != null && theBoss.getHealth() <= 0) {
                this.stop();
                this.gameStage.showEndScreen(true); // Trigger Victory
            }

            // Spawning Potion every 10 seconds
            if (displayTime % 10 == 0 && elapsedSeconds != lastPotionSpawn) {
                this.spawnPotions(); 
                this.lastPotionSpawn = elapsedSeconds;
            }
        }
	
	//method that will render/draw the fishes to the canvas
	private void renderFishes() {
		for (Fish f : this.fishes){
			f.render(this.gc);
		}
	}
	
	//method that will render/draw the bullets to the canvas
	private void renderBullets() {
		/*
		 *TODO: Loop through the bullets arraylist of myShip 
		 *				and render each bullet to the canvas
		 */
                for (Bullet b : this.myShip.getBullets()) {
                b.render(this.gc);
                }
	}
	
	//method that will spawn/instantiate three fishes at a random x,y location
	private void spawnFishes(){
		Random r = new Random();
		for(int i=0;i<GameTimer.MAX_NUM_FISHES;i++){
			int x = r.nextInt(GameStage.WINDOW_WIDTH);
			int y = r.nextInt(GameStage.WINDOW_HEIGHT);
			/*
			 *TODO: Add a new object Fish to the fishes arraylist 
			 */
                        this.fishes.add(new Fish(x, y));
		}
		
	}
	
	//method that will move the bullets shot by a ship
	private void moveBullets(){
		//create a local arraylist of Bullets for the bullets 'shot' by the ship
		ArrayList<Bullet> bList = this.myShip.getBullets();
		
		//Loop through the bullet list and check whether a bullet is still visible.
		for(int i = 0; i < bList.size(); i++){
			Bullet b = bList.get(i);
			/*
			 * TODO:  If a bullet is visible, move the bullet, else, remove the bullet from the bullet array list. 
			 */
                        if(b.isVisible()){
                            b.move();
                        } else {
                            bList.remove(i);
                            i--; // Adjust index after removal
                        }
		}
	}
	
	//method that will move the fishes 
	private void moveFishes(){
		//Loop through the fishes arraylist
		for(int i = 0; i < this.fishes.size(); i++){
			Fish f = this.fishes.get(i);
			/*
			 * TODO:  *If a fish is alive, move the fish. Else, remove the fish from the fishes arraylist. 
			 */
                        if (f.isVisible()) {
                            f.move();
                        } else {
                            this.fishes.remove(i);
                            i--;
                        }
		}
	}
	
	
	//method that will listen and handle the key press events
	private void handleKeyPressEvent() {
		this.theScene.setOnKeyPressed(new EventHandler<KeyEvent>(){
			public void handle(KeyEvent e){
            	KeyCode code = e.getCode();
                moveMyShip(code);
			}
		});
		
		this.theScene.setOnKeyReleased(new EventHandler<KeyEvent>(){
		            public void handle(KeyEvent e){
		            	KeyCode code = e.getCode();
		                stopMyShip(code);
		            }
		        });
    }
	
	//method that will move the ship depending on the key pressed
	private void moveMyShip(KeyCode ke) {
		if(ke==KeyCode.UP) this.myShip.setDY(-3);                 

		if(ke==KeyCode.LEFT) this.myShip.setDX(-3);

		if(ke==KeyCode.DOWN) this.myShip.setDY(3);
		
		if(ke==KeyCode.RIGHT) this.myShip.setDX(3);
		
		if(ke==KeyCode.SPACE) this.myShip.shoot();			
		
		System.out.println(ke+" key pressed.");
   	}
	
	//method that will stop the ship's movement; set the ship's DX and DY to 0
	private void stopMyShip(KeyCode ke){
		this.myShip.setDX(0);
		this.myShip.setDY(0);
	}
        
        private void checkCollisions() {
                ArrayList<Bullet> bList = this.myShip.getBullets();

                for (int i = 0; i < this.fishes.size(); i++) {
                    Fish f = this.fishes.get(i);

                    // 1. Check Bullet vs. Fish
                    for (int j = 0; j < bList.size(); j++) {
                        Bullet b = bList.get(j);
                        if (b.isVisible() && f.isAlive() && b.collidesWith(f)) {
                            System.out.println("Fish hit!");
                            f.setVisible(false); // We'll use visible as a flag to remove it
                            b.setVisible(false); 
                        }
                    }

                    // 2. Check Player vs. Fish
                    if (this.myShip.collidesWith(f) && f.isAlive()) {
                        System.out.println("Player hit by fish!");
                        f.setVisible(false); 
                        // Decrease health logic goes here
                        this.myShip.takeDamage(10); 
                    }
                }
                    
                // Check Player vs. Potion
                for (int i = 0; i < this.potions.size(); i++) {
                    Potion p = this.potions.get(i);
                    if (this.myShip.collidesWith(p)) {
                        System.out.println("Healed!");
                        this.myShip.heal(20); // Make sure to add this method to Ship.java
                        this.potions.remove(i);
                        i--;
                    }
                }
                if (bossSpawned && theBoss != null) {
                for (Bullet b : this.myShip.getBullets()) {
                    if (b.isVisible() && b.collidesWith(theBoss)) {
                        theBoss.takeDamage(10); // Bullets deal 10 damage
                        b.setVisible(false);

                        if (theBoss.getHealth() <= 0) {
                            System.out.println("YOU WIN!");
                            this.stop();// End game on victory
                        }
                    }
                }
            }
                
         }
        private void spawnPotions() {
                Random r = new Random();
                for(int i = 0; i < 1; i++) { // Spawn 2 potions initially
                    int x = r.nextInt(GameStage.WINDOW_WIDTH - 30);
                    int y = r.nextInt(GameStage.WINDOW_HEIGHT - 30);
                    this.potions.add(new Potion(x, y));
                }
        }
        private void drawUI(int displayTime) {
            // 1. Draw the Timer (Yellow text, top right)
            this.gc.setFill(Color.YELLOW);
            this.gc.fillText("TIME LEFT: " + displayTime + "s", GameStage.WINDOW_WIDTH - 100, 30);

            // 2. Draw Health Bar Background (Red rectangle)
            this.gc.setFill(Color.RED);
            this.gc.fillRect(20, 20, 100, 15); 

            // 3. Draw Actual Health (Lime rectangle on top of red)
            this.gc.setFill(Color.LIME);
            // We cast health to double to ensure the bar scales correctly
            double healthWidth = (double)this.myShip.getHealth(); 
            this.gc.fillRect(20, 20, healthWidth, 15); 

            // 4. Draw Health Text (White text below the bar)
            this.gc.setFill(Color.WHITE);
            this.gc.fillText("HP: " + this.myShip.getHealth(), 20, 50);

            // 5. Draw Boss Health (Only if the boss is on screen)
            if (this.bossSpawned && this.theBoss != null) {
                this.gc.setFill(Color.WHITE);
                this.gc.fillText("BOSS HP: " + this.theBoss.getHealth(), GameStage.WINDOW_WIDTH - 150, 60);
            }
        }
        private void handleBossBullets() {
        ArrayList<Bullet> bList = this.theBoss.getBossBullets();
    
        for (int i = 0; i < bList.size(); i++) {
            Bullet b = bList.get(i);
            if (b.isVisible()) {
                b.move();
                b.render(this.gc);

                // Check if Boss bullet hits Player
                if (b.collidesWith(this.myShip)) {
                    this.myShip.takeDamage(10);
                    b.setVisible(false);
                    System.out.println("Ouch! Player hit!");
                }
            } else {
                bList.remove(i);
                i--;
            }
        }
    }
        
}
