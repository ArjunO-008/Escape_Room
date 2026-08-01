package render.style;

import map.model.RenderStyle;

public class RenderStyleMerger {
    public static RenderStyle merge(RenderStyle defaults, RenderStyle overrides) {
        RenderStyle result = new RenderStyle();

        result.setWidth(overrides.getWidth() != null ? overrides.getWidth() : defaults.getWidth());
        result.setHeight(overrides.getHeight() != null ? overrides.getHeight() : defaults.getHeight());
        result.setOffsetX(overrides.getOffsetX() != null ? overrides.getOffsetX() : defaults.getOffsetX());
        result.setOffsetY(overrides.getOffsetY() != null ? overrides.getOffsetY() : defaults.getOffsetY());
        result.setRotation(overrides.getRotation() != null ? overrides.getRotation() : defaults.getRotation());
        result.setVisible(overrides.getVisible() != null ? overrides.getVisible() : defaults.getVisible());
        result.setOpacity(overrides.getOpacity() != null ? overrides.getOpacity() : defaults.getOpacity());
        result.setFlipX(overrides.getFlipX() != null ? overrides.getFlipX() : defaults.getFlipX());
        result.setFlipY(overrides.getFlipY() != null ? overrides.getFlipY() : defaults.getFlipY());

        return result;

    }

}
