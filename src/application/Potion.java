/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package application;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
/**
 *
 * @author Mason Alex
 */
public class Potion extends Sprite {
    private static final Image POTION_IMAGE = 
        new Image(Potion.class.getResourceAsStream("potion.png"), 
                  30, // Width (Adjust based on your original image size)
                  30, // Height
                  false, 
                  false);

    public Potion(int x, int y) {
        super(x, y);
        // 2. Loading the image into the Sprite's img attribute
        this.loadImage(Potion.POTION_IMAGE);
    }
}
