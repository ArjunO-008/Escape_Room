package render;

import java.util.Map;
import assets.Sprite;
import entity.Player;
import game.GameLoop;
import input.Keyboard;
import map.model.runtime.RoomData;

import javax.swing.JFrame;

public class GameWindow extends JFrame {

    private final GamePanel panel;
    Keyboard keyboard = new Keyboard();

    public GameWindow(Map<String, Sprite> sprites, RoomData room, Player player, Keyboard keyboard) {
        panel = new GamePanel(sprites, room, player, keyboard);
        setTitle("Escape Room");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(panel);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setVisible(true);
        addKeyListener(keyboard);
        setFocusable(true);
        requestFocusInWindow();

        GameLoop loop = new GameLoop(panel);
        loop.start();

    }

}
