package render;

import java.util.Map;
import assets.Sprite;
import map.model.runtime.LayerData;
import map.model.runtime.RoomData;
import map.model.runtime.TileInstance;
import render.calculator.RenderCommandCalculator;
import render.model.DrawCommand;
import map.model.RenderStyle;

import entity.Player;
import input.Keyboard;
import collision.CollisionSystem;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

public class GamePanel extends JPanel {
    private static final int CELL_SIZE = 64;
    private final Map<String, Sprite> sprites;
    private final RoomData room;

    private final Player player;
    private final Keyboard keyboard;
    private final CollisionSystem collisionSystem;

    public GamePanel(Map<String, Sprite> sprites, RoomData room, Player player, Keyboard keyboard) {
        this.sprites = sprites;
        this.room = room;
        this.player = player;
        this.keyboard = keyboard;
        this.collisionSystem = new CollisionSystem(room, 32);
        setBackground(Color.BLACK);
    }

    public void update() {
        double dx = 0;
        double dy = 0;

        if (keyboard.left)
            dx -= player.getSpeed();

        if (keyboard.right)
            dx += player.getSpeed();

        if (keyboard.up)
            dy -= player.getSpeed();

        if (keyboard.down)
            dy += player.getSpeed();

       collisionSystem.move(player, dx, dy);

        player.update();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        int cellSize = CELL_SIZE;

        for (LayerData layer : room.getLayers()) {

            TileInstance[][] tiles = layer.getTiles();

            for (int row = 0; row < tiles.length; row++) {
                for (int col = 0; col < tiles[row].length; col++) {

                    TileInstance tile = tiles[row][col];
                    if (tile == null) {
                        continue;
                    }

                    RenderStyle style = tile.getProperties().getRender();
                    if (!style.getVisible()) {
                        continue;
                    }

                    Sprite sprite = sprites.get(tile.getSpriteId());
                    if (sprite == null) {
                        continue;
                    }

                    DrawCommand command = RenderCommandCalculator.calculate(row, col, cellSize, sprite, style);
                    GameRenderer.render(g2, sprite, command);

                }
            }
        }

        g2.setColor(Color.RED);
        g2.fillRect((int) player.getX(), (int) player.getY(), 32, 32);
    }

}
