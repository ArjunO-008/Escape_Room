import java.util.Map;


import render.GameWindow;
import assets.Sprite;
import entity.Player;
import input.Keyboard;
import map.loader.RoomLoader;
import map.loader.TilesetLoader;
import map.model.runtime.RoomData;

public class App {

    public static void main(String[] args) throws Exception {
        TilesetLoader loader = new TilesetLoader();
        Map<String,Sprite>sprites = loader.load("assets/tilesets/tileset.json");        
        RoomLoader roomLoader = new RoomLoader();
        RoomData room = roomLoader.load("assets/maps/room.json");

        Player player = new Player();
        player.setX(64);
        player.setY(64);

        Keyboard keyboard = new Keyboard();

       
    

        

        new GameWindow(sprites,room,player,keyboard);

    }
}