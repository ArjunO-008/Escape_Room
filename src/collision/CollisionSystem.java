package collision;

import entity.Player;
import map.model.runtime.RoomData;

public class CollisionSystem {

    private final RoomData room;
    private final int cellSize;

    public CollisionSystem(RoomData room,int cellSize){
        this.room = room;
        this.cellSize = cellSize;
    }

    public void move(Player player, double dx, double dy){
        double nextX = player.getX() + dx;
        double nextY = player.getY() + dy;

        int mapWidth = room.getWidth() * cellSize;
        int mapHeight = room.getHeight() * cellSize;

        nextX = Math.max(0, Math.min(nextX, mapWidth - cellSize));
        nextY = Math.max(0, Math.min(nextY, mapHeight - cellSize));

        player.setX(nextX);
        player.setY(nextY);
    }
    
}
