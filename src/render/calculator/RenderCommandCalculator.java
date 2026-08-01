package render.calculator;

import assets.Sprite;
import map.model.RenderStyle;
import render.model.DrawCommand;

public class RenderCommandCalculator {

    public static DrawCommand calculate(int row, int col, int cellSize, Sprite sprite, RenderStyle style) {

        DrawCommand command = new DrawCommand();

        int cellX = col * cellSize;
        int cellY = row * cellSize;

        int drawWidth = style.getWidth();
        int drawHeight = style.getHeight();

        int drawX = cellX + (cellSize - drawWidth) / 2 + style.getOffsetX();

        int drawY = cellY + (cellSize - drawHeight) / 2 + style.getOffsetY();

        command.setX(drawX);
        command.setY(drawY);

        command.setWidth(drawWidth);
        command.setHeight(drawHeight);

        command.setRotation(style.getRotation());
        command.setOpacity(style.getOpacity());
        command.setFlipX(style.getFlipX());
        command.setFlipY(style.getFlipY());


        return command;
    }
}