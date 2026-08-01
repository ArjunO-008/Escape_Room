package map.loader;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;

import map.model.file.LayerFile;
import map.model.file.RoomFile;
import map.model.runtime.LayerData;
import map.model.runtime.RoomData;
import map.model.runtime.TileInstance;
import render.style.DefaultRenderStyle;
import render.style.RenderStyleMerger;
import map.model.RenderStyle;
import map.model.TileProperties;

public class RoomLoader {

    private final ObjectMapper objectMapper;

    public RoomLoader() {
        this.objectMapper = new ObjectMapper();
    }

    public RoomData load(String roomPath) throws IOException {

        RoomFile roomFile = objectMapper.readValue(
                new File(roomPath),
                RoomFile.class);

        RoomData room = new RoomData();
        room.setTileset(roomFile.getTileset());

        List<LayerData> runtimeLayers = new ArrayList<>();

        for (LayerFile layerFile : roomFile.getLayers()) {

            String[][] rawTiles = layerFile.getTiles();

            TileInstance[][] tiles = new TileInstance[rawTiles.length][];

            for (int row = 0; row < rawTiles.length; row++) {

                tiles[row] = new TileInstance[rawTiles[row].length];

                for (int col = 0; col < rawTiles[row].length; col++) {

                    tiles[row][col] = parseTile(
                            rawTiles[row][col],
                            roomFile.getProps());
                }
            }

            LayerData runtimeLayer = new LayerData();
            runtimeLayer.setName(layerFile.getName());
            runtimeLayer.setTiles(tiles);

            runtimeLayers.add(runtimeLayer);
        }

        room.setLayers(runtimeLayers);

        return room;
    }

    private TileInstance parseTile(String rawTile, Map<String, TileProperties> props) {
        
        if(rawTile == null){
            return null;
        }

        TileInstance tile = new TileInstance();

        TileProperties properties = new TileProperties();
        properties.setRender(DefaultRenderStyle.get());

        if (rawTile.contains("@")) {

            String[] parts = rawTile.split("@");

            if (parts.length != 2) {
                throw new IllegalArgumentException("Invalid tile syntax: " + rawTile);
            }

            String spriteId = parts[0];
            String instanceId = parts[1];

            if (spriteId.isBlank() || instanceId.isBlank()) {
                throw new IllegalArgumentException("Invalid tile syntax: " + rawTile);
            }

            tile.setSpriteId(spriteId);
            tile.setInstanceId(instanceId);

            TileProperties overrideProperties = null;

            if (props != null) {
                overrideProperties = props.get(instanceId);
            }

            if (overrideProperties != null) {

                RenderStyle overrideStyle = overrideProperties.getRender();

                if (overrideStyle == null) {
                    overrideStyle = new RenderStyle();
                }
                RenderStyle mergedStyle = RenderStyleMerger.merge(DefaultRenderStyle.get(), overrideStyle);
                properties.setRender(mergedStyle);

            } else {
                System.out.println("Warning: Instance '" + instanceId + "' not found. Using default properties.");
            }

        } else {

            tile.setSpriteId(rawTile);

        }

        tile.setProperties(properties);

        return tile;
    }
}