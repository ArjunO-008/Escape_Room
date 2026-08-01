package map.loader;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;

import assets.ImageLoader;
import assets.Sprite;
import assets.SpriteSheet;
import map.model.SpriteData;
import map.model.TilesetData;

public class TilesetLoader {
    private final ObjectMapper objectMapper;
    private final ImageLoader imageLoader;

    public TilesetLoader() {
        this.objectMapper = new ObjectMapper();
        this.imageLoader = new ImageLoader();
    }

    public Map<String, Sprite> load(String tilesetPath) throws IOException {
        TilesetData tilesetData = objectMapper.readValue(new File(tilesetPath), TilesetData.class);
        SpriteSheet spriteSheet = new SpriteSheet(imageLoader.load("assets/images/" + tilesetData.getImage()));

        Map<String, Sprite> sprites = new HashMap<>();

        for (Map.Entry<String, SpriteData> entry : tilesetData.getSprites().entrySet()) {
            String name = entry.getKey();
            SpriteData data = entry.getValue();

            Sprite sprite = new Sprite(
                    name,
                    spriteSheet.getSprite(data.getX(), data.getY(), data.getWidth(), data.getHeight()
                )
            );
            sprites.put(name, sprite);

        }

        return sprites;
    }

}
