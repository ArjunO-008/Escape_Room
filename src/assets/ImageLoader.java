package assets;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class ImageLoader {
     public BufferedImage load(String imagePath) throws IOException {
        return ImageIO.read(new File(imagePath));
    }
}
