package assets;

import java.awt.image.BufferedImage;

public class Sprite {
    private final String name;
    private final BufferedImage image;

    public Sprite(String name, BufferedImage image){
        this.name = name;
        this.image = image;
    }

    public String getName(){
        return name;
    }

    public BufferedImage getImage(){
        return image;
    }
    
}
