package map.model.file;

import java.util.List;
import java.util.Map;
import map.model.TileProperties;

public class RoomFile {
    private String tileset;
    private Map<String, TileProperties> props;
   private List<LayerFile> layers;

    public String getTileset() {
        return tileset;
    }

    public void setTileset(String tileset) {
        this.tileset = tileset;
    }

    public Map<String, TileProperties> getProps() {
        return props;
    }

    public void setProps(Map<String, TileProperties> props) {
        this.props = props;
    }

    public List<LayerFile> getLayers() {
        return layers;
    }

    public void setLayers(List<LayerFile> layers) {
        this.layers = layers;
    }

}
