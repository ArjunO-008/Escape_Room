package map.model.runtime;

public class LayerData {

    private String name;
    private TileInstance[][] tiles;

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public TileInstance[][] getTiles(){
        return tiles;
    }
    public void setTiles(TileInstance[][] tiles){
        this.tiles = tiles;
    }
    
}
