package application;

import javafx.scene.image.Image;

public class Bullet extends Sprite {
	private final int BULLET_SPEED = 20;
        private boolean isPlayerBullet;
//	public final static Image BULLET_IMAGE = new Image("images/bullet.png",Bullet.BULLET_WIDTH,Bullet.BULLET_WIDTH,false,false);
	private static final Image BULLET_IMAGE =
	        new Image(Bullet.class.getResource("shipbullet.png").toExternalForm(),
	        Bullet.BULLET_WIDTH,
	        Bullet.BULLET_WIDTH,
	        false,
	        false);
	
	
	public final static int BULLET_WIDTH = 30;
	
	public Bullet(int x, int y, boolean isPlayerBullet){
		super(x,y);
		this.loadImage(new Image(Bullet.class.getResourceAsStream("shipbullet.png"), 30, 30, false, false));
                this.isPlayerBullet = isPlayerBullet;
                this.width = 30;  // Explicitly set these
                this.height = 20; 
                this.setVisible(true); // Ensure it starts visible
	}


	//method that will move/change the x position of the bullet 
	public void move(){
		/*
		 * TODO: Change the x position of the bullet depending on the bullet speed.
		 * 					If the x position has reached the right boundary of the screen,
		 * 						set the bullet's visibility to false.
		 */
               if (this.isPlayerBullet) {
                    this.x += 10; // Player shoots right
                } else {
                    this.x -= 10; // Boss shoots left
                }

                // Hide if it goes off screen
                if (this.x < 0 || this.x > GameStage.WINDOW_WIDTH) {
                    this.setVisible(false);
                }
        }
}