package map.model.file;

public class LayerFile {

    private String name;

    private String[][] tiles;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String[][] getTiles() {
        return tiles;
    }

    public void setTiles(String[][] tiles) {
        this.tiles = tiles;
    }
}