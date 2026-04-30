package application;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
import javafx.scene.image.Image;
/**
 *
 * @author Mason Alex
 */
public class Boss extends Sprite {
    private int health = 250;
    private int speed = 2;
    private boolean moveUp = true; // Boss moves up and down
    private ArrayList<Bullet> bossBullets;
    private long lastBossShot = 0;
    
    private static final Image BOSS_IMAGE = 
        new Image(Boss.class.getResourceAsStream("boss.png"), 150, 150, false, false);

    public Boss(int x, int y) {
        super(x, y);
        this.health = 250;
        this.loadImage(Boss.BOSS_IMAGE); // This sets Sprite.width and Sprite.height to 150
        this.bossBullets = new ArrayList<Bullet>();
    }
    
    public void move() {
        // Vertical movement logic for the Boss
        if (moveUp) {
            if (this.y > 0) this.y -= speed;
            else moveUp = false;
        } else {
            if (this.y + this.height < GameStage.WINDOW_HEIGHT) this.y += speed;
            else moveUp = true;
        }
    }
    
    public void takeDamage(int damage) {
        this.health -= damage;
    }

    public int getHealth() {
        return this.health;
    }
    
    public void shoot() {
    long now = System.currentTimeMillis();
    // Check if 2 seconds (2000 milliseconds) have passed
    if (now - lastBossShot >= 2000) { 
        Bullet b = new Bullet(this.x, this.y + (int)(this.height/2), false);
        b.setVisible(true); 
        this.bossBullets.add(b);
        
        this.lastBossShot = now; // Reset the timer
        System.out.println("BOSS FIRED!"); 
    }
}
    
    public ArrayList<Bullet> getBossBullets() {
        return this.bossBullets;
    }
}
