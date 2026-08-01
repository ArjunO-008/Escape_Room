package render;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.AlphaComposite;
import java.awt.Composite;

import assets.Sprite;
import render.model.DrawCommand;

public class GameRenderer {
    public static void render(Graphics2D g2, Sprite sprite, DrawCommand command) {
        AffineTransform oldTransform = g2.getTransform();
        Composite oldComposite = g2.getComposite();

        g2.translate(command.getX(), command.getY());

        if (command.getFlipX()) {
            g2.translate(command.getWidth(), 0);
            g2.scale(-1, 1);
        }

        if (command.getFlipY()) {
            g2.translate(0, command.getHeight());
            g2.scale(1, -1);
        }

        if (command.getRotation() != 0) {
            g2.rotate(Math.toRadians(command.getRotation()),
                    command.getWidth() / 2,
                    command.getHeight() / 2);
        }
        if (command.getOpacity() < 1.0f) {
            g2.setComposite(AlphaComposite.getInstance(
                    AlphaComposite.SRC_OVER,
                    command.getOpacity()));
        }

        g2.drawImage(sprite.getImage(), 0, 0, command.getWidth(), command.getHeight(), null);
        g2.setComposite(oldComposite);
        g2.setTransform(oldTransform);

    }

}
