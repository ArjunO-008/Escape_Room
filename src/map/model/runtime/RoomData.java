package map.model.runtime;

import java.util.List;

public class RoomData {

    private String tileset;
    private List<LayerData> layers;

    public String getTileset() {
        return tileset;
    }

    public void setTileset(String tileset) {
        this.tileset = tileset;
    }

    public List<LayerData> getLayers() {
        return layers;
    }

    public void setLayers(List<LayerData> layers) {
        this.layers = layers;
    }

    public int getWidth() {
        if (layers == null || layers.isEmpty()) {
            return 0;
        }
        TileInstance[][] tiles = layers.get(0).getTiles();
        return tiles[0].length;
    }

    public int getHeight() {
        if (layers == null || layers.isEmpty()) {
            return 0;
        }

        TileInstance[][] tiles = layers.get(0).getTiles();

        return tiles.length;
    }

}
