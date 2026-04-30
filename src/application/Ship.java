package application;

import java.util.ArrayList;
import java.util.Random;
import javafx.scene.image.Image;



public class Ship extends Sprite{
	private String name;
	private int strength;
	private boolean alive;
	private int health = 100; // Starting health
        private long lastShotTime = 0;
        
	private ArrayList<Bullet> bullets;
//	public final static Image SHIP_IMAGE = new Image("images/ship.png",Ship.SHIP_WIDTH,Ship.SHIP_WIDTH,false,false);
	
	private static final Image SHIP_IMAGE =
        new Image(Ship.class.getResourceAsStream("realship.png"), 
        Ship.SHIP_WIDTH, Ship.SHIP_WIDTH, false, false);
	
	private final static int SHIP_WIDTH = 50;

	public Ship(String name, int x, int y){
		super(x,y);
		this.name = name;
		Random r = new Random();
		this.strength = r.nextInt(151)+100;
		this.alive = true;
		this.bullets = new ArrayList<Bullet>();
		this.loadImage(Ship.SHIP_IMAGE);
	}

	public boolean isAlive(){
		if(this.alive) return true;
		return false;
	} 
	public String getName(){
		return this.name;
	}

	public void die(){
    	this.alive = false;
    }

	//method that will get the bullets 'shot' by the ship
	public ArrayList<Bullet> getBullets(){
		return this.bullets;
	}
	
	//method called if spacebar is pressed
	public void shoot(){
            long currentTime = System.currentTimeMillis();
		//compute for the x and y initial position of the bullet
		
		/*
		 * TODO: Instantiate a new bullet and add it to the bullets arraylist of ship
		 */
                // Instantiate and add to list
                if (currentTime - lastShotTime >= 500) {
                    int x = (int) (this.x + this.width+20);
                    int y = (int) (this.y + this.height/2);
                    
                    this.bullets.add(new Bullet(x, y, true));
                    this.lastShotTime = currentTime; // Update the timer
                }
                //this.bullets.add(new Bullet(x, y, true));
    }
	
	//method called if up/down/left/right arrow key is pressed.
	public void move() {
		/*
		 *TODO: 		Only change the x and y position of the ship if the current x,y position 
		 *				is within the gamestage width and height so that the ship won't exit the screen
		 */ 
		this.x += this.dx;
		this.y += this.dy;
                
                // Check if moving will keep the ship inside horizontal bounds
                if (this.x + this.dx >= 0 && this.x + this.dx <= GameStage.WINDOW_WIDTH - this.width) {
                    this.x += this.dx;
                }
                // Check if moving will keep the ship inside vertical bounds
                if (this.y + this.dy >= 0 && this.y + this.dy <= GameStage.WINDOW_HEIGHT - this.height) {
                    this.y += this.dy;
                }
	}

        public void takeDamage(int damage) {
            this.health -= damage;
            if (this.health <= 0) {
                this.health = 0;
                this.die();
            }
        }

        public int getHealth() {
            return this.health;
        }
        public void heal(int amount) {
            this.health += amount;
            if (this.health > 100) this.health = 100; // Cap at max health
        }

}
