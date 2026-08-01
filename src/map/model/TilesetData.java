package map.model;
import java.util.Map;

public class TilesetData {
    private String image;
    private Map<String,SpriteData> sprites;

    public TilesetData(){

    }
     public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
     public Map<String, SpriteData> getSprites() {
        return sprites;
    }
     public void setSprites(Map<String, SpriteData> sprites) {
        this.sprites = sprites;
    }

}
